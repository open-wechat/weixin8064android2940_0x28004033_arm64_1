package vk2;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(l1 l1Var) {
        super(2);
        this.f383746d = l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 0) {
            l1 l1Var = this.f383746d;
            if (iIntValue >= 0 && iIntValue < l1Var.getItemCount()) {
                ah0.v.V(new d0(l1Var, iIntValue));
            }
        }
        return oh5.f0.f319900a;
    }
}
