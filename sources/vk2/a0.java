package vk2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;
import wq4.sx1;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(l1 l1Var) {
        super(1);
        this.f383711d = l1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sx1 it = (sx1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l1 l1Var = this.f383711d;
        uk2.h1 h1Var = l1Var.f383836w;
        if (h1Var != null) {
            uk2.h1.O(h1Var, null, 0, true, false, 8, null);
        }
        Context context = l1Var.f383824h;
        u7.i(context, context.getString(R.string.lqw), R.raw.icons_outlined_done);
        return oh5.f0.f319900a;
    }
}
