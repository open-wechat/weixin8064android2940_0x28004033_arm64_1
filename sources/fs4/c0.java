package fs4;

import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes14.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233192d;

    /* renamed from: e */
    public final /* synthetic */ long f233193e;

    /* renamed from: f */
    public final /* synthetic */ long f233194f;

    /* renamed from: g */
    public final /* synthetic */ long f233195g;

    /* renamed from: h */
    public final /* synthetic */ boolean f233196h;

    /* renamed from: i */
    public final /* synthetic */ long f233197i;

    /* renamed from: m */
    public final /* synthetic */ String f233198m;

    /* renamed from: n */
    public final /* synthetic */ int f233199n;

    /* renamed from: o */
    public final /* synthetic */ int f233200o;

    public c0(String str, long j16, long j17, long j18, boolean z16, long j19, String str2, int i16, int i17) {
        this.f233192d = str;
        this.f233193e = j16;
        this.f233194f = j17;
        this.f233195g = j18;
        this.f233196h = z16;
        this.f233197i = j19;
        this.f233198m = str2;
        this.f233199n = i16;
        this.f233200o = i17;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        d0 d0Var = d0.f233201a;
        String str = this.f233192d;
        VideoSendReporterStruct videoSendReporterStructC = d0.c(d0Var, str);
        long j16 = this.f233193e;
        if (j16 != 0) {
            videoSendReporterStructC.f58699h = j16;
        }
        long j17 = this.f233194f;
        if (j17 != 0) {
            videoSendReporterStructC.f58700i = j17;
        }
        long j18 = this.f233195g;
        if (j18 != 0) {
            videoSendReporterStructC.f58701j = j18;
        }
        if (videoSendReporterStructC.f58697f == 0) {
            videoSendReporterStructC.f58697f = this.f233196h ? 1L : 2L;
        }
        long j19 = this.f233197i;
        if (j19 != 0) {
            videoSendReporterStructC.f58696e = j19;
        }
        String str2 = this.f233198m;
        if (str2 != null) {
            videoSendReporterStructC.f58698g = videoSendReporterStructC.b("ToUsername", str2, true);
        }
        VideoSendReporterStruct videoSendReporterStructB = d0.b(d0Var, videoSendReporterStructC);
        JSONObject jSONObject = x8.K0(videoSendReporterStructB.f58704m) ? new JSONObject() : new JSONObject(videoSendReporterStructB.f58704m);
        jSONObject.put("cdnErrorCode", this.f233199n);
        d0.a(d0Var, str, jSONObject);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        videoSendReporterStructB.f58704m = videoSendReporterStructB.b("ExtraInfo", i0.s(string, ',', ';', false, 4, null), true);
        videoSendReporterStructB.f58703l = this.f233200o;
        videoSendReporterStructB.f58702k = 3L;
        videoSendReporterStructB.k();
        if (str == null) {
            return;
        }
        d0.f233202b.remove(str);
    }
}
