package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f121408d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(FinderCreateContactUI finderCreateContactUI) {
        super(0);
        this.f121408d = finderCreateContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f121408d.findViewById(R.id.ebf);
        int i16 = R.id.a4s;
        WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.a4s);
        if (weImageView != null) {
            i16 = R.id.ay8;
            WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.ay8);
            if (weImageView2 != null) {
                i16 = R.id.ay9;
                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.ay9);
                if (relativeLayout != null) {
                    i16 = R.id.ay_;
                    LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.ay_);
                    if (linearLayout != null) {
                        i16 = R.id.bxz;
                        WeImageView weImageView3 = (WeImageView) q5.b.a(viewFindViewById, R.id.bxz);
                        if (weImageView3 != null) {
                            i16 = R.id.d0s;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.d0s);
                            if (linearLayout2 != null) {
                                i16 = R.id.d9d;
                                View viewA = q5.b.a(viewFindViewById, R.id.d9d);
                                if (viewA != null) {
                                    i16 = R.id.d9g;
                                    View viewA2 = q5.b.a(viewFindViewById, R.id.d9g);
                                    if (viewA2 != null) {
                                        i16 = R.id.d9h;
                                        View viewA3 = q5.b.a(viewFindViewById, R.id.d9h);
                                        if (viewA3 != null) {
                                            i16 = R.id.e_f;
                                            ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.e_f);
                                            if (imageView != null) {
                                                i16 = R.id.e_r;
                                                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.e_r);
                                                if (textView != null) {
                                                    i16 = R.id.e_s;
                                                    TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.e_s);
                                                    if (textView2 != null) {
                                                        i16 = R.id.e_t;
                                                        MMEditText mMEditText = (MMEditText) q5.b.a(viewFindViewById, R.id.e_t);
                                                        if (mMEditText != null) {
                                                            i16 = R.id.ea2;
                                                            LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ea2);
                                                            if (linearLayout3 != null) {
                                                                i16 = R.id.eaz;
                                                                Button button = (Button) q5.b.a(viewFindViewById, R.id.eaz);
                                                                if (button != null) {
                                                                    FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                                                                    i16 = R.id.ebg;
                                                                    TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.ebg);
                                                                    if (textView3 != null) {
                                                                        i16 = R.id.ec4;
                                                                        TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.ec4);
                                                                        if (textView4 != null) {
                                                                            i16 = R.id.ei1;
                                                                            LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ei1);
                                                                            if (linearLayout4 != null) {
                                                                                i16 = R.id.fut;
                                                                                TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.fut);
                                                                                if (textView5 != null) {
                                                                                    i16 = R.id.fuu;
                                                                                    MMEditText mMEditText2 = (MMEditText) q5.b.a(viewFindViewById, R.id.fuu);
                                                                                    if (mMEditText2 != null) {
                                                                                        i16 = R.id.fuw;
                                                                                        TextView textView6 = (TextView) q5.b.a(viewFindViewById, R.id.fuw);
                                                                                        if (textView6 != null) {
                                                                                            i16 = R.id.g2b;
                                                                                            TextView textView7 = (TextView) q5.b.a(viewFindViewById, R.id.g2b);
                                                                                            if (textView7 != null) {
                                                                                                i16 = R.id.g4a;
                                                                                                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.g4a);
                                                                                                if (frameLayout2 != null) {
                                                                                                    i16 = R.id.hcn;
                                                                                                    WeImageView weImageView4 = (WeImageView) q5.b.a(viewFindViewById, R.id.hcn);
                                                                                                    if (weImageView4 != null) {
                                                                                                        i16 = R.id.hdq;
                                                                                                        InputPanelFrameLayout inputPanelFrameLayout = (InputPanelFrameLayout) q5.b.a(viewFindViewById, R.id.hdq);
                                                                                                        if (inputPanelFrameLayout != null) {
                                                                                                            i16 = R.id.in7;
                                                                                                            WeImageView weImageView5 = (WeImageView) q5.b.a(viewFindViewById, R.id.in7);
                                                                                                            if (weImageView5 != null) {
                                                                                                                i16 = R.id.kbj;
                                                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.kbj);
                                                                                                                if (relativeLayout2 != null) {
                                                                                                                    i16 = R.id.mc9;
                                                                                                                    ScrollView scrollView = (ScrollView) q5.b.a(viewFindViewById, R.id.mc9);
                                                                                                                    if (scrollView != null) {
                                                                                                                        i16 = R.id.mqb;
                                                                                                                        WeImageView weImageView6 = (WeImageView) q5.b.a(viewFindViewById, R.id.mqb);
                                                                                                                        if (weImageView6 != null) {
                                                                                                                            i16 = R.id.mqc;
                                                                                                                            WeImageView weImageView7 = (WeImageView) q5.b.a(viewFindViewById, R.id.mqc);
                                                                                                                            if (weImageView7 != null) {
                                                                                                                                i16 = R.id.mqd;
                                                                                                                                LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewFindViewById, R.id.mqd);
                                                                                                                                if (linearLayout5 != null) {
                                                                                                                                    i16 = R.id.oa7;
                                                                                                                                    CheckBox checkBox = (CheckBox) q5.b.a(viewFindViewById, R.id.oa7);
                                                                                                                                    if (checkBox != null) {
                                                                                                                                        i16 = R.id.oa8;
                                                                                                                                        LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewFindViewById, R.id.oa8);
                                                                                                                                        if (linearLayout6 != null) {
                                                                                                                                            i16 = R.id.ob7;
                                                                                                                                            TextView textView8 = (TextView) q5.b.a(viewFindViewById, R.id.ob7);
                                                                                                                                            if (textView8 != null) {
                                                                                                                                                i16 = R.id.ofn;
                                                                                                                                                TextView textView9 = (TextView) q5.b.a(viewFindViewById, R.id.ofn);
                                                                                                                                                if (textView9 != null) {
                                                                                                                                                    i16 = R.id.ps_;
                                                                                                                                                    LinearLayout linearLayout7 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ps_);
                                                                                                                                                    if (linearLayout7 != null) {
                                                                                                                                                        i16 = R.id.psa;
                                                                                                                                                        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.psa);
                                                                                                                                                        if (mMSwitchBtn != null) {
                                                                                                                                                            return new y32.i(frameLayout, weImageView, weImageView2, relativeLayout, linearLayout, weImageView3, linearLayout2, viewA, viewA2, viewA3, imageView, textView, textView2, mMEditText, linearLayout3, button, frameLayout, textView3, textView4, linearLayout4, textView5, mMEditText2, textView6, textView7, frameLayout2, weImageView4, inputPanelFrameLayout, weImageView5, relativeLayout2, scrollView, weImageView6, weImageView7, linearLayout5, checkBox, linearLayout6, textView8, textView9, linearLayout7, mMSwitchBtn);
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
