package dp;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithSeekbarAnimation;
import com.tencent.mm.ui.chatting.gallery.view.OperationLayerWrapper;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.textview.MMShadowTextView;
import yi.s;

/* loaded from: classes3.dex */
public final class c implements q5.a {

    /* renamed from: a */
    public final RelativeLayout f215216a;

    /* renamed from: b */
    public final FrameLayout f215217b;

    /* renamed from: c */
    public final LinearLayout f215218c;

    /* renamed from: d */
    public final View f215219d;

    /* renamed from: e */
    public final View f215220e;

    /* renamed from: f */
    public final FrameLayout f215221f;

    /* renamed from: g */
    public final OperationLayerWrapper f215222g;

    /* renamed from: h */
    public final FrameLayout f215223h;

    /* renamed from: i */
    public final FrameLayout f215224i;

    /* renamed from: j */
    public final LinearLayout f215225j;

    /* renamed from: k */
    public final Button f215226k;

    /* renamed from: l */
    public final LinearLayout f215227l;

    /* renamed from: m */
    public final Button f215228m;

    /* renamed from: n */
    public final LinearLayout f215229n;

    /* renamed from: o */
    public final Button f215230o;

    /* renamed from: p */
    public final a f215231p;

    /* renamed from: q */
    public final b f215232q;

    /* renamed from: r */
    public final TextView f215233r;

    /* renamed from: s */
    public final TextView f215234s;

    /* renamed from: t */
    public final RelativeLayout f215235t;

    /* renamed from: u */
    public final FrameLayout f215236u;

    /* renamed from: v */
    public final RedesignVideoPlayerSeekBarWithSeekbarAnimation f215237v;

    /* renamed from: w */
    public final WeImageView f215238w;

    public c(RelativeLayout relativeLayout, FrameLayout frameLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, View view, View view2, FrameLayout frameLayout2, OperationLayerWrapper operationLayerWrapper, FrameLayout frameLayout3, FrameLayout frameLayout4, ProgressBar progressBar, TextView textView, LinearLayout linearLayout2, Button button, LinearLayout linearLayout3, LinearLayout linearLayout4, Button button2, LinearLayout linearLayout5, WeImageView weImageView, Button button3, FrameLayout frameLayout5, a aVar, b bVar, TextView textView2, WeImageView weImageView2, FrameLayout frameLayout6, TextView textView3, RelativeLayout relativeLayout3, FrameLayout frameLayout7, RedesignVideoPlayerSeekBarWithSeekbarAnimation redesignVideoPlayerSeekBarWithSeekbarAnimation, WeImageView weImageView3) {
        this.f215216a = relativeLayout;
        this.f215217b = frameLayout;
        this.f215218c = linearLayout;
        this.f215219d = view;
        this.f215220e = view2;
        this.f215221f = frameLayout2;
        this.f215222g = operationLayerWrapper;
        this.f215223h = frameLayout3;
        this.f215224i = frameLayout4;
        this.f215225j = linearLayout2;
        this.f215226k = button;
        this.f215227l = linearLayout4;
        this.f215228m = button2;
        this.f215229n = linearLayout5;
        this.f215230o = button3;
        this.f215231p = aVar;
        this.f215232q = bVar;
        this.f215233r = textView2;
        this.f215234s = textView3;
        this.f215235t = relativeLayout3;
        this.f215236u = frameLayout7;
        this.f215237v = redesignVideoPlayerSeekBarWithSeekbarAnimation;
        this.f215238w = weImageView3;
    }

