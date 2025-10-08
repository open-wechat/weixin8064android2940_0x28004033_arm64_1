package fs4;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import org.json.JSONObject;
import p53.t0;
import sn0.g0;
import wk5.i0;

/* loaded from: classes14.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233177d;

    /* renamed from: e */
    public final /* synthetic */ long f233178e;

    public a0(String str, long j16) {
        this.f233177d = str;
        this.f233178e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        d0 d0Var = d0.f233201a;
        String str2 = this.f233177d;
        VideoSendReporterStruct videoSendReporterStructB = d0.b(d0Var, d0.c(d0Var, str2));
        videoSendReporterStructB.f58702k = 2L;
        videoSendReporterStructB.f58705n = videoSendReporterStructB.b("MsgId", String.valueOf(this.f233178e), true);
        t2 t2VarG = b3.g(str2);
        if (t2VarG != null) {
            String str3 = this.f233177d;
            i8 i8VarK = g0.U0.k(t2VarG.h(), t2VarG.f9977n);
            if (!x8.K0(t2VarG.f())) {
                str = "getService(...)";
                videoSendReporterStructB.f58700i = w6.l(t2VarG.f());
            } else if (x8.K0(t2VarG.S)) {
                bv4.m mVarC = n0.c(t0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                str = "getService(...)";
                videoSendReporterStructB.f58700i = w6.l(t0.G5((t0) mVarC, i8VarK, v55.w.f378991s, str3, false, 8, null));
            } else {
                str = "getService(...)";
                if (x8.K0(t2VarG.h()) && t2VarG.f9977n > 0 && i8VarK != null) {
                    bv4.m mVarC2 = n0.c(dp4.m.class);
                    kotlin.jvm.internal.o.f(mVarC2, str);
                    videoSendReporterStructB.f58700i = w6.l(dp4.m.gd((dp4.m) mVarC2, i8VarK, false, 2, null));
                }
            }
            bv4.m mVarC3 = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC3, str);
            videoSendReporterStructB.f58701j = w6.l(t0.G5((t0) mVarC3, i8VarK, v55.w.f378991s, str3, false, 8, null));
        }
        JSONObject jSONObject = x8.K0(videoSendReporterStructB.f58704m) ? new JSONObject() : new JSONObject(videoSendReporterStructB.f58704m);
        d0.a(d0Var, str2, jSONObject);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        videoSendReporterStructB.f58704m = videoSendReporterStructB.b("ExtraInfo", i0.s(string, ',', ';', false, 4, null), true);
        videoSendReporterStructB.k();
        if (str2 == null) {
            return;
        }
        d0.f233202b.remove(str2);
    }
}
