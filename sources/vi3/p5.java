package vi3;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes13.dex */
public final class p5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r5 f382672d;

    public p5(r5 r5Var) {
        this.f382672d = r5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        r5 r5Var = this.f382672d;
        if (!z16) {
            kotlinx.coroutines.l.d(r5Var.f382691f, null, null, new o5(r5Var, null), 3, null);
        } else {
            u7.m(r5Var.f382690e.getContext(), is4.a.r(r5Var.f382690e.getContext(), R.string.hmk));
            kotlinx.coroutines.l.d(r5Var.f382691f, null, null, new n5(r5Var, null), 3, null);
        }
    }
}
