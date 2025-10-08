package vs0;

import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;

/* loaded from: classes6.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ es0.b1 f385717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f385718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(es0.b1 b1Var, u2 u2Var) {
        super(2);
        this.f385717d = b1Var;
        this.f385718e = u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        int i16 = k1.f385814a;
        if (((Boolean) this.f385718e.getValue()).booleanValue()) {
            m2.j("MicroMsg.SnsTemplateUIPage", "TemplateUIPage: no need to mute music", null);
        } else {
            m2.j("MicroMsg.SnsTemplateUIPage", "TemplateUIPage: muteMusic " + zBooleanValue, null);
            es0.b1 b1Var = this.f385717d;
            if (zBooleanValue2) {
                b1Var.f223357h.invoke(Boolean.valueOf(zBooleanValue), b1Var.f223354e.getValue());
            } else {
                b1Var.f223356g.invoke(Boolean.valueOf(zBooleanValue), b1Var.f223354e.getValue());
            }
        }
        return oh5.f0.f319900a;
    }
}
