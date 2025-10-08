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
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;
import oh5.f0;
import org.json.JSONException;
import qb2.h4;
import v72.z0;
import wa2.j0;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public final class d extends za2.m {
    public View G;
    public ViewGroup H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f260437J;
    public ImageView K;
    public j0 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // za2.m, gb2.m
    public void L() throws Throwable {
        String str;
        String str2;
        super.L();
        e();
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            j0 j0Var = this.L;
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

    @Override // za2.m
    public void S() {
        v72.o oVarA = v72.o.a(ad.b(getContext()), this, false);
        MMPAGView finderLiveMicStateAudioWaveIcon = oVarA.f379906l;
        kotlin.jvm.internal.o.f(finderLiveMicStateAudioWaveIcon, "finderLiveMicStateAudioWaveIcon");
        setFinderLiveMicStateAudioWaveIcon(finderLiveMicStateAudioWaveIcon);
        FrameLayout finderLiveMicMuteIcon = oVarA.f379899e;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        WeImageView finderLiveMicMuteIconWe = oVarA.f379900f;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIconWe, "finderLiveMicMuteIconWe");
        setFinderLiveMicMuteIconWe(finderLiveMicMuteIconWe);
        ConstraintLayout constraintLayout = oVarA.f379895a;
        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
        setRoot(constraintLayout);
        ConstraintLayout constraintLayout2 = oVarA.f379901g.f379909a;
        kotlin.jvm.internal.o.f(constraintLayout2, "getRoot(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout(constraintLayout2);
        ImageView finderLiveMicStateAudioAvatar = oVarA.f379903i;
        kotlin.jvm.internal.o.f(finderLiveMicStateAudioAvatar, "finderLiveMicStateAudioAvatar");
        setFinderLiveMicStateAudioAvatar(finderLiveMicStateAudioAvatar);
        FinderFixedTextView finderLiveMicStateAudioName = oVarA.f379905k;
        kotlin.jvm.internal.o.f(finderLiveMicStateAudioName, "finderLiveMicStateAudioName");
        setFinderLiveMicStateAudioName(finderLiveMicStateAudioName);
        ImageView finderLiveMicStateAudioBg = oVarA.f379904j;
        kotlin.jvm.internal.o.f(finderLiveMicStateAudioBg, "finderLiveMicStateAudioBg");
        setFinderLiveMicStateAudioBg(finderLiveMicStateAudioBg);
        TextView finderLiveMicHeartText = oVarA.f379898d;
        kotlin.jvm.internal.o.f(finderLiveMicHeartText, "finderLiveMicHeartText");
        setFinderLiveMicHeartText(finderLiveMicHeartText);
        TextView finderLiveMicUserLevel = oVarA.f379908n;
        kotlin.jvm.internal.o.f(finderLiveMicUserLevel, "finderLiveMicUserLevel");
        setFinderLiveMicUserLevel(finderLiveMicUserLevel);
        RelativeLayout relativeLayout = oVarA.f379897c.f379976a;
        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot(relativeLayout);
        setFinderLiveMicTagText(oVarA.f379907m.f379926b);
        z0 z0Var = oVarA.f379902h;
        RelativeLayout relativeLayout2 = z0Var.f380005a;
        kotlin.jvm.internal.o.f(relativeLayout2, "getRoot(...)");
        this.G = relativeLayout2;
        ConstraintLayout finderLiveMicHeartRangeLayout = z0Var.f380006b;
        kotlin.jvm.internal.o.f(finderLiveMicHeartRangeLayout, "finderLiveMicHeartRangeLayout");
        this.H = finderLiveMicHeartRangeLayout;
        FinderFixedTextView finderLiveMicHeartRangeText = z0Var.f380007c;
        kotlin.jvm.internal.o.f(finderLiveMicHeartRangeText, "finderLiveMicHeartRangeText");
        this.I = finderLiveMicHeartRangeText;
        FinderFixedTextView finderLiveMicSingleHeartText = z0Var.f380009e;
        kotlin.jvm.internal.o.f(finderLiveMicSingleHeartText, "finderLiveMicSingleHeartText");
        this.f260437J = finderLiveMicSingleHeartText;
        ImageView soloGiftIcon = z0Var.f380011g;
        kotlin.jvm.internal.o.f(soloGiftIcon, "soloGiftIcon");
        this.K = soloGiftIcon;
        k4 k4Var = k4.f304092a;
        TextView textView = this.I;
        if (textView == null) {
            kotlin.jvm.internal.o.o("singleRangeText");
            throw null;
        }
        k4Var.a3(textView);
        z0Var.f380008d.setVisibility(8);
        RelativeLayout relativeLayout3 = oVarA.f379896b.f379894a;
        kotlin.jvm.internal.o.f(relativeLayout3, "getRoot(...)");
        this.L = new j0(relativeLayout3);
    }

    @Override // za2.m, wa2.l0
    public void e() {
        f0 f0Var;
        h4 h4VarG;
        k0 k0VarY = getPluginAbility().Y();
        f0 f0Var2 = f0.f319900a;
        if (k0VarY == null || k0VarY.G() == null) {
            f0Var = null;
        } else {
            ViewGroup viewGroup = this.H;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("singleHeartLayout");
                throw null;
            }
            viewGroup.setOnClickListener(this);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            ViewGroup viewGroup2 = this.H;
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
            View view = this.G;
            if (view == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getFinderLiveMicHeartText().setVisibility(8);
            ViewGroup viewGroup3 = this.H;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("singleHeartLayout");
                throw null;
            }
            viewGroup3.setVisibility(0);
            ImageView imageView = this.K;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("soloGiftIcon");
                throw null;
            }
            imageView.setVisibility(8);
            TextView textView = this.f260437J;
            if (textView == null) {
                kotlin.jvm.internal.o.o("singleHeartText");
                throw null;
            }
            textView.setTypeface(Typeface.defaultFromStyle(0));
            TextView textView2 = this.f260437J;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("singleHeartText");
                throw null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.I;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("singleRangeText");
                throw null;
            }
            textView3.setVisibility(8);
            int iL = getPluginAbility().Y().l(getBindLinkMicUser());
            TextView textView4 = this.I;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("singleRangeText");
                throw null;
            }
            textView4.setText(String.valueOf(iL));
            if (iL == 1) {
                TextView textView5 = this.I;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView5.setTextColor(getContext().getResources().getColor(R.color.f35911pg));
                TextView textView6 = this.I;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView6.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.ck_));
                ViewGroup viewGroup4 = this.H;
                if (viewGroup4 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup4.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8v));
            } else if (iL == 2) {
                TextView textView7 = this.I;
                if (textView7 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView7.setTextColor(getContext().getResources().getColor(R.color.f35939q5));
                TextView textView8 = this.I;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView8.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnp));
                ViewGroup viewGroup5 = this.H;
                if (viewGroup5 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup5.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            } else if (iL != 3) {
                TextView textView9 = this.I;
                if (textView9 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView9.setTextColor(getContext().getResources().getColor(R.color.f35938q4));
                TextView textView10 = this.I;
                if (textView10 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView10.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cl6));
                ViewGroup viewGroup6 = this.H;
                if (viewGroup6 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup6.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            } else {
                TextView textView11 = this.I;
                if (textView11 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView11.setTextColor(getContext().getResources().getColor(R.color.f35938q4));
                TextView textView12 = this.I;
                if (textView12 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView12.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.cnq));
                ViewGroup viewGroup7 = this.H;
                if (viewGroup7 == null) {
                    kotlin.jvm.internal.o.o("singleHeartLayout");
                    throw null;
                }
                viewGroup7.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.a8u));
            }
            if (h4VarG.f334441h == 1) {
                if (h4VarG.j()) {
                    TextView textView13 = this.I;
                    if (textView13 == null) {
                        kotlin.jvm.internal.o.o("singleRangeText");
                        throw null;
                    }
                    textView13.setVisibility(0);
                }
                TextView textView14 = this.f260437J;
                if (textView14 == null) {
                    kotlin.jvm.internal.o.o("singleHeartText");
                    throw null;
                }
                ImageView imageView2 = this.K;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("soloGiftIcon");
                    throw null;
                }
                P(textView14, imageView2);
            } else {
                TextView textView15 = this.I;
                if (textView15 == null) {
                    kotlin.jvm.internal.o.o("singleRangeText");
                    throw null;
                }
                textView15.setVisibility(0);
                TextView textView16 = this.f260437J;
                if (textView16 == null) {
                    kotlin.jvm.internal.o.o("singleHeartText");
                    throw null;
                }
                Q(textView16);
            }
        } else {
            super.e();
            View view2 = this.G;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (f0Var2 == null) {
            super.e();
            View view3 = this.G;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public o92.a getBattleResultWidget() {
        j0 j0Var = this.L;
        if (j0Var != null) {
            return j0Var;
        }
        kotlin.jvm.internal.o.o("battleResultWidget");
        throw null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "VisitorSinglePkCoverAudioWidget";
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.m, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.H;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("singleHeartLayout");
            throw null;
        }
        int id6 = viewGroup.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            F();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorSinglePkCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
