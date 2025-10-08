package com.tencent.qqmusic.mediaplayer.perf;

import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Xml;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes11.dex */
public class PrefInfoCollector implements PlayerInfoCollector {
    private static final String ENCODING_UTF_8 = "utf-8";
    private static final String FILE_NAME = "pref_infos.xml";
    private static final String NAMESPACE = null;
    private static final String ROOT = "root";
    private static final String TAG = "PrefInfoCollector";
    private static PrefInfoCollector instance;
    private HandlerThread mHandlerThread;
    private Handler mReportHandler;
    private FileOutputStream outputStream;
    private HashMap<String, Long> prefInfos;
    private String reportFilePath;
    private XmlSerializer xmlSerializer;

    private PrefInfoCollector() {
        this.prefInfos = null;
        this.xmlSerializer = null;
        this.prefInfos = new HashMap<>();
        this.xmlSerializer = Xml.newSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createOutputs() throws IllegalStateException, IOException, IllegalArgumentException {
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), FILE_NAME);
            if (file.exists()) {
                file.delete();
                file.createNewFile();
            }
            String str = TAG;
            Logger.d(str, "setInstrumentation: outputFile: " + file);
            this.reportFilePath = file.getAbsolutePath();
            this.outputStream = new FileOutputStream(file);
            Logger.d(str, "setInstrumentation: outputFilepath: " + this.reportFilePath);
            try {
                this.xmlSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
                this.xmlSerializer.setOutput(this.outputStream, "utf-8");
                this.xmlSerializer.startDocument("utf-8", Boolean.TRUE);
            } catch (IOException e16) {
                Logger.e(TAG, "Unable to open serializer", e16);
                throw new RuntimeException("Unable to open serializer: " + e16.getMessage(), e16);
            }
        } catch (FileNotFoundException e17) {
            Logger.e(TAG, "Unable to open report file: pref_infos.xml", e17);
            throw new RuntimeException("Unable to open report file: " + e17.getMessage(), e17);
        } catch (IOException e18) {
            Logger.e(TAG, "Unable to create report file: pref_infos.xml", e18);
            throw new RuntimeException("Unable to create report file: " + e18.getMessage(), e18);
        }
    }

    public static synchronized PrefInfoCollector getInstance() {
        if (instance == null) {
            instance = new PrefInfoCollector();
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printPrefInfos(AudioInformation audioInformation) throws IllegalStateException, IOException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList(this.prefInfos.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Long>>() { // from class: com.tencent.qqmusic.mediaplayer.perf.PrefInfoCollector.1
            @Override // java.util.Comparator
            public int compare(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
                if (entry.getKey().charAt(0) > entry2.getKey().charAt(0)) {
                    return 1;
                }
                return entry.getKey().charAt(0) == entry2.getKey().charAt(0) ? 0 : -1;
            }
        });
        if (arrayList.isEmpty()) {
            return;
        }
        this.xmlSerializer.startTag(NAMESPACE, ROOT);
        printProperty("device.manufacturer", Build.MANUFACTURER);
        printProperty("device.model", Build.MODEL);
        printProperty("device.apiLevel", String.valueOf(Build.VERSION.SDK_INT));
        printAudioInfomation(audioInformation);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Long) entry.getValue()).longValue();
            printProperty((String) entry.getKey(), jLongValue + "");
        }
        this.xmlSerializer.endTag(NAMESPACE, ROOT);
        this.xmlSerializer.endDocument();
        this.xmlSerializer.flush();
    }

    private void printProperty(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        XmlSerializer xmlSerializer = this.xmlSerializer;
        String str3 = NAMESPACE;
        xmlSerializer.startTag(str3, str);
        this.xmlSerializer.text(str2);
        this.xmlSerializer.endTag(str3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upLoadByCommonPost() throws IOException {
        Logger.i(TAG, "upLoadByCommonPost");
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(" http://musict.proxy.music.qq.com/qmtm2/PlayPerformanceReport.fcg").openConnection();
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        httpURLConnection.setRequestProperty("Charset", rv.f32703b);
        httpURLConnection.setRequestProperty("Content-Type", "text/xml");
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        FileInputStream fileInputStream = new FileInputStream(this.reportFilePath);
        byte[] bArr = new byte[8192];
        while (true) {
            int i16 = fileInputStream.read(bArr);
            if (i16 == -1) {
                fileInputStream.close();
                dataOutputStream.writeBytes(APLogFileUtil.SEPARATOR_LINE);
                dataOutputStream.flush();
                InputStream inputStream = httpURLConnection.getInputStream();
                String line = new BufferedReader(new InputStreamReader(inputStream, rv.f32703b)).readLine();
                Logger.i(TAG, "upload result:" + line);
                dataOutputStream.close();
                inputStream.close();
                return;
            }
            dataOutputStream.write(bArr, 0, i16);
        }
    }

    public void printAudioInfomation(AudioInformation audioInformation) throws IllegalStateException, IOException, IllegalArgumentException {
        printProperty("audio.format", audioInformation.getAudioType() + "");
        printProperty("audio.sampleRate", audioInformation.getSampleRate() + "");
        printProperty("audio.PlaySample", audioInformation.getPlaySample() + "");
        printProperty("audio.bitDepth", audioInformation.getBitDepth() + "");
        printProperty("audio.channels", audioInformation.getChannels() + "");
        printProperty("audio.duration", audioInformation.getDuration() + "");
        printProperty("audio.bitRate", audioInformation.getBitrate() + "");
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector
    public void putBoolean(String str, boolean z16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector
    public void putInt(String str, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector
    public void putLong(String str, long j16) {
        this.prefInfos.put(str, Long.valueOf(j16));
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector
    public void putString(String str, String str2) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector
    public void putUri(String str, Uri uri) {
    }

    public void upLoadPrefInfos(final AudioInformation audioInformation) {
        HashMap<String, Long> map = this.prefInfos;
        if (map == null || map.isEmpty()) {
            return;
        }
        if (this.mHandlerThread == null || this.mReportHandler == null) {
            HandlerThread handlerThread = new HandlerThread("PrefInfoCollector");
            this.mHandlerThread = handlerThread;
            handlerThread.start();
            this.mReportHandler = new Handler(this.mHandlerThread.getLooper());
        }
        this.mReportHandler.post(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.perf.PrefInfoCollector.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    PrefInfoCollector.this.createOutputs();
                    PrefInfoCollector.this.printPrefInfos(audioInformation);
                    PrefInfoCollector.this.upLoadByCommonPost();
                } catch (Exception e16) {
                    Logger.e(PrefInfoCollector.TAG, e16);
                }
            }
        });
    }
}
