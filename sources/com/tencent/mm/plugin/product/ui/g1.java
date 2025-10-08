package com.tencent.mm.plugin.product.ui;

import android.widget.ScrollView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f144486d;

    public g1(h1 h1Var) {
        this.f144486d = h1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScrollView scrollView = (ScrollView) this.f144486d.f144492a.findViewById(R.id.jaq);
        if (scrollView != null) {
            scrollView.pageScroll(33);
        }
    }
}
