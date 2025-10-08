package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f128064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        super(0);
        this.f128064d = finderAtFeedManageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f128064d.findViewById(R.id.a5p);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        int i16 = R.id.a5q;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.a5q);
        if (textView != null) {
            i16 = R.id.a5r;
            Button button = (Button) q5.b.a(viewFindViewById, R.id.a5r);
            if (button != null) {
                i16 = R.id.a5s;
                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.a5s);
                if (textView2 != null) {
                    i16 = R.id.a5t;
                    TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.a5t);
                    if (textView3 != null) {
                        i16 = R.id.backBtn;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.backBtn);
                        if (linearLayout2 != null) {
                            i16 = R.id.l9h;
                            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.l9h);
                            if (frameLayout != null) {
                                i16 = R.id.l9m;
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(viewFindViewById, R.id.l9m);
                                if (coordinatorLayout != null) {
                                    i16 = R.id.f42764la3;
                                    WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.f42764la3);
                                    if (wxRecyclerView != null) {
                                        i16 = R.id.m6e;
                                        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                                        if (refreshLoadMoreLayout != null) {
                                            i16 = R.id.f43502oa1;
                                            TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.f43502oa1);
                                            if (textView4 != null) {
                                                i16 = R.id.oai;
                                                ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.oai);
                                                if (progressBar != null) {
                                                    i16 = R.id.oao;
                                                    TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.oao);
                                                    if (textView5 != null) {
                                                        i16 = R.id.oav;
                                                        TextView textView6 = (TextView) q5.b.a(viewFindViewById, R.id.oav);
                                                        if (textView6 != null) {
                                                            return new y32.d(linearLayout, linearLayout, textView, button, textView2, textView3, linearLayout2, frameLayout, coordinatorLayout, wxRecyclerView, refreshLoadMoreLayout, textView4, progressBar, textView5, textView6);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
