package y31;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.p5;
import lb1.j2;
import lb1.l2;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f428966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f428967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a41.d f428968f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j2 j2Var, p5 p5Var, a41.d dVar) {
        super(0);
        this.f428966d = j2Var;
        this.f428967e = p5Var;
        this.f428968f = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        String appId;
        j2 j2Var = this.f428966d;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297179k);
            kotlin.jvm.internal.o.d(lValueOf);
            j2Var.f297179k = lValueOf.longValue() + 1;
        }
        p5 p5Var = this.f428967e;
        String appId2 = p5Var.getAppId();
        if (appId2 != null) {
            l2.f297218a.c(appId2);
        }
        Context f139119d = p5Var.getF139119d();
        if (f139119d != null && (appId = p5Var.getAppId()) != null) {
            lb1.g0 g0VarA = lb1.l1.f297216a.a();
            String strF1 = p5Var.f1();
            if (strF1 == null) {
                strF1 = "";
            }
            g0VarA.B3(f139119d, appId, strF1, new e0(this.f428968f, p5Var));
        }
        return oh5.f0.f319900a;
    }
}
