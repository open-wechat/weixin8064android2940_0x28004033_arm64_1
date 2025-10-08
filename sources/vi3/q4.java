package vi3;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes13.dex */
public final class q4 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f382679d;

    public q4(s4 s4Var) {
        this.f382679d = s4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16 = ((li3.c) obj).f298294b;
        s4 s4Var = this.f382679d;
        if (!z16) {
            kotlinx.coroutines.l.d(s4Var.f382719f, null, null, new p4(s4Var, null), 3, null);
        } else {
            u7.m(s4Var.f382718e.getContext(), is4.a.r(s4Var.f382718e.getContext(), R.string.hml));
            kotlinx.coroutines.l.d(s4Var.f382719f, null, null, new o4(s4Var, null), 3, null);
        }
    }
}
