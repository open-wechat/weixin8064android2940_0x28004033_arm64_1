package us0;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes3.dex */
public final class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f375279d;

    public c0(f0 f0Var) {
        this.f375279d = f0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f375279d;
        e1.n(f0Var.getActivity(), R.string.m_t, R.string.yv, new a0(f0Var), b0.f375277d);
        return true;
    }
}
