package vi3;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f382479d;

    public b2(n2 n2Var) {
        this.f382479d = n2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        if (cVar.f298297e) {
            boolean z16 = cVar.f298294b;
            n2 n2Var = this.f382479d;
            if (z16) {
                n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.f48537hm4));
            } else {
                n2Var.c(is4.a.r(n2Var.f382644d.getContext(), R.string.f48536hm3));
            }
        }
    }
}
