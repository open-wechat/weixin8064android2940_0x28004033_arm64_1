package jh1;

/* loaded from: classes7.dex */
public final /* synthetic */ class s0 extends kotlin.jvm.internal.m implements di5.a {
    public s0(Object obj) {
        super(0, obj, v0.class, "calcConversationListAndSize", "calcConversationListAndSize()I", 0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        v0 v0Var = (v0) this.receiver;
        Object obj = v0Var.f279959r;
        com.tencent.wechat.aff.affroam.g gVar = obj instanceof com.tencent.wechat.aff.affroam.g ? (com.tencent.wechat.aff.affroam.g) obj : null;
        if (gVar == null) {
            i16 = 256;
        } else {
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            r0 r0Var = new r0(f0Var, v0Var);
            v0Var.f279954m = 2;
            ((rd5.t0) rd5.t0.f344539d).g(new m0(v0Var));
            ((rd5.t0) rd5.t0.f344539d).g(new o0(v0Var, gVar, r0Var, f0Var));
            i16 = 0;
        }
        return Integer.valueOf(i16);
    }
}
