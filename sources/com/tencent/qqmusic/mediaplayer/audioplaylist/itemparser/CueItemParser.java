package com.tencent.qqmusic.mediaplayer.audioplaylist.itemparser;

import android.text.TextUtils;
import com.tencent.qqmusic.mediaplayer.audioplaylist.AudioPlayListItemInfo;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.upstream.FileDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class CueItemParser extends AudioPlayListItemParser {
    public static final String TAG = "CueItemParser";
    private LineNumberReader mReader;
    protected List<TrackInfo> mTrackInfoList;

    public CueItemParser(String str) {
        this.mUri = str;
        this.mTrackInfoList = new LinkedList();
    }

    private long convertTimeStrToMs(String str) throws NumberFormatException {
        String[] strArrSplit = str.split(":");
        long j16 = Long.parseLong(strArrSplit[0]);
        return (((j16 * 60) + Long.parseLong(strArrSplit[1])) * 1000) + (Long.parseLong(strArrSplit[2]) * 10);
    }

    private String guessCharsetEncoding(String str) {
        Logger.i(TAG, "CueItemParser.guessCharsetEncoding, filePath: " + str);
        return guessCharsetEncoding(new FileInputStream(str));
    }

    @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.itemparser.AudioPlayListItemParser
    public boolean isParseSuccess() {
        return !this.mTrackInfoList.isEmpty();
    }

    @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.itemparser.AudioPlayListItemParser
    public Iterator<TrackInfo> iterator() {
        return this.mTrackInfoList.iterator();
    }

    @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.itemparser.AudioPlayListItemParser
    public void parse() throws IOException {
        int i16;
        String str;
        String str2;
        File file;
        int i17;
        boolean z16;
        long j16;
        int i18;
        String str3 = "/";
        Logger.i(TAG, "CueItemParser.parse, uri: " + this.mUri);
        File file2 = new File(this.mUri);
        this.mTrackInfoList.clear();
        try {
            try {
                this.mReader = new LineNumberReader(new InputStreamReader(new FileInputStream(file2), guessCharsetEncoding(this.mUri)));
                TrackInfo trackInfo = null;
                String strDelSeprator = null;
                String strDelSeprator2 = null;
                String str4 = null;
                boolean z17 = false;
                long duration = 0;
                int i19 = 0;
                boolean z18 = false;
                int lineNumber = 0;
                while (true) {
                    try {
                        String line = this.mReader.readLine();
                        lineNumber = this.mReader.getLineNumber();
                        if (TextUtils.isEmpty(line)) {
                            if (!this.mTrackInfoList.isEmpty()) {
                                List<TrackInfo> list = this.mTrackInfoList;
                                TrackInfo trackInfo2 = list.get(list.size() - 1);
                                if (duration != 0 && trackInfo2.getRange() != null && ((Long) trackInfo2.getRange().second).longValue() == 0) {
                                    trackInfo2.setEndPostion(duration);
                                }
                                for (int i26 = 0; i26 < this.mTrackInfoList.size(); i26++) {
                                    TrackInfo trackInfo3 = this.mTrackInfoList.get(i26);
                                    if (!TextUtils.isEmpty(strDelSeprator) && TextUtils.isEmpty(trackInfo3.getAlbum())) {
                                        trackInfo3.setAlbum(strDelSeprator);
                                    }
                                    if (!TextUtils.isEmpty(strDelSeprator2) && TextUtils.isEmpty(trackInfo3.getPerformer())) {
                                        trackInfo3.setPerformer(strDelSeprator2);
                                    }
                                }
                            }
                            try {
                                this.mReader.close();
                                return;
                            } catch (Exception e16) {
                                Logger.e(TAG, "LineNumberReader close ex", e16);
                                return;
                            }
                        }
                        if (!z17 && line.trim().toUpperCase().startsWith("PERFORMER")) {
                            strDelSeprator2 = AudioPlayListItemParser.delSeprator(line);
                        }
                        if (z17) {
                            str = strDelSeprator2;
                        } else {
                            str = strDelSeprator2;
                            if (line.trim().toUpperCase().startsWith("TITLE")) {
                                strDelSeprator = AudioPlayListItemParser.delSeprator(line);
                            }
                        }
                        String str5 = strDelSeprator;
                        if (line.trim().toUpperCase().startsWith("FILE")) {
                            if (z17) {
                                z17 = false;
                            }
                            if (duration != 0 && trackInfo != null) {
                                trackInfo.setEndPostion(duration);
                            }
                            String strDelSeprator3 = AudioPlayListItemParser.delSeprator(line);
                            String parent = file2.getParent();
                            if (!parent.endsWith(str3)) {
                                parent = parent + str3;
                            }
                            if (strDelSeprator3.startsWith(str3)) {
                                strDelSeprator3 = strDelSeprator3.substring(1);
                            }
                            String str6 = parent + strDelSeprator3;
                            if (!new File(str6).exists()) {
                                throw new IOException("media file in cue not exist! cue Path: " + this.mUri);
                            }
                            NativeDecoder nativeDecoder = new NativeDecoder();
                            int iInit = nativeDecoder.init(new FileDataSource(str6));
                            if (iInit == 0) {
                                duration = nativeDecoder.getAudioInformation().getDuration();
                                str2 = str3;
                                file = file2;
                            } else {
                                str2 = str3;
                                StringBuilder sb6 = new StringBuilder();
                                file = file2;
                                sb6.append("media item in cue init fail! ret = ");
                                sb6.append(iInit);
                                sb6.append(" ,path: ");
                                sb6.append(str6);
                                Logger.e(TAG, sb6.toString());
                            }
                            nativeDecoder.release();
                            str4 = str6;
                        } else {
                            str2 = str3;
                            file = file2;
                        }
                        if (line.trim().toUpperCase().startsWith("TRACK")) {
                            trackInfo = new TrackInfo(AudioPlayListItemInfo.TYPE_CUE);
                            trackInfo.setFilePath(str4);
                            i17 = i19 + 1;
                            z17 = true;
                        } else {
                            i17 = i19;
                        }
                        if (z17 && line.trim().toUpperCase().startsWith("TITLE")) {
                            trackInfo.setTitle(AudioPlayListItemParser.delSeprator(line));
                        }
                        if (z17 && line.trim().toUpperCase().startsWith("PERFORMER")) {
                            trackInfo.setPerformer(AudioPlayListItemParser.delSeprator(line));
                        }
                        if (i17 == 1 && line.trim().toUpperCase().startsWith("INDEX")) {
                            if (!line.trim().contains(" 01 ")) {
                                throw new IOException("first item in CUE must only have feature \"INDEX 01\"!");
                            }
                            trackInfo.setStartPosition(convertTimeStrToMs(line.trim().split(" 01 ")[1].trim()));
                        }
                        if (i17 < 2 || !line.trim().toUpperCase().startsWith("INDEX")) {
                            z16 = z17;
                            j16 = duration;
                        } else if (line.trim().contains(" 00 ")) {
                            z16 = z17;
                            j16 = duration;
                            this.mTrackInfoList.get(i17 - 2).setEndPostion(convertTimeStrToMs(line.trim().split(" 00 ")[1].trim()));
                            i18 = 1;
                            z18 = true;
                            if (i17 < i18 && line.trim().toUpperCase().startsWith("INDEX") && line.trim().contains(" 01 ")) {
                                this.mTrackInfoList.add(trackInfo);
                                TrackInfo trackInfo4 = new TrackInfo(AudioPlayListItemInfo.TYPE_CUE);
                                trackInfo4.setFilePath(str4);
                                trackInfo = trackInfo4;
                                z18 = false;
                            }
                            i19 = i17;
                            z17 = z16;
                            strDelSeprator = str5;
                            strDelSeprator2 = str;
                            str3 = str2;
                            file2 = file;
                            duration = j16;
                        } else {
                            z16 = z17;
                            j16 = duration;
                            if (!line.trim().contains(" 01 ")) {
                                throw new IOException("item " + i17 + " in CUE have illegel feature \"INDEX\"!");
                            }
                            String strTrim = line.trim().split(" 01 ")[1].trim();
                            trackInfo.setStartPosition(convertTimeStrToMs(strTrim));
                            if (!z18) {
                                this.mTrackInfoList.get(i17 - 2).setEndPostion(convertTimeStrToMs(strTrim));
                            }
                        }
                        i18 = 1;
                        if (i17 < i18) {
                        }
                        i19 = i17;
                        z17 = z16;
                        strDelSeprator = str5;
                        strDelSeprator2 = str;
                        str3 = str2;
                        file2 = file;
                        duration = j16;
                    } catch (IOException e17) {
                        e = e17;
                        i16 = lineNumber;
                        throw new ParseException("Parse Exception occured", e, i16);
                    }
                }
            } catch (Throwable th6) {
                try {
                    this.mReader.close();
                    throw th6;
                } catch (Exception e18) {
                    Logger.e(TAG, "LineNumberReader close ex", e18);
                    throw th6;
                }
            }
        } catch (IOException e19) {
            e = e19;
            i16 = 0;
        }
    }
}
