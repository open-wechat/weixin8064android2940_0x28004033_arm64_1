package rf0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: f */
    public static final e f344876f = new e();

    /* renamed from: a */
    public List f344877a = null;

    /* renamed from: b */
    public List f344878b = null;

    /* renamed from: c */
    public String f344879c = null;

    /* renamed from: d */
    public boolean f344880d = false;

    /* renamed from: e */
    public og0.e f344881e = null;

    public e() {
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new a(this));
        rh.i.f345935c.b(new c(this));
    }

    public static String b() throws IOException {
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6d2cb220", "details_json");
        if (wxUdrResourceMa == null) {
            m2.e("Kara.DiscoveryReddotEnv", "get details_json failed", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        try {
            FileReader fileReader = new FileReader(wxUdrResourceMa.getPath());
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb6.append(line);
                        sb6.append("\n");
                    } finally {
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } finally {
            }
        } catch (IOException e16) {
            m2.n("Kara.DiscoveryReddotEnv", e16, "read file error", new Object[0]);
        }
        return sb6.toString();
    }

    public synchronized void a() {
        if (this.f344880d) {
            this.f344880d = false;
            List list = this.f344877a;
            if (list != null) {
                list.clear();
                this.f344877a = null;
            }
            List list2 = this.f344878b;
            if (list2 != null) {
                list2.clear();
                this.f344878b = null;
            }
            og0.e eVar = this.f344881e;
            if (eVar != null) {
                synchronized (eVar) {
                    org.tensorflow.lite.d dVar = eVar.f319452a;
                    if (dVar != null) {
                        dVar.close();
                        eVar.f319452a = null;
                    }
                }
                this.f344881e = null;
            }
        }
    }

    public List c() throws JSONException, IOException {
        if (this.f344877a == null) {
            ArrayList arrayList = new ArrayList();
            String strB = b();
            if (TextUtils.isEmpty(strB)) {
                m2.e("Kara.DiscoveryReddotEnv", "get details_json failed", null);
            } else {
                try {
                    JSONArray jSONArray = new JSONObject(strB).getJSONArray("feature_names");
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList.add(jSONArray.getString(i16));
                    }
                } catch (JSONException e16) {
                    m2.n("Kara.DiscoveryReddotEnv", e16, "json parse error", new Object[0]);
                }
            }
            this.f344877a = arrayList;
        }
        return this.f344877a;
    }

    public List d() throws JSONException, IOException {
        if (this.f344878b == null) {
            ArrayList arrayList = new ArrayList();
            String strB = b();
            if (TextUtils.isEmpty(strB)) {
                m2.e("Kara.DiscoveryReddotEnv", "get details_json failed", null);
            } else {
                try {
                    JSONArray jSONArray = new JSONObject(strB).getJSONArray("label_names");
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList.add(jSONArray.getString(i16));
                    }
                } catch (JSONException e16) {
                    m2.n("Kara.DiscoveryReddotEnv", e16, "json parse error", new Object[0]);
                }
            }
            this.f344878b = arrayList;
        }
        return this.f344878b;
    }

    public synchronized boolean e() {
        String string;
        boolean zEquals;
        this.f344880d = false;
        if (!lg0.c.a()) {
            m2.e("Kara.DiscoveryReddotEnv", "PredictEnv.init failed", null);
            return false;
        }
        if (!f()) {
            m2.e("Kara.DiscoveryReddotEnv", "model init failed", null);
            return false;
        }
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            string = null;
        } else {
            try {
                string = new JSONObject(strB).getString("tflite_md5");
            } catch (JSONException e16) {
                m2.n("Kara.DiscoveryReddotEnv", e16, "checkMd5 json parse error", new Object[0]);
            }
        }
        this.f344879c = string;
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6d2cb220", "discovery_reddot_model_tflite");
        if (wxUdrResourceMa == null) {
            m2.e("Kara.DiscoveryReddotEnv", "discovery_reddot_model_tfliteFile is null", null);
            zEquals = false;
        } else {
            zEquals = TextUtils.equals(wxUdrResourceMa.getMd5(), this.f344879c);
        }
        if (!zEquals) {
            m2.e("Kara.DiscoveryReddotEnv", "check md5 failed", null);
            return false;
        }
        if (!g()) {
            m2.e("Kara.DiscoveryReddotEnv", "initPredictor failed", null);
            return false;
        }
        m2.j("Kara.DiscoveryReddotEnv", "env init success", null);
        this.f344880d = true;
        return true;
    }

    public final boolean f() {
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6d2cb220", "details_json");
        WxUdrResource wxUdrResourceMa2 = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6d2cb220", "discovery_reddot_model_tflite");
        if (wxUdrResourceMa != null && wxUdrResourceMa2 != null) {
            this.f344877a = c();
            this.f344878b = d();
            if (this.f344877a.size() != 0 && this.f344878b.size() != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() throws IOException {
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6d2cb220", "discovery_reddot_model_tflite");
        boolean z16 = false;
        if (wxUdrResourceMa == null) {
            m2.e("Kara.DiscoveryReddotEnv", "discovery_reddot_model_tfliteFile is null", null);
            return false;
        }
        String path = wxUdrResourceMa.getPath();
        og0.e eVar = new og0.e(path);
        try {
            z7 z7VarA = z7.a(path);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(z7VarA.toString(), "rw");
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, randomAccessFile.getFilePointer(), randomAccessFile.getFilePointer() + randomAccessFile.length());
                m2.j("Kara.TfLiteMultiClassifyPredict", "get mappedByteBuffer succ", null);
                eVar.f319452a = new org.tensorflow.lite.d(map.asReadOnlyBuffer());
                m2.j("Kara.TfLiteMultiClassifyPredict", "get Interpreter succ", null);
                z16 = true;
            } else {
                m2.e("Kara.TfLiteMultiClassifyPredict", "model file not exists:".concat(path), null);
            }
        } catch (Exception e16) {
            m2.e("Kara.TfLiteMultiClassifyPredict", "load model error!", null);
            m2.n("Kara.TfLiteMultiClassifyPredict", e16, "", new Object[0]);
        }
        if (z16) {
            m2.j("Kara.DiscoveryReddotEnv", "Predictor init success", null);
            this.f344881e = eVar;
        } else {
            m2.e("Kara.DiscoveryReddotEnv", "Predictor init fail", null);
        }
        return z16;
    }
}
