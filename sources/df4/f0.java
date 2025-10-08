package df4;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import wq4.a05;
import wq4.bq3;
import wq4.fy6;
import wq4.zz4;

/* loaded from: classes10.dex */
public final class f0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ i0 f210961a;

    /* renamed from: b */
    public final /* synthetic */ Activity f210962b;

    /* renamed from: c */
    public final /* synthetic */ af4.n f210963c;

    /* renamed from: d */
    public final /* synthetic */ int f210964d;

    /* renamed from: e */
    public final /* synthetic */ String f210965e;

    /* renamed from: f */
    public final /* synthetic */ String f210966f;

    /* renamed from: g */
    public final /* synthetic */ zz4 f210967g;

    public f0(i0 i0Var, Activity activity, af4.n nVar, int i16, String str, String str2, zz4 zz4Var) {
        this.f210961a = i0Var;
        this.f210962b = activity;
        this.f210963c = nVar;
        this.f210964d = i16;
        this.f210965e = str;
        this.f210966f = str2;
        this.f210967g = zz4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        bq3 bq3Var;
        String str;
        int i16;
        String str2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WeCoinMidasInitializer", "prepareWecoinRecharge errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        i0 i0Var = this.f210961a;
        i0Var.f210990d = null;
        Activity activity = this.f210962b;
        i0Var.f(activity, false);
        boolean zH = ff4.h.h(fVar);
        af4.n nVar = this.f210963c;
        if (zH) {
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            a05 a05Var = (a05) resp;
            if (a05Var == null || (bq3Var = a05Var.f394344h) == null) {
                a aVar = new a(fVar.f66520a, fVar.f66521b, fVar.f66522c, null, 8, null);
                af4.o oVar = nVar.f2919d;
                Objects.toString(aVar);
                ff4.h.e(activity, aVar, new g0(aVar, oVar));
                this.f210961a.e(this.f210964d, this.f210965e, this.f210966f, 3, 3, fVar.f66521b, fVar.f66522c);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 22);
            } else {
                Activity activity2 = this.f210962b;
                String str3 = this.f210966f;
                int i17 = this.f210964d;
                String str4 = this.f210965e;
                kotlin.jvm.internal.o.f(resp, "resp");
                ff4.h.k("MicroMsg.WeCoinMidasInitializer", resp);
                fy6 fy6Var = new fy6();
                fy6Var.f399505d = this.f210967g.f416514d;
                a05 a05Var2 = (a05) fVar.f66523d;
                d dVar = new d(a05Var2, fy6Var);
                af4.o oVar2 = nVar.f2919d;
                Objects.toString(dVar);
                if (a05Var2 != null) {
                    str = str4;
                    i16 = i17;
                    str2 = str3;
                    ff4.h.f(activity2, a05Var2.f394344h, new c0(fy6Var.f399505d, i0Var, activity2, a05Var2, nVar, str2, oVar2));
                } else {
                    str = str4;
                    i16 = i17;
                    str2 = str3;
                }
                i0Var.e(i16, str, str2, 3, 3, fVar.f66521b, bq3Var.f395825d);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(1581, 27);
                g0Var.y(1581, 22);
            }
        } else {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null) {
                m2.e("MicroMsg.WeCoinMidasInitializer", "cgiBack.resp is null", null);
                a aVar2 = new a(3, -1, "", null, 8, null);
                af4.o oVar3 = nVar.f2919d;
                Objects.toString(aVar2);
                ff4.h.e(activity, aVar2, new g0(aVar2, oVar3));
                this.f210961a.e(this.f210964d, this.f210965e, this.f210966f, 3, 3, 3, "callback resp is null");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 22);
            } else {
                a05 a05Var3 = (a05) fVar2;
                i0 i0Var2 = this.f210961a;
                int i18 = this.f210964d;
                String str5 = this.f210965e;
                String str6 = this.f210966f;
                Activity activity3 = this.f210962b;
                m2.j("MicroMsg.WeCoinMidasInitializer", "prepareWecoinRecharge, product_id: " + nVar.f2921f, null);
                ff4.h.k("MicroMsg.WeCoinMidasInitializer", a05Var3);
                i0Var2.e(i18, str5, str6, 3, 3, 0, "");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 21);
                i0Var2.d(activity3, a05Var3, "release", nVar, str6);
            }
        }
        return oh5.f0.f319900a;
    }
}
