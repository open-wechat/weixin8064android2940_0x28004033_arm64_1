package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class ui extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f431910d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f431911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(ViewGroup viewGroup, FinderJumpInfo finderJumpInfo) {
        super(0);
        this.f431910d = viewGroup;
        this.f431911e = finderJumpInfo;
    }

    @Override // di5.a
    public Object invoke() {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Context context = this.f431910d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderJumpInfo info = this.f431911e;
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429624n = 0;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        return oh5.f0.f319900a;
    }
}