    public static c a(View view) {
        int i16 = R.id.spi;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.spi);
        if (frameLayout != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i16 = R.id.spj;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.spj);
            if (linearLayout != null) {
                i16 = R.id.spm;
                View viewA = q5.b.a(view, R.id.spm);
                if (viewA != null) {
                    i16 = R.id.spn;
                    View viewA2 = q5.b.a(view, R.id.spn);
                    if (viewA2 != null) {
                        i16 = R.id.spo;
                        FrameLayout frameLayout2 = (FrameLayout) q5.b.a(view, R.id.spo);
                        if (frameLayout2 != null) {
                            i16 = R.id.cnf;
                            OperationLayerWrapper operationLayerWrapper = (OperationLayerWrapper) q5.b.a(view, R.id.cnf);
                            if (operationLayerWrapper != null) {
                                i16 = R.id.d2y;
                                FrameLayout frameLayout3 = (FrameLayout) q5.b.a(view, R.id.d2y);
                                if (frameLayout3 != null) {
                                    i16 = R.id.dgu;
                                    FrameLayout frameLayout4 = (FrameLayout) q5.b.a(view, R.id.dgu);
                                    if (frameLayout4 != null) {
                                        i16 = s.field_download_loading;
                                        ProgressBar progressBar = (ProgressBar) q5.b.a(view, i16);
                                        if (progressBar != null) {
                                            i16 = s.field_download_process;
                                            TextView textView = (TextView) q5.b.a(view, i16);
                                            if (textView != null) {
                                                i16 = R.id.t7f;
                                                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(view, R.id.t7f);
                                                if (linearLayout2 != null) {
                                                    i16 = R.id.t7g;
                                                    Button button = (Button) q5.b.a(view, R.id.t7g);
                                                    if (button != null) {
                                                        i16 = R.id.t7h;
                                                        LinearLayout linearLayout3 = (LinearLayout) q5.b.a(view, R.id.t7h);
                                                        if (linearLayout3 != null) {
                                                            i16 = R.id.r_9;
                                                            LinearLayout linearLayout4 = (LinearLayout) q5.b.a(view, R.id.r_9);
                                                            if (linearLayout4 != null) {
                                                                i16 = R.id.t7l;
                                                                Button button2 = (Button) q5.b.a(view, R.id.t7l);
                                                                if (button2 != null) {
                                                                    i16 = R.id.gi1;
                                                                    LinearLayout linearLayout5 = (LinearLayout) q5.b.a(view, R.id.gi1);
                                                                    if (linearLayout5 != null) {
                                                                        i16 = R.id.t7n;
                                                                        WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.t7n);
                                                                        if (weImageView != null) {
                                                                            i16 = R.id.t7o;
                                                                            Button button3 = (Button) q5.b.a(view, R.id.t7o);
                                                                            if (button3 != null) {
                                                                                i16 = R.id.t9m;
                                                                                FrameLayout frameLayout5 = (FrameLayout) q5.b.a(view, R.id.t9m);
                                                                                if (frameLayout5 != null) {
                                                                                    i16 = R.id.t_1;
                                                                                    View viewA3 = q5.b.a(view, R.id.t_1);
                                                                                    if (viewA3 != null) {
                                                                                        int i17 = R.id.cnb;
                                                                                        Button button4 = (Button) q5.b.a(viewA3, R.id.cnb);
                                                                                        if (button4 != null) {
                                                                                            i17 = R.id.spk;
                                                                                            MMShadowTextView mMShadowTextView = (MMShadowTextView) q5.b.a(viewA3, R.id.spk);
                                                                                            if (mMShadowTextView != null) {
                                                                                                i17 = R.id.cnc;
                                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewA3, R.id.cnc);
                                                                                                if (relativeLayout2 != null) {
                                                                                                    i17 = R.id.cnd;
                                                                                                    LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewA3, R.id.cnd);
                                                                                                    if (linearLayout6 != null) {
                                                                                                        i17 = R.id.spl;
                                                                                                        TextView textView2 = (TextView) q5.b.a(viewA3, R.id.spl);
                                                                                                        if (textView2 != null) {
                                                                                                            i17 = R.id.spp;
                                                                                                            LinearLayout linearLayout7 = (LinearLayout) q5.b.a(viewA3, R.id.spp);
                                                                                                            if (linearLayout7 != null) {
                                                                                                                i17 = R.id.spq;
                                                                                                                TextView textView3 = (TextView) q5.b.a(viewA3, R.id.spq);
                                                                                                                if (textView3 != null) {
                                                                                                                    i17 = R.id.spr;
                                                                                                                    LinearLayout linearLayout8 = (LinearLayout) q5.b.a(viewA3, R.id.spr);
                                                                                                                    if (linearLayout8 != null) {
                                                                                                                        i17 = R.id.sps;
                                                                                                                        TextView textView4 = (TextView) q5.b.a(viewA3, R.id.sps);
                                                                                                                        if (textView4 != null) {
                                                                                                                            RelativeLayout relativeLayout3 = (RelativeLayout) viewA3;
                                                                                                                            i17 = R.id.t9y;
                                                                                                                            MMShadowTextView mMShadowTextView2 = (MMShadowTextView) q5.b.a(viewA3, R.id.t9y);
                                                                                                                            if (mMShadowTextView2 != null) {
                                                                                                                                i17 = R.id.t9z;
                                                                                                                                MMShadowTextView mMShadowTextView3 = (MMShadowTextView) q5.b.a(viewA3, R.id.t9z);
                                                                                                                                if (mMShadowTextView3 != null) {
                                                                                                                                    i17 = R.id.t_0;
                                                                                                                                    LinearLayout linearLayout9 = (LinearLayout) q5.b.a(viewA3, R.id.t_0);
                                                                                                                                    if (linearLayout9 != null) {
                                                                                                                                        a aVar = new a(relativeLayout3, button4, mMShadowTextView, relativeLayout2, linearLayout6, textView2, linearLayout7, textView3, linearLayout8, textView4, relativeLayout3, mMShadowTextView2, mMShadowTextView3, linearLayout9);
                                                                                                                                        int i18 = R.id.t_2;
                                                                                                                                        View viewA4 = q5.b.a(view, R.id.t_2);
                                                                                                                                        if (viewA4 != null) {
                                                                                                                                            FrameLayout frameLayout6 = (FrameLayout) viewA4;
                                                                                                                                            int i19 = R.id.p1o;
                                                                                                                                            Button button5 = (Button) q5.b.a(viewA4, R.id.p1o);
                                                                                                                                            if (button5 != null) {
                                                                                                                                                i19 = R.id.p1q;
                                                                                                                                                LinearLayout linearLayout10 = (LinearLayout) q5.b.a(viewA4, R.id.p1q);
                                                                                                                                                if (linearLayout10 != null) {
                                                                                                                                                    i19 = R.id.u50;
                                                                                                                                                    TextView textView5 = (TextView) q5.b.a(viewA4, R.id.u50);
                                                                                                                                                    if (textView5 != null) {
                                                                                                                                                        i19 = R.id.u51;
                                                                                                                                                        RelativeLayout relativeLayout4 = (RelativeLayout) q5.b.a(viewA4, R.id.u51);
                                                                                                                                                        if (relativeLayout4 != null) {
                                                                                                                                                            b bVar = new b(frameLayout6, frameLayout6, button5, linearLayout10, textView5, relativeLayout4);
                                                                                                                                                            i18 = R.id.kwl;
                                                                                                                                                            TextView textView6 = (TextView) q5.b.a(view, R.id.kwl);
                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                i18 = R.id.s0g;
                                                                                                                                                                WeImageView weImageView2 = (WeImageView) q5.b.a(view, R.id.s0g);
                                                                                                                                                                if (weImageView2 != null) {
                                                                                                                                                                    i18 = R.id.tmv;
                                                                                                                                                                    FrameLayout frameLayout7 = (FrameLayout) q5.b.a(view, R.id.tmv);
                                                                                                                                                                    if (frameLayout7 != null) {
                                                                                                                                                                        i18 = R.id.kxa;
                                                                                                                                                                        TextView textView7 = (TextView) q5.b.a(view, R.id.kxa);
                                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                                            i18 = R.id.tmy;
                                                                                                                                                                            RelativeLayout relativeLayout5 = (RelativeLayout) q5.b.a(view, R.id.tmy);
                                                                                                                                                                            if (relativeLayout5 != null) {
                                                                                                                                                                                i18 = R.id.ozx;
                                                                                                                                                                                FrameLayout frameLayout8 = (FrameLayout) q5.b.a(view, R.id.ozx);
                                                                                                                                                                                if (frameLayout8 != null) {
                                                                                                                                                                                    i18 = R.id.s_i;
                                                                                                                                                                                    RedesignVideoPlayerSeekBarWithSeekbarAnimation redesignVideoPlayerSeekBarWithSeekbarAnimation = (RedesignVideoPlayerSeekBarWithSeekbarAnimation) q5.b.a(view, R.id.s_i);
                                                                                                                                                                                    if (redesignVideoPlayerSeekBarWithSeekbarAnimation != null) {
                                                                                                                                                                                        i18 = R.id.bhi;
                                                                                                                                                                                        WeImageView weImageView3 = (WeImageView) q5.b.a(view, R.id.bhi);
                                                                                                                                                                                        if (weImageView3 != null) {
                                                                                                                                                                                            return new c(relativeLayout, frameLayout, relativeLayout, linearLayout, viewA, viewA2, frameLayout2, operationLayerWrapper, frameLayout3, frameLayout4, progressBar, textView, linearLayout2, button, linearLayout3, linearLayout4, button2, linearLayout5, weImageView, button3, frameLayout5, aVar, bVar, textView6, weImageView2, frameLayout7, textView7, relativeLayout5, frameLayout8, redesignVideoPlayerSeekBarWithSeekbarAnimation, weImageView3);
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
                                                                                                                                            throw new NullPointerException("Missing required view with ID: ".concat(viewA4.getResources().getResourceName(i19)));
                                                                                                                                        }
                                                                                                                                        i16 = i18;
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
                                                                                        throw new NullPointerException("Missing required view with ID: ".concat(viewA3.getResources().getResourceName(i17)));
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
        return this.f215216a;
    }
}
