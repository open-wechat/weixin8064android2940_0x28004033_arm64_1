package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class qf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rf f117259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf(rf rfVar) {
        super(0);
        this.f117259d = rfVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f117259d.findViewById(R.id.j8p);
        int i16 = R.id.gcg;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.gcg);
        if (linearLayout != null) {
            i16 = R.id.gch;
            WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.gch);
            if (weImageView != null) {
                i16 = R.id.gci;
                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.gci);
                if (textView != null) {
                    FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                    i16 = R.id.l9h;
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
                                    i16 = R.id.oa1;
                                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.oa1);
                                    if (linearLayout2 != null) {
                                        i16 = R.id.oa2;
                                        TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.oa2);
                                        if (textView2 != null) {
                                            i16 = R.id.oai;
                                            ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.oai);
                                            if (progressBar != null) {
                                                i16 = R.id.oao;
                                                TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.oao);
                                                if (textView3 != null) {
                                                    i16 = R.id.oaq;
                                                    RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.oaq);
                                                    if (relativeLayout != null) {
                                                        i16 = R.id.oat;
                                                        TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.oat);
                                                        if (textView4 != null) {
                                                            i16 = R.id.oav;
                                                            TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.oav);
                                                            if (textView5 != null) {
                                                                return new y32.c0(frameLayout, linearLayout, weImageView, textView, frameLayout, frameLayout2, coordinatorLayout, wxRecyclerView, refreshLoadMoreLayout, linearLayout2, textView2, progressBar, textView3, relativeLayout, textView4, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
