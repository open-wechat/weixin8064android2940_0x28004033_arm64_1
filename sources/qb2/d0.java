package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f334251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(0);
        this.f334251d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        f0 f0Var = this.f334251d;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = f0Var.f334325b;
        Context context = k0Var2 != null ? k0Var2.getContext() : null;
        if (context != null) {
            CharSequence charSequenceB = f0.b(f0Var, f0Var.f334333j, f0Var.f334329f);
            int i16 = f0Var.f334326c;
            if (i16 == 1 || i16 == 2) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var3 = f0Var.f334325b;
                if (k0Var3 != null) {
                    if (charSequenceB == null) {
                        charSequenceB = context.getString(R.string.d5r, Integer.valueOf(f0Var.f334329f));
                        kotlin.jvm.internal.o.f(charSequenceB, "getString(...)");
                    }
                    k0Var3.updateVerificationCountDownTip(charSequenceB);
                }
            } else if (i16 == 3) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var4 = f0Var.f334325b;
                if (k0Var4 != null) {
                    if (charSequenceB == null) {
                        charSequenceB = context.getString(R.string.d5q, Integer.valueOf(f0Var.f334329f));
                        kotlin.jvm.internal.o.f(charSequenceB, "getString(...)");
                    }
                    k0Var4.updateVerificationCountDownTip(charSequenceB);
                }
            } else if (i16 == 5 && (k0Var = f0Var.f334325b) != null) {
                k0Var.updateVerificationCountDownTip(charSequenceB);
            }
        }
        return oh5.f0.f319900a;
    }
}
