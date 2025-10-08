package vs0;

import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;

/* loaded from: classes6.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f385790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.t0 f385791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385792f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f385793g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(di5.l lVar, com.tencent.mm.mj_template.sns.compose.widget.t0 t0Var, u2 u2Var, u2 u2Var2) {
        super(0);
        this.f385790d = lVar;
        this.f385791e = t0Var;
        this.f385792f = u2Var;
        this.f385793g = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.mj_template.sns.compose.widget.t0 t0Var;
        StringBuilder sb6 = new StringBuilder("dismissBottomSheet ");
        u2 u2Var = this.f385792f;
        sb6.append(k1.c(u2Var));
        m2.j("MicroMsg.SnsTemplateUIPage", sb6.toString(), null);
        if (k1.c(u2Var)) {
            u2Var.setValue(Boolean.FALSE);
            this.f385790d.invoke(null);
            if (k1.e(this.f385793g) == a.f385692m && (t0Var = this.f385791e) != null) {
                t0Var.c();
            }
        }
        return oh5.f0.f319900a;
    }
}
