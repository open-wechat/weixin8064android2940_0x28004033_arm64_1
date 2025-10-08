package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f382487d;

    public c2(n2 n2Var) {
        this.f382487d = n2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        n2 n2Var = this.f382487d;
        if (z16) {
            n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.hm6));
        } else {
            n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.f48538hm5));
        }
    }
}
