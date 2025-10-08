package g33;

import com.tencent.mm.plugin.magicbrush.jsapi.network.download.MBJsEventOnDownloadTaskStateChange;
import j23.n0;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f235848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f235849b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f235850c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f235851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f235852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f235853f;

    public c(d dVar, String str, String str2, boolean z16, String str3) {
        this.f235849b = dVar;
        this.f235850c = str;
        this.f235851d = str2;
        this.f235852e = z16;
        this.f235853f = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e  */
    @Override // j23.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r24, java.lang.String r25, java.lang.Object r26, org.json.JSONObject r27, java.util.Map r28, java.util.Map r29, java.util.Map r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g33.c.a(int, java.lang.String, java.lang.Object, org.json.JSONObject, java.util.Map, java.util.Map, java.util.Map):void");
    }

    @Override // j23.n0
    public void b(JSONObject jSONObject, int i16) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        this.f235848a = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("downloadTaskId", this.f235851d);
        jSONObject2.put("state", "headersReceived");
        jSONObject2.put("header", this.f235848a);
        String string = jSONObject2.toString();
        o.f(string, "toString(...)");
        MBJsEventOnDownloadTaskStateChange mBJsEventOnDownloadTaskStateChange = new MBJsEventOnDownloadTaskStateChange();
        mBJsEventOnDownloadTaskStateChange.f139166e = string;
        this.f235849b.t(mBJsEventOnDownloadTaskStateChange);
    }

    @Override // j23.n0
    public void c(int i16, String str, String str2, Map map) throws JSONException {
        d dVar = this.f235849b;
        String str3 = this.f235850c;
        String str4 = this.f235851d;
        if (d.u(dVar, str3, str4)) {
            return;
        }
        dVar.v(str3, str4, i16, str);
    }

    @Override // j23.n0
    public void d(int i16, long j16, long j17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("downloadTaskId", this.f235851d);
        jSONObject.put("state", "progressUpdate");
        jSONObject.put("progress", i16);
        jSONObject.put("totalBytesWritten", j16);
        jSONObject.put("totalBytesExpectedToWrite", j17);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        MBJsEventOnDownloadTaskStateChange mBJsEventOnDownloadTaskStateChange = new MBJsEventOnDownloadTaskStateChange();
        mBJsEventOnDownloadTaskStateChange.f139166e = string;
        this.f235849b.t(mBJsEventOnDownloadTaskStateChange);
    }
}
