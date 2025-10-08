package rc2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class w0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344323d;

    public w0(e1 e1Var) {
        this.f344323d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        e1 e1Var = this.f344323d;
        ViewGroup viewGroup = e1Var.f344176d;
        viewGroup.postDelayed(new a1(viewGroup, e1Var, 1.0f), e1Var.f344189t);
        if (e1Var.f344186q) {
            e1.m(e1Var);
        }
    }
}
