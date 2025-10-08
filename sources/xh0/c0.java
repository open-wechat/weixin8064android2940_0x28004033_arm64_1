package xh0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import f12.c2;
import f12.j2;
import nt0.kc;
import pp2.o7;
import rd5.t0;
import wq4.i62;

/* loaded from: classes7.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f423605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f423606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f423607f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f423608g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, long j16, long j17, long j18) {
        super(0);
        this.f423605d = d0Var;
        this.f423606e = j16;
        this.f423607f = j17;
        this.f423608g = j18;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        oh5.f0 f0Var;
        int iD;
        o7 o7Var = (o7) n0.c(o7.class);
        long jHashCode = this.f423605d.hashCode();
        long j17 = this.f423606e;
        long j18 = this.f423607f;
        long j19 = this.f423608g;
        if (j18 > j19) {
            j18 = j19;
        }
        d0 d0Var = this.f423605d;
        long j26 = d0Var.f423625u;
        long j27 = d0Var.f423626v;
        String sessionId = d0Var.f423623s;
        String commentScene = d0Var.f423624t;
        j2 j2Var = (j2) o7Var;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (j26 == 0) {
            return f0Var2;
        }
        if (((Boolean) j2Var.f225525d.get(Long.valueOf(jHashCode))) != null) {
            j2Var.f225525d.put(Long.valueOf(jHashCode), Boolean.TRUE);
            long jC = kc.c();
            j2Var.f225529h.put(Long.valueOf(jHashCode), Long.valueOf(jC));
            i62 i62Var = new i62();
            i62Var.set(2, Long.valueOf(jC - i62Var.getInteger(13)));
            i62Var.set(3, Long.valueOf(jC));
            i62Var.set(0, Long.valueOf(j26));
            i62Var.set(1, Long.valueOf(j27));
            Context context = a3.f181960a;
            if (!nt4.d.f314665h) {
                iD = w4.d(context);
            } else if (nt4.d.f314662e == -100) {
                iD = w4.d(context);
                nt4.d.f314662e = iD;
            } else {
                ((t0) t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
                m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
                iD = nt4.d.f314662e;
            }
            i62Var.set(6, Integer.valueOf(iD));
            i62Var.set(5, commentScene);
            i62Var.set(4, sessionId);
            i62Var.set(13, Integer.valueOf((int) j17));
            i62Var.set(14, Integer.valueOf((int) j18));
            StringBuilder sb6 = new StringBuilder("onFirstFrameRender: firstIFrameTimeCost=");
            sb6.append(j17);
            sb6.append(", uiToFirstFrameRenderCost=");
            sb6.append(j18);
            sb6.append(", commentScene=");
            sb6.append(commentScene);
            str2 = ", sessionId=";
            sb6.append(str2);
            sb6.append(sessionId);
            sb6.append(", network_type=");
            sb6.append(i62Var.getInteger(6));
            str5 = ", objectId=";
            sb6.append(str5);
            sb6.append(ah0.v.t(j26));
            str4 = ", liveId=";
            sb6.append(str4);
            sb6.append(ah0.v.t(j27));
            str3 = ", tickerHashCode=";
            sb6.append(str3);
            j16 = jHashCode;
            sb6.append(j16);
            m2.j("FinderLiveQosReportService", sb6.toString(), null);
            str = "FinderLiveQosReportService";
            ah0.v.V(new c2(j2Var, i62Var, "onFirstFrameRender"));
            f0Var = f0Var2;
        } else {
            j16 = jHashCode;
            str = "FinderLiveQosReportService";
            str2 = ", sessionId=";
            str3 = ", tickerHashCode=";
            str4 = ", liveId=";
            str5 = ", objectId=";
            f0Var = null;
        }
        if (f0Var != null) {
            return f0Var2;
        }
        m2.j(str, "onFirstFrameRender: this live is not playing, commentScene=" + commentScene + str2 + sessionId + str5 + ah0.v.t(j26) + str4 + ah0.v.t(j27) + str3 + j16, null);
        return f0Var2;
    }
}
