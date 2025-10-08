package xm2;

import com.tencent.mm.mmpostprocessing.MMPostProcessing;

/* loaded from: classes14.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o5 f425022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(o5 o5Var) {
        super(0);
        this.f425022d = o5Var;
    }

    @Override // di5.a
    public Object invoke() {
        MMPostProcessing mMPostProcessing;
        o5 o5Var = this.f425022d;
        q5 q5Var = o5Var.f425101d;
        r5 r5Var = o5Var.f425099b;
        if (o5Var.f425102e != 0 && o5Var.f425100c != 0 && q5Var != null && r5Var != null) {
            synchronized (s5.f425165g) {
                s5 s5Var = s5.f425166h;
                mMPostProcessing = s5Var != null ? s5Var.f425170c : null;
            }
            if (mMPostProcessing != null) {
                o5 o5Var2 = this.f425022d;
                mMPostProcessing.onFrameAvailable(o5Var2.f425100c, q5Var.f425127a, o5Var2.f425102e, r5Var.f425149b);
            }
        }
        return oh5.f0.f319900a;
    }
}
