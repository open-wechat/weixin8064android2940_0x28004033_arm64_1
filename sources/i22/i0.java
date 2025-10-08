package i22;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        super(0);
        this.f266316d = finderMusicTopicHeaderUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        View viewFindViewById = this.f266316d.findViewById(R.id.cg7);
        int i16 = R.id.atr;
        Barrier barrier = (Barrier) q5.b.a(viewFindViewById, R.id.atr);
        String str2 = "Missing required view with ID: ";
        if (barrier != null) {
            i16 = R.id.sl9;
            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewFindViewById, R.id.sl9);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById;
                i16 = R.id.ftt;
                ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.ftt);
                if (imageView != null) {
                    i16 = R.id.ftu;
                    TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.ftu);
                    if (textView != null) {
                        i16 = R.id.ftv;
                        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.ftv);
                        if (linearLayout != null) {
                            i16 = R.id.ftw;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ftw);
                            if (linearLayout2 != null) {
                                i16 = R.id.ftx;
                                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.ftx);
                                if (textView2 != null) {
                                    i16 = R.id.fty;
                                    ImageView imageView2 = (ImageView) q5.b.a(viewFindViewById, R.id.fty);
                                    if (imageView2 != null) {
                                        i16 = R.id.ftz;
                                        TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.ftz);
                                        if (textView3 != null) {
                                            i16 = R.id.t38;
                                            TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.t38);
                                            if (textView4 != null) {
                                                i16 = R.id.fu5;
                                                View viewA = q5.b.a(viewFindViewById, R.id.fu5);
                                                if (viewA != null) {
                                                    int i17 = R.id.k0n;
                                                    TextView textView5 = (TextView) q5.b.a(viewA, R.id.k0n);
                                                    if (textView5 != null) {
                                                        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewA, R.id.k0p);
                                                        if (wxRecyclerView != null) {
                                                            TextView textView6 = (TextView) q5.b.a(viewA, R.id.k0q);
                                                            if (textView6 != null) {
                                                                y32.w wVar = new y32.w((LinearLayout) viewA, textView5, wxRecyclerView, textView6);
                                                                int i18 = R.id.f41428fx3;
                                                                FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.f41428fx3);
                                                                if (frameLayout != null) {
                                                                    i18 = R.id.t9g;
                                                                    WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.t9g);
                                                                    if (weImageView != null) {
                                                                        i18 = R.id.t9j;
                                                                        WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.t9j);
                                                                        if (weImageView2 != null) {
                                                                            i18 = R.id.k06;
                                                                            ImageView imageView3 = (ImageView) q5.b.a(viewFindViewById, R.id.k06);
                                                                            if (imageView3 != null) {
                                                                                i18 = R.id.k07;
                                                                                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.k07);
                                                                                if (relativeLayout != null) {
                                                                                    i18 = R.id.k08;
                                                                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k08);
                                                                                    if (linearLayout3 != null) {
                                                                                        i18 = R.id.k0_;
                                                                                        LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k0_);
                                                                                        if (linearLayout4 != null) {
                                                                                            i18 = R.id.k0a;
                                                                                            TextView textView7 = (TextView) q5.b.a(viewFindViewById, R.id.k0a);
                                                                                            if (textView7 != null) {
                                                                                                i18 = R.id.k0b;
                                                                                                LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k0b);
                                                                                                if (linearLayout5 != null) {
                                                                                                    i18 = R.id.ti_;
                                                                                                    TextView textView8 = (TextView) q5.b.a(viewFindViewById, R.id.ti_);
                                                                                                    if (textView8 != null) {
                                                                                                        i18 = R.id.tia;
                                                                                                        TextView textView9 = (TextView) q5.b.a(viewFindViewById, R.id.tia);
                                                                                                        if (textView9 != null) {
                                                                                                            i18 = R.id.k0d;
                                                                                                            TextView textView10 = (TextView) q5.b.a(viewFindViewById, R.id.k0d);
                                                                                                            if (textView10 != null) {
                                                                                                                i18 = R.id.k0e;
                                                                                                                LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewFindViewById, R.id.k0e);
                                                                                                                if (linearLayout6 != null) {
                                                                                                                    i18 = R.id.k0g;
                                                                                                                    ImageView imageView4 = (ImageView) q5.b.a(viewFindViewById, R.id.k0g);
                                                                                                                    if (imageView4 != null) {
                                                                                                                        i18 = R.id.k0h;
                                                                                                                        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) q5.b.a(viewFindViewById, R.id.k0h);
                                                                                                                        if (roundedCornerFrameLayout != null) {
                                                                                                                            i18 = R.id.k0i;
                                                                                                                            TextView textView11 = (TextView) q5.b.a(viewFindViewById, R.id.k0i);
                                                                                                                            if (textView11 != null) {
                                                                                                                                i18 = R.id.k0j;
                                                                                                                                ImageView imageView5 = (ImageView) q5.b.a(viewFindViewById, R.id.k0j);
                                                                                                                                if (imageView5 != null) {
                                                                                                                                    return new y32.v(constraintLayout2, barrier, constraintLayout, constraintLayout2, imageView, textView, linearLayout, linearLayout2, textView2, imageView2, textView3, textView4, wVar, frameLayout, weImageView, weImageView2, imageView3, relativeLayout, linearLayout3, linearLayout4, textView7, linearLayout5, textView8, textView9, textView10, linearLayout6, imageView4, roundedCornerFrameLayout, textView11, imageView5);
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
                                                                i16 = i18;
                                                                str2 = "Missing required view with ID: ";
                                                            } else {
                                                                str = "Missing required view with ID: ";
                                                                i17 = R.id.k0q;
                                                            }
                                                        } else {
                                                            str = "Missing required view with ID: ";
                                                            i17 = R.id.k0p;
                                                        }
                                                    } else {
                                                        str = "Missing required view with ID: ";
                                                    }
                                                    throw new NullPointerException(str.concat(viewA.getResources().getResourceName(i17)));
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
        throw new NullPointerException(str2.concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
