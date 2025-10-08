package vs0;

import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ es0.b1 f385701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f385702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.t0 f385703f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f385704g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f385705h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(es0.b1 b1Var, di5.l lVar, com.tencent.mm.mj_template.sns.compose.widget.t0 t0Var, u2 u2Var, u2 u2Var2) {
        super(0);
        this.f385701d = b1Var;
        this.f385702e = lVar;
        this.f385703f = t0Var;
        this.f385704g = u2Var;
        this.f385705h = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.SnsTemplateUIPage", "TemplateUIPage: on search btn clicked", null);
        a aVar = a.f385692m;
        int i16 = k1.f385814a;
        u2 u2Var = this.f385704g;
        u2Var.setValue(aVar);
        this.f385705h.setValue(Boolean.valueOf(((Boolean) this.f385701d.f223353d.getValue()).booleanValue()));
        this.f385702e.invoke(k1.e(u2Var));
        com.tencent.mm.mj_template.sns.compose.widget.t0 t0Var = this.f385703f;
        if (t0Var != null) {
            t0Var.a();
        }
        return oh5.f0.f319900a;
    }
}
