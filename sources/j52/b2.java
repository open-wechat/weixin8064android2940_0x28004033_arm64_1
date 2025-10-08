package j52;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.ic2;
import x52.nl;

/* loaded from: classes.dex */
public final class b2 extends UIComponent {

    /* renamed from: g */
    public static ic2 f276915g;

    /* renamed from: d */
    public v72.f1 f276916d;

    /* renamed from: e */
    public final ArrayList f276917e;

    /* renamed from: f */
    public final oh5.g f276918f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276917e = new ArrayList();
        this.f276918f = oh5.h.a(new x1(this));
    }

    public final void B3(ArrayList arrayList, View view) {
        Iterator it = this.f276917e.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (((lc2.g) it.next()).f297456d.getVisibility() == 0) {
                z16 = true;
            }
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveMoreOptionSettingUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveMoreOptionSettingUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void C3(ic2 ic2Var) {
        ArrayList arrayList = this.f276917e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((lc2.g) it.next()).a(ic2Var);
        }
        v72.f1 f1Var = this.f276916d;
        if (f1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        LinearLayout moreOptionSettingLayout = f1Var.f379715g;
        kotlin.jvm.internal.o.f(moreOptionSettingLayout, "moreOptionSettingLayout");
        B3(arrayList, moreOptionSettingLayout);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.avm;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ic2 ic2Var = f276915g;
        if (ic2Var != null) {
            C3(ic2Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = contentView.findViewById(R.id.t18);
        int i16 = R.id.f6b;
        WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.f6b);
        if (weImageView != null) {
            FrameLayout frameLayout = (FrameLayout) viewFindViewById;
            i16 = R.id.fjl;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.fjl);
            if (textView != null) {
                i16 = R.id.g9b;
                MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.g9b);
                if (mMSwitchBtn != null) {
                    i16 = R.id.g9d;
                    TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.g9d);
                    if (textView2 != null) {
                        i16 = R.id.r_c;
                        RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.r_c);
                        if (relativeLayout != null) {
                            i16 = R.id.h10;
                            TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.h10);
                            if (textView3 != null) {
                                i16 = R.id.h11;
                                LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.h11);
                                if (linearLayout != null) {
                                    i16 = R.id.hpl;
                                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpl);
                                    if (linearLayout2 != null) {
                                        i16 = R.id.hpn;
                                        LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpn);
                                        if (linearLayout3 != null) {
                                            i16 = R.id.hpo;
                                            LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpo);
                                            if (linearLayout4 != null) {
                                                i16 = R.id.hpp;
                                                LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpp);
                                                if (linearLayout5 != null) {
                                                    i16 = R.id.ru7;
                                                    WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.ru7);
                                                    if (weImageView2 != null) {
                                                        i16 = R.id.ru8;
                                                        LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ru8);
                                                        if (linearLayout6 != null) {
                                                            i16 = R.id.ru9;
                                                            TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.ru9);
                                                            if (textView4 != null) {
                                                                i16 = R.id.ru_;
                                                                TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.ru_);
                                                                if (textView5 != null) {
                                                                    i16 = R.id.rug;
                                                                    WeImageView weImageView3 = (WeImageView) q5.b.a(viewFindViewById, R.id.rug);
                                                                    if (weImageView3 != null) {
                                                                        i16 = R.id.ruh;
                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.ruh);
                                                                        if (relativeLayout2 != null) {
                                                                            i16 = R.id.rui;
                                                                            TextView textView6 = (TextView) q5.b.a(viewFindViewById, R.id.rui);
                                                                            if (textView6 != null) {
                                                                                i16 = R.id.ruj;
                                                                                TextView textView7 = (TextView) q5.b.a(viewFindViewById, R.id.ruj);
                                                                                if (textView7 != null) {
                                                                                    i16 = R.id.qfy;
                                                                                    WeImageView weImageView4 = (WeImageView) q5.b.a(viewFindViewById, R.id.qfy);
                                                                                    if (weImageView4 != null) {
                                                                                        i16 = R.id.qfz;
                                                                                        RelativeLayout relativeLayout3 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.qfz);
                                                                                        if (relativeLayout3 != null) {
                                                                                            i16 = R.id.ruv;
                                                                                            TextView textView8 = (TextView) q5.b.a(viewFindViewById, R.id.ruv);
                                                                                            if (textView8 != null) {
                                                                                                i16 = R.id.qg0;
                                                                                                TextView textView9 = (TextView) q5.b.a(viewFindViewById, R.id.qg0);
                                                                                                if (textView9 != null) {
                                                                                                    i16 = R.id.imc;
                                                                                                    ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.imc);
                                                                                                    if (progressBar != null) {
                                                                                                        i16 = R.id.thf;
                                                                                                        LinearLayout linearLayout7 = (LinearLayout) q5.b.a(viewFindViewById, R.id.thf);
                                                                                                        if (linearLayout7 != null) {
                                                                                                            i16 = R.id.thg;
                                                                                                            LinearLayout linearLayout8 = (LinearLayout) q5.b.a(viewFindViewById, R.id.thg);
                                                                                                            if (linearLayout8 != null) {
                                                                                                                i16 = R.id.l7d;
                                                                                                                TextView textView10 = (TextView) q5.b.a(viewFindViewById, R.id.l7d);
                                                                                                                if (textView10 != null) {
                                                                                                                    i16 = R.id.l7e;
                                                                                                                    WeImageView weImageView5 = (WeImageView) q5.b.a(viewFindViewById, R.id.l7e);
                                                                                                                    if (weImageView5 != null) {
                                                                                                                        i16 = R.id.l7f;
                                                                                                                        TextView textView11 = (TextView) q5.b.a(viewFindViewById, R.id.l7f);
                                                                                                                        if (textView11 != null) {
                                                                                                                            i16 = R.id.tqw;
                                                                                                                            LinearLayout linearLayout9 = (LinearLayout) q5.b.a(viewFindViewById, R.id.tqw);
                                                                                                                            if (linearLayout9 != null) {
                                                                                                                                i16 = R.id.tqx;
                                                                                                                                TextView textView12 = (TextView) q5.b.a(viewFindViewById, R.id.tqx);
                                                                                                                                if (textView12 != null) {
                                                                                                                                    i16 = R.id.tqy;
                                                                                                                                    TextView textView13 = (TextView) q5.b.a(viewFindViewById, R.id.tqy);
                                                                                                                                    if (textView13 != null) {
                                                                                                                                        i16 = R.id.tqz;
                                                                                                                                        MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.tqz);
                                                                                                                                        if (mMSwitchBtn2 != null) {
                                                                                                                                            i16 = R.id.m1p;
                                                                                                                                            LinearLayout linearLayout10 = (LinearLayout) q5.b.a(viewFindViewById, R.id.m1p);
                                                                                                                                            if (linearLayout10 != null) {
                                                                                                                                                i16 = R.id.m1q;
                                                                                                                                                MMSwitchBtn mMSwitchBtn3 = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.m1q);
                                                                                                                                                if (mMSwitchBtn3 != null) {
                                                                                                                                                    i16 = R.id.nto;
                                                                                                                                                    MMSwitchBtn mMSwitchBtn4 = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.nto);
                                                                                                                                                    if (mMSwitchBtn4 != null) {
                                                                                                                                                        i16 = R.id.qgp;
                                                                                                                                                        TextView textView14 = (TextView) q5.b.a(viewFindViewById, R.id.qgp);
                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                            i16 = R.id.rbb;
                                                                                                                                                            MMSwitchBtn mMSwitchBtn5 = (MMSwitchBtn) q5.b.a(viewFindViewById, R.id.rbb);
                                                                                                                                                            if (mMSwitchBtn5 != null) {
                                                                                                                                                                i16 = R.id.oah;
                                                                                                                                                                RelativeLayout relativeLayout4 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.oah);
                                                                                                                                                                if (relativeLayout4 != null) {
                                                                                                                                                                    i16 = R.id.oak;
                                                                                                                                                                    TextView textView15 = (TextView) q5.b.a(viewFindViewById, R.id.oak);
                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                        i16 = R.id.oap;
                                                                                                                                                                        TextView textView16 = (TextView) q5.b.a(viewFindViewById, R.id.oap);
                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                            i16 = R.id.oaw;
                                                                                                                                                                            TextView textView17 = (TextView) q5.b.a(viewFindViewById, R.id.oaw);
                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                i16 = R.id.oax;
                                                                                                                                                                                RelativeLayout relativeLayout5 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.oax);
                                                                                                                                                                                if (relativeLayout5 != null) {
                                                                                                                                                                                    i16 = R.id.oaz;
                                                                                                                                                                                    LinearLayout linearLayout11 = (LinearLayout) q5.b.a(viewFindViewById, R.id.oaz);
                                                                                                                                                                                    if (linearLayout11 != null) {
                                                                                                                                                                                        i16 = R.id.pr5;
                                                                                                                                                                                        WeImageView weImageView6 = (WeImageView) q5.b.a(viewFindViewById, R.id.pr5);
                                                                                                                                                                                        if (weImageView6 != null) {
                                                                                                                                                                                            i16 = R.id.pr9;
                                                                                                                                                                                            TextView textView18 = (TextView) q5.b.a(viewFindViewById, R.id.pr9);
                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                i16 = R.id.pre;
                                                                                                                                                                                                TextView textView19 = (TextView) q5.b.a(viewFindViewById, R.id.pre);
                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                    i16 = R.id.prf;
                                                                                                                                                                                                    TextView textView20 = (TextView) q5.b.a(viewFindViewById, R.id.prf);
                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                        i16 = R.id.prk;
                                                                                                                                                                                                        TextView textView21 = (TextView) q5.b.a(viewFindViewById, R.id.prk);
                                                                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                                                                            this.f276916d = new v72.f1(frameLayout, weImageView, frameLayout, textView, mMSwitchBtn, textView2, relativeLayout, textView3, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, weImageView2, linearLayout6, textView4, textView5, weImageView3, relativeLayout2, textView6, textView7, weImageView4, relativeLayout3, textView8, textView9, progressBar, linearLayout7, linearLayout8, textView10, weImageView5, textView11, linearLayout9, textView12, textView13, mMSwitchBtn2, linearLayout10, mMSwitchBtn3, mMSwitchBtn4, textView14, mMSwitchBtn5, relativeLayout4, textView15, textView16, textView17, relativeLayout5, linearLayout11, weImageView6, textView18, textView19, textView20, textView21);
                                                                                                                                                                                                            nl nlVar = nl.f420402a;
                                                                                                                                                                                                            int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.f420594y).getValue()).p()).intValue();
                                                                                                                                                                                                            ArrayList arrayList = this.f276917e;
                                                                                                                                                                                                            if (iIntValue == 1) {
                                                                                                                                                                                                                v72.f1 f1Var = this.f276916d;
                                                                                                                                                                                                                if (f1Var == null) {
                                                                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                LinearLayout jumpFinderLiveProductOrderCenter = f1Var.f379711c;
                                                                                                                                                                                                                kotlin.jvm.internal.o.f(jumpFinderLiveProductOrderCenter, "jumpFinderLiveProductOrderCenter");
                                                                                                                                                                                                                arrayList.add(new lc2.i(jumpFinderLiveProductOrderCenter));
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v72.f1 f1Var2 = this.f276916d;
                                                                                                                                                                                                            if (f1Var2 == null) {
                                                                                                                                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            LinearLayout jumpFinderLivePurchase = f1Var2.f379712d;
                                                                                                                                                                                                            kotlin.jvm.internal.o.f(jumpFinderLivePurchase, "jumpFinderLivePurchase");
                                                                                                                                                                                                            arrayList.add(new lc2.j(jumpFinderLivePurchase));
                                                                                                                                                                                                            v72.f1 f1Var3 = this.f276916d;
                                                                                                                                                                                                            if (f1Var3 == null) {
                                                                                                                                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            LinearLayout jumpFinderLiveLotteryResultRecord = f1Var3.f379710b;
                                                                                                                                                                                                            kotlin.jvm.internal.o.f(jumpFinderLiveLotteryResultRecord, "jumpFinderLiveLotteryResultRecord");
                                                                                                                                                                                                            arrayList.add(new lc2.a(jumpFinderLiveLotteryResultRecord));
                                                                                                                                                                                                            v72.f1 f1Var4 = this.f276916d;
                                                                                                                                                                                                            if (f1Var4 == null) {
                                                                                                                                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            LinearLayout jumpFinderLiveRewardLevel = f1Var4.f379713e;
                                                                                                                                                                                                            kotlin.jvm.internal.o.f(jumpFinderLiveRewardLevel, "jumpFinderLiveRewardLevel");
                                                                                                                                                                                                            arrayList.add(new lc2.m(jumpFinderLiveRewardLevel));
                                                                                                                                                                                                            v72.f1 f1Var5 = this.f276916d;
                                                                                                                                                                                                            if (f1Var5 == null) {
                                                                                                                                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            RelativeLayout liveIdRoot = f1Var5.f379714f;
                                                                                                                                                                                                            kotlin.jvm.internal.o.f(liveIdRoot, "liveIdRoot");
                                                                                                                                                                                                            arrayList.add(new lc2.b(liveIdRoot));
                                                                                                                                                                                                            v72.f1 f1Var6 = this.f276916d;
                                                                                                                                                                                                            if (f1Var6 == null) {
                                                                                                                                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            LinearLayout moreOptionSettingLayout = f1Var6.f379715g;
                                                                                                                                                                                                            kotlin.jvm.internal.o.f(moreOptionSettingLayout, "moreOptionSettingLayout");
                                                                                                                                                                                                            B3(arrayList, moreOptionSettingLayout);
                                                                                                                                                                                                            kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new a2(this, null), 3, null);
                                                                                                                                                                                                            return;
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
