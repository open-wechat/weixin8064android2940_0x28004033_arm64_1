package jc4;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ f0 f279154d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var) {
        super(2);
        this.f279154d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String taskId = (String) obj2;
        kotlin.jvm.internal.o.g(taskId, "taskId");
        ah0.v.V(new b0(taskId, this.f279154d, iIntValue));
        return oh5.f0.f319900a;
    }
}
