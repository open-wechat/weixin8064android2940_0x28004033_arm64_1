package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class ti extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122126d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f122126d.findViewById(R.id.t99);
        int i16 = R.id.g2i;
        View viewA = q5.b.a(viewFindViewById, R.id.g2i);
        if (viewA != null) {
            int i17 = R.id.hqw;
            WeImageView weImageView = (WeImageView) q5.b.a(viewA, R.id.hqw);
            if (weImageView != null) {
                i17 = R.id.avy;
                TextView textView = (TextView) q5.b.a(viewA, R.id.avy);
                if (textView != null) {
                    i17 = R.id.jeu;
                    ImageView imageView = (ImageView) q5.b.a(viewA, R.id.jeu);
                    if (imageView != null) {
                        i17 = R.id.jew;
                        ImageView imageView2 = (ImageView) q5.b.a(viewA, R.id.jew);
                        if (imageView2 != null) {
                            i17 = R.id.jex;
                            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewA, R.id.jex);
                            if (linearLayout != null) {
                                i17 = R.id.f42258jf3;
                                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewA, R.id.f42258jf3);
                                if (relativeLayout != null) {
                                    i17 = R.id.jfb;
                                    TextView textView2 = (TextView) q5.b.a(viewA, R.id.jfb);
                                    if (textView2 != null) {
                                        i17 = R.id.rwy;
                                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewA, R.id.rwy);
                                        if (linearLayout2 != null) {
                                            i17 = R.id.jfv;
                                            TextView textView3 = (TextView) q5.b.a(viewA, R.id.jfv);
                                            if (textView3 != null) {
                                                i17 = R.id.kqg;
                                                LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewA, R.id.kqg);
                                                if (linearLayout3 != null) {
                                                    y32.m0 m0Var = new y32.m0((FrameLayout) viewA, weImageView, textView, imageView, imageView2, linearLayout, relativeLayout, textView2, linearLayout2, textView3, linearLayout3);
                                                    i16 = R.id.ght;
                                                    ImageView imageView3 = (ImageView) q5.b.a(viewFindViewById, R.id.ght);
                                                    if (imageView3 != null) {
                                                        FinderPagerView finderPagerView = (FinderPagerView) viewFindViewById;
                                                        i16 = R.id.jrp;
                                                        ViewStub viewStub = (ViewStub) q5.b.a(viewFindViewById, R.id.jrp);
                                                        if (viewStub != null) {
                                                            i16 = R.id.l8l;
                                                            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.l8l);
                                                            if (frameLayout != null) {
                                                                i16 = R.id.f42764la3;
                                                                FinderRecyclerView finderRecyclerView = (FinderRecyclerView) q5.b.a(viewFindViewById, R.id.f42764la3);
                                                                if (finderRecyclerView != null) {
                                                                    i16 = R.id.m2c;
                                                                    WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.m2c);
                                                                    if (weImageView2 != null) {
                                                                        i16 = R.id.m2d;
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewFindViewById, R.id.m2d);
                                                                        if (constraintLayout != null) {
                                                                            i16 = R.id.m2g;
                                                                            TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.m2g);
                                                                            if (textView4 != null) {
                                                                                i16 = R.id.m6e;
                                                                                RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                                                                                if (refreshLoadMoreLayout != null) {
                                                                                    i16 = R.id.m7g;
                                                                                    TouchableLayout touchableLayout = (TouchableLayout) q5.b.a(viewFindViewById, R.id.m7g);
                                                                                    if (touchableLayout != null) {
                                                                                        i16 = R.id.msf;
                                                                                        FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.msf);
                                                                                        if (frameLayout2 != null) {
                                                                                            i16 = R.id.mss;
                                                                                            FrameLayout frameLayout3 = (FrameLayout) q5.b.a(viewFindViewById, R.id.mss);
                                                                                            if (frameLayout3 != null) {
                                                                                                i16 = R.id.mst;
                                                                                                ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.mst);
                                                                                                if (progressBar != null) {
                                                                                                    i16 = R.id.mta;
                                                                                                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(viewFindViewById, R.id.mta);
                                                                                                    if (coordinatorLayout != null) {
                                                                                                        i16 = R.id.mto;
                                                                                                        FrameLayout frameLayout4 = (FrameLayout) q5.b.a(viewFindViewById, R.id.mto);
                                                                                                        if (frameLayout4 != null) {
                                                                                                            return new y32.o0(finderPagerView, m0Var, imageView3, finderPagerView, viewStub, frameLayout, finderRecyclerView, weImageView2, constraintLayout, textView4, refreshLoadMoreLayout, touchableLayout, frameLayout2, frameLayout3, progressBar, coordinatorLayout, frameLayout4);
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
            throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i17)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
