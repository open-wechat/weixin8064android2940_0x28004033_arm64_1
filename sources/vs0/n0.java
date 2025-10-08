package vs0;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.y f385828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(com.tencent.mm.mj_template.sns.compose.widget.y yVar) {
        super(1);
        this.f385828d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.mj_template.sns.compose.widget.y yVar = this.f385828d;
        if (!yVar.f66221h && yVar.f66222i != zBooleanValue) {
            yVar.f66221h = true;
        }
        yVar.f66222i = zBooleanValue;
        if (zBooleanValue) {
            yVar.f66215b.invoke();
        } else {
            yVar.f66216c.invoke();
        }
        return oh5.f0.f319900a;
    }
}
