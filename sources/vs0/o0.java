package vs0;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.y f385836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(com.tencent.mm.mj_template.sns.compose.widget.y yVar) {
        super(1);
        this.f385836d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.mj_template.sns.compose.widget.y yVar = this.f385836d;
        yVar.f66221h = false;
        if (zBooleanValue) {
            yVar.f66217d.invoke();
        } else {
            yVar.f66218e.invoke();
        }
        return oh5.f0.f319900a;
    }
}
