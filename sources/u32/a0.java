package u32;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f369275d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f369276e;

    /* renamed from: f */
    public final /* synthetic */ k0 f369277f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c75.s0 s0Var, FinderJumpInfo finderJumpInfo, k0 k0Var) {
        super(1);
        this.f369275d = s0Var;
        this.f369276e = finderJumpInfo;
        this.f369277f = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f369275d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.l0 l0Var = new y42.l0(this.f369276e);
        l0Var.f429616f = this.f369277f.f369371e.S();
        y42.t2.g(t2Var, context, l0Var, 0, this.f369275d, 4, null);
        return oh5.f0.f319900a;
    }
}
