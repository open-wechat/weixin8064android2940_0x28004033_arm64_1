package hb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;
import oh5.f0;
import org.json.JSONException;
import qb2.h4;
import v72.h0;
import v72.z0;
import wa2.j0;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public final class e extends za2.o {
    public View C;
    public ViewGroup D;
    public TextView E;
    public TextView F;
    public ImageView G;
    public j0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // za2.o, gb2.m
    public void L() {
        String str;
        String str2;
        super.L();
        e();
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            j0 j0Var = this.H;
            if (j0Var == null) {
                kotlin.jvm.internal.o.o("battleResultWidget");
                throw null;
            }
            p pVar = bindMicData.f296806a;
            String str3 = "";
            if (pVar == null || (str = pVar.f422721c) == null) {
                str = "";
            }
            if (pVar != null && (str2 = pVar.f422719a) != null) {
                str3 = str2;
            }
            j0Var.c(str, str3);
        }
    }

    @Override // za2.o
    public void U() {
        h0 h0VarA = h0.a(ad.b(getContext()), this, false);
        FrameLayout finderLiveMicMuteIcon = h0VarA.f379738e;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        WeImageView finderLiveMicMuteIconWe = h0VarA.f379739f;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIconWe, "finderLiveMicMuteIconWe");
        setFinderLiveMicMuteIconWe(finderLiveMicMuteIconWe);
        RelativeLayout relativeLayout = h0VarA.f379734a;
        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
        setRoot(relativeLayout);
        ConstraintLayout constraintLayout = h0VarA.f379740g.f379909a;
        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout(constraintLayout);
        FinderFixedTextView finderLiveVideoLinkBottomBarName = h0VarA.f379743j;
        kotlin.jvm.internal.o.f(finderLiveVideoLinkBottomBarName, "finderLiveVideoLinkBottomBarName");
        setFinderLiveVideoLinkBottomBarName(finderLiveVideoLinkBottomBarName);
        setFinderLiveMicHeartText(h0VarA.f379737d);
        setFinderLiveMicTagText(h0VarA.f379742i.f379926b);
        RelativeLayout relativeLayout2 = h0VarA.f379736c.f379976a;
        kotlin.jvm.internal.o.f(relativeLayout2, "getRoot(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot(relativeLayout2);
        z0 z0Var = h0VarA.f379741h;
        RelativeLayout relativeLayout3 = z0Var.f380005a;
        kotlin.jvm.internal.o.f(relativeLayout3, "getRoot(...)");
        this.C = relativeLayout3;
        ConstraintLayout finderLiveMicHeartRangeLayout = z0Var.f380006b;
        kotlin.jvm.internal.o.f(finderLiveMicHeartRangeLayout, "finderLiveMicHeartRangeLayout");
        this.D = finderLiveMicHeartRangeLayout;
        FinderFixedTextView finderLiveMicHeartRangeText = z0Var.f380007c;
        kotlin.jvm.internal.o.f(finderLiveMicHeartRangeText, "finderLiveMicHeartRangeText");
        this.E = finderLiveMicHeartRangeText;
        FinderFixedTextView finderLiveMicSingleHeartText = z0Var.f380009e;
        kotlin.jvm.internal.o.f(finderLiveMicSingleHeartText, "finderLiveMicSingleHeartText");
        this.F = finderLiveMicSingleHeartText;
        ImageView soloGiftIcon = z0Var.f380011g;
        kotlin.jvm.internal.o.f(soloGiftIcon, "soloGiftIcon");
        this.G = soloGiftIcon;
        setFinderLiveVideoLinkBottomBarUserLevel(h0VarA.f379744k);
        k4 k4Var = k4.f304092a;
        TextView textView = this.E;
        if (textView == null) {
            kotlin.jvm.internal.o.o("singleRangeText");
            throw null;
        }
        k4Var.a3(textView);
        z0Var.f380008d.setVisibility(8);
        RelativeLayout relativeLayout4 = h0VarA.f379735b.f379894a;
        kotlin.jvm.internal.o.f(relativeLayout4, "getRoot(...)");
        this.H = new j0(relativeLayout4);
    }

    @Override // za2.o, wa2.l0
    public void e() {
        f0 f0Var;
        h4 h4VarG;
        k0 k0VarY = getPluginAbility().Y();
        f0 f0Var2 = f0.f319900a;
        if (k0VarY == null || k0VarY.G() == null) {
            f0Var = null;
        } else {
            ViewGroup viewGroup = this.D;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("singleHeartLayout");
                throw null;
            }
            viewGroup.setOnClickListener(this);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            ViewGroup viewGroup2 = this.D;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("singleHeartLayout");
                throw null;
            }
            viewGroup2.setOnClickListener(null);
        }
        k0 k0VarY2 = getPluginAbility().Y();
        if (k0VarY2 == null || (h4VarG = k0VarY2.G()) == null) {
            f0Var2 = null;
        } else if (h4VarG.h() || h4VarG.i()) {
            View view = this.C;
            if (view == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
            if (finderLiveMicHeartText != null) {
                finderLiveMicHeartText.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.D;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("singleHeartLayout");
                throw null;
            }
            viewGroup3.setVisibility(0);
            ImageView imageView = this.G;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("soloGiftIcon");
                throw null;
            }
            imageView.setVisibility(8);
            TextView textView = this.F;
            if (textView == null) {
                kotlin.jvm.internal.o.o("singleHeartText");
                throw null;
            }
            textView.setTypeface(Typeface.defaultFromStyle(0));
            TextView textView2 = this.F;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("singleHeartText");
                throw null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.E;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("singleRangeText");
                throw null;
            }
            textView3.setVisibility(8);
            int iL = getPluginAbility().Y().l(getBindLinkMicUser());
            TextView textView4 = this.E;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("singleRangeText");
                throw null;
            }
            textView4.setText(String.valueOf(iL));
            if (iL == 1) {
                TextView textView5 = this.E;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView5.setTextColor(getContext().getResources().getColor(R.color.f35911pg));
                TextView textView6 = this.E;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView6.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.ck_));
                ViewGroup viewGroup4 = this.D;
                if (viewGroup4 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup4.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8v));
            } else if (iL == 2) {
                TextView textView7 = this.E;
                if (textView7 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView7.setTextColor(getContext().getResources().getColor(R.color.f35939q5));
                TextView textView8 = this.E;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView8.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnp));
                ViewGroup viewGroup5 = this.D;
                if (viewGroup5 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup5.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            } else if (iL != 3) {
                TextView textView9 = this.E;
                if (textView9 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView9.setTextColor(getContext().getResources().getColor(R.color.f35938q4));
                TextView textView10 = this.E;
                if (textView10 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView10.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cl6));
                ViewGroup viewGroup6 = this.D;
                if (viewGroup6 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup6.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            } else {
                TextView textView11 = this.E;
                if (textView11 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView11.setTextColor(getContext().getResources().getColor(R.color.f35938q4));
                TextView textView12 = this.E;
                if (textView12 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView12.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnq));
                ViewGroup viewGroup7 = this.D;
                if (viewGroup7 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup7.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            }
            if (h4VarG.f334441h == 1) {
                if (h4VarG.j()) {
                    TextView textView13 = this.E;
                    if (textView13 == null) {
                        kotlin.jvm.internal.o.o("singleRangeText");
                        throw null;
                    }
                    textView13.setVisibility(0);
                }
                TextView textView14 = this.F;
                if (textView14 == null) {
                    kotlin.jvm.internal.o.o("singleHeartText");
                    throw null;
                }
                ImageView imageView2 = this.G;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("soloGiftIcon");
                    throw null;
                }
                P(textView14, imageView2);
            } else {
                TextView textView15 = this.E;
                if (textView15 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView15.setVisibility(0);
                TextView textView16 = this.F;
                if (textView16 == null) {
                    kotlin.jvm.internal.o.o("singleHeartText");
                    throw null;
                }
                Q(textView16);
            }
        } else {
            super.e();
            View view2 = this.C;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (f0Var2 == null) {
            super.e();
            View view3 = this.C;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public o92.a getBattleResultWidget() {
        j0 j0Var = this.H;
        if (j0Var != null) {
            return j0Var;
        }
        kotlin.jvm.internal.o.o("battleResultWidget");
        throw null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "VisitorSinglePkCoverVideoWidget";
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.o, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.D;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("singleHeartLayout");
            throw null;
        }
        int id6 = viewGroup.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            F();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
