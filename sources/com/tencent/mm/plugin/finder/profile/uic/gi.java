package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class gi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ hi f116825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi(hi hiVar) {
        super(0);
        this.f116825d = hiVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f116825d.findViewById(R.id.j8p);
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        int i16 = R.id.l9h;
        FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.l9h);
        if (frameLayout2 != null) {
            i16 = R.id.l9m;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(viewFindViewById, R.id.l9m);
            if (coordinatorLayout != null) {
                i16 = R.id.la3;
                WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.la3);
                if (wxRecyclerView != null) {
                    i16 = R.id.m6e;
                    RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                    if (refreshLoadMoreLayout != null) {
                        i16 = R.id.oai;
                        ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.oai);
                        if (progressBar != null) {
                            i16 = R.id.oao;
                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.oao);
                            if (textView != null) {
                                i16 = R.id.oav;
                                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.oav);
                                if (textView2 != null) {
                                    return new y32.h0(frameLayout, frameLayout, frameLayout2, coordinatorLayout, wxRecyclerView, refreshLoadMoreLayout, progressBar, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
