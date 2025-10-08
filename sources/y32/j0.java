package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class j0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final HardTouchableLayout f429177a;

    /* renamed from: b, reason: collision with root package name */
    public final AppBarLayout f429178b;

    /* renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f429179c;

    /* renamed from: d, reason: collision with root package name */
    public final View f429180d;

    /* renamed from: e, reason: collision with root package name */
    public final View f429181e;

    /* renamed from: f, reason: collision with root package name */
    public final View f429182f;

    /* renamed from: g, reason: collision with root package name */
    public final FrameLayout f429183g;

    /* renamed from: h, reason: collision with root package name */
    public final a f429184h;

    /* renamed from: i, reason: collision with root package name */
    public final View f429185i;

    public j0(HardTouchableLayout hardTouchableLayout, AppBarLayout appBarLayout, HardTouchableLayout hardTouchableLayout2, CoordinatorLayout coordinatorLayout, ConstraintLayout constraintLayout, View view, ImageView imageView, View view2, View view3, LinearLayout linearLayout, LinearLayout linearLayout2, WeImageView weImageView, TextView textView, FrameLayout frameLayout, WeImageView weImageView2, ProgressBar progressBar, TextView textView2, a aVar, TabLayout tabLayout, HardTouchableLayout hardTouchableLayout3, FrameLayout frameLayout2, View view4, LinearLayout linearLayout3, TextView textView3, ProgressBar progressBar2, FrameLayout frameLayout3, TextView textView4, RelativeLayout relativeLayout, WeImageView weImageView3, TextView textView5, TextView textView6, FinderViewPager finderViewPager) {
        this.f429177a = hardTouchableLayout;
        this.f429178b = appBarLayout;
        this.f429179c = coordinatorLayout;
        this.f429180d = view;
        this.f429181e = view2;
        this.f429182f = view3;
        this.f429183g = frameLayout;
        this.f429184h = aVar;
        this.f429185i = view4;
    }

    public static j0 a(View view) {
        int i16 = R.id.f39969a24;
        AppBarLayout appBarLayout = (AppBarLayout) q5.b.a(view, R.id.f39969a24);
        if (appBarLayout != null) {
            HardTouchableLayout hardTouchableLayout = (HardTouchableLayout) view;
            i16 = R.id.f40585cj5;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(view, R.id.f40585cj5);
            if (coordinatorLayout != null) {
                i16 = R.id.fxo;
                ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(view, R.id.fxo);
                if (constraintLayout != null) {
                    i16 = R.id.fxp;
                    View viewA = q5.b.a(view, R.id.fxp);
                    if (viewA != null) {
                        i16 = R.id.fxq;
                        ImageView imageView = (ImageView) q5.b.a(view, R.id.fxq);
                        if (imageView != null) {
                            i16 = R.id.fxr;
                            View viewA2 = q5.b.a(view, R.id.fxr);
                            if (viewA2 != null) {
                                i16 = R.id.fxs;
                                View viewA3 = q5.b.a(view, R.id.fxs);
                                if (viewA3 != null) {
                                    i16 = R.id.fz8;
                                    LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.fz8);
                                    if (linearLayout != null) {
                                        i16 = R.id.gcg;
                                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(view, R.id.gcg);
                                        if (linearLayout2 != null) {
                                            i16 = R.id.gch;
                                            WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.gch);
                                            if (weImageView != null) {
                                                i16 = R.id.gci;
                                                TextView textView = (TextView) q5.b.a(view, R.id.gci);
                                                if (textView != null) {
                                                    i16 = R.id.f41688gy0;
                                                    FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.f41688gy0);
                                                    if (frameLayout != null) {
                                                        i16 = R.id.rse;
                                                        WeImageView weImageView2 = (WeImageView) q5.b.a(view, R.id.rse);
                                                        if (weImageView2 != null) {
                                                            i16 = R.id.hq5;
                                                            ProgressBar progressBar = (ProgressBar) q5.b.a(view, R.id.hq5);
                                                            if (progressBar != null) {
                                                                i16 = R.id.hq6;
                                                                TextView textView2 = (TextView) q5.b.a(view, R.id.hq6);
                                                                if (textView2 != null) {
                                                                    i16 = R.id.l9i;
                                                                    View viewA4 = q5.b.a(view, R.id.l9i);
                                                                    if (viewA4 != null) {
                                                                        a aVarA = a.a(viewA4);
                                                                        i16 = R.id.nup;
                                                                        TabLayout tabLayout = (TabLayout) q5.b.a(view, R.id.nup);
                                                                        if (tabLayout != null) {
                                                                            i16 = R.id.nuq;
                                                                            HardTouchableLayout hardTouchableLayout2 = (HardTouchableLayout) q5.b.a(view, R.id.nuq);
                                                                            if (hardTouchableLayout2 != null) {
                                                                                i16 = R.id.nur;
                                                                                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(view, R.id.nur);
                                                                                if (frameLayout2 != null) {
                                                                                    i16 = R.id.nv9;
                                                                                    View viewA5 = q5.b.a(view, R.id.nv9);
                                                                                    if (viewA5 != null) {
                                                                                        i16 = R.id.f43502oa1;
                                                                                        LinearLayout linearLayout3 = (LinearLayout) q5.b.a(view, R.id.f43502oa1);
                                                                                        if (linearLayout3 != null) {
                                                                                            i16 = R.id.f43503oa2;
                                                                                            TextView textView3 = (TextView) q5.b.a(view, R.id.f43503oa2);
                                                                                            if (textView3 != null) {
                                                                                                i16 = R.id.oai;
                                                                                                ProgressBar progressBar2 = (ProgressBar) q5.b.a(view, R.id.oai);
                                                                                                if (progressBar2 != null) {
                                                                                                    i16 = R.id.oaj;
                                                                                                    FrameLayout frameLayout3 = (FrameLayout) q5.b.a(view, R.id.oaj);
                                                                                                    if (frameLayout3 != null) {
                                                                                                        i16 = R.id.oao;
                                                                                                        TextView textView4 = (TextView) q5.b.a(view, R.id.oao);
                                                                                                        if (textView4 != null) {
                                                                                                            i16 = R.id.oaq;
                                                                                                            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(view, R.id.oaq);
                                                                                                            if (relativeLayout != null) {
                                                                                                                i16 = R.id.oar;
                                                                                                                WeImageView weImageView3 = (WeImageView) q5.b.a(view, R.id.oar);
                                                                                                                if (weImageView3 != null) {
                                                                                                                    i16 = R.id.oat;
                                                                                                                    TextView textView5 = (TextView) q5.b.a(view, R.id.oat);
                                                                                                                    if (textView5 != null) {
                                                                                                                        i16 = R.id.oav;
                                                                                                                        TextView textView6 = (TextView) q5.b.a(view, R.id.oav);
                                                                                                                        if (textView6 != null) {
                                                                                                                            i16 = R.id.p16;
                                                                                                                            FinderViewPager finderViewPager = (FinderViewPager) q5.b.a(view, R.id.p16);
                                                                                                                            if (finderViewPager != null) {
                                                                                                                                return new j0(hardTouchableLayout, appBarLayout, hardTouchableLayout, coordinatorLayout, constraintLayout, viewA, imageView, viewA2, viewA3, linearLayout, linearLayout2, weImageView, textView, frameLayout, weImageView2, progressBar, textView2, aVarA, tabLayout, hardTouchableLayout2, frameLayout2, viewA5, linearLayout3, textView3, progressBar2, frameLayout3, textView4, relativeLayout, weImageView3, textView5, textView6, finderViewPager);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429177a;
    }
}
