package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f127459d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var) {
        super(0);
        this.f127459d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f127459d.findViewById(R.id.che);
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        int i16 = R.id.dft;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.dft);
        if (textView != null) {
            i16 = R.id.dg3;
            FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.dg3);
            if (frameLayout2 != null) {
                i16 = R.id.e7w;
                WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.e7w);
                if (wxRecyclerView != null) {
                    i16 = R.id.ilt;
                    ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.ilt);
                    if (progressBar != null) {
                        i16 = R.id.lr8;
                        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(viewFindViewById, R.id.lr8);
                        if (finderRefreshLayout != null) {
                            i16 = R.id.m2g;
                            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.m2g);
                            if (textView2 != null) {
                                return new y32.b(frameLayout, frameLayout, textView, frameLayout2, wxRecyclerView, progressBar, finderRefreshLayout, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
