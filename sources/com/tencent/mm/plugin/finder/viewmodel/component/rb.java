package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f127655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(FinderEmojiListUIC finderEmojiListUIC) {
        super(0);
        this.f127655d = finderEmojiListUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f127655d.findViewById(R.id.j8p);
        int i16 = R.id.dbv;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.dbv);
        if (frameLayout != null) {
            FrameLayout frameLayout2 = (FrameLayout) viewFindViewById;
            i16 = R.id.f42764la3;
            WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.f42764la3);
            if (wxRecyclerView != null) {
                i16 = R.id.m6g;
                FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(viewFindViewById, R.id.m6g);
                if (finderRefreshLayout != null) {
                    i16 = R.id.oai;
                    ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.oai);
                    if (progressBar != null) {
                        i16 = R.id.oao;
                        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.oao);
                        if (textView != null) {
                            i16 = R.id.oav;
                            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.oav);
                            if (textView2 != null) {
                                return new y32.l(frameLayout2, frameLayout, frameLayout2, wxRecyclerView, finderRefreshLayout, progressBar, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
