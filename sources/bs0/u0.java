package bs0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ es0.b1 f17678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(es0.b1 b1Var) {
        super(2);
        this.f17678d = b1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        m2.j("MicroMsg.MultiTemplatePreviewPage", "TemplateUIPage: muteMusic " + zBooleanValue, null);
        es0.b1 b1Var = this.f17678d;
        if (zBooleanValue2) {
            b1Var.f223357h.invoke(Boolean.valueOf(zBooleanValue), b1Var.f223354e.getValue());
        } else {
            b1Var.f223356g.invoke(Boolean.valueOf(zBooleanValue), b1Var.f223354e.getValue());
        }
        return oh5.f0.f319900a;
    }
}
