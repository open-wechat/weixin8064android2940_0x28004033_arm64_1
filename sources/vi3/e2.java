package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f382511d;

    public e2(n2 n2Var) {
        this.f382511d = n2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        n2 n2Var = this.f382511d;
        if (z16) {
            n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.hm_));
        } else {
            n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.hm9));
        }
    }
}
