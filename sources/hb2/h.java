package hb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import java.util.ArrayList;
import oh5.f0;
import org.json.JSONException;
import qb2.h4;
import wa2.j0;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public class h extends za2.o {
    public ViewGroup C;
    public ViewGroup D;
    public TextView E;
    public ImageView F;
    public j0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, m0 pluginAbility, o0 service) {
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
            j0 j0Var = this.G;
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

    @Override // gb2.m
    public void M(TextView textView) {
        super.M(textView);
        W();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec A[PHI: r3
  0x00ec: PHI (r3v2 int) = (r3v1 int), (r3v3 int), (r3v4 int), (r3v5 int) binds: [B:9:0x003e, B:11:0x0049, B:13:0x0054, B:15:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.h.U():void");
    }

    public final void W() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        ViewGroup root = getRoot();
        kotlin.jvm.internal.o.e(root, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        cVar.c((ConstraintLayout) root);
        if (n()) {
            ViewGroup viewGroup = this.C;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            cVar.b(viewGroup.getId(), 2);
            ViewGroup viewGroup2 = this.C;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            cVar.e(viewGroup2.getId(), 1, 0, 1, is4.a.b(getRoot().getContext(), 4));
            TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
            if (finderLiveMicHeartText != null) {
                cVar.b(finderLiveMicHeartText.getId(), 2);
                cVar.e(finderLiveMicHeartText.getId(), 1, 0, 1, is4.a.b(getRoot().getContext(), 4));
            }
        } else {
            ViewGroup viewGroup3 = this.C;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            cVar.b(viewGroup3.getId(), 1);
            ViewGroup viewGroup4 = this.C;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            cVar.e(viewGroup4.getId(), 2, 0, 2, is4.a.b(getRoot().getContext(), 4));
            TextView finderLiveMicHeartText2 = getFinderLiveMicHeartText();
            if (finderLiveMicHeartText2 != null) {
                cVar.b(finderLiveMicHeartText2.getId(), 1);
                cVar.e(finderLiveMicHeartText2.getId(), 2, 0, 2, is4.a.b(getRoot().getContext(), 4));
            }
        }
        ViewGroup root2 = getRoot();
        kotlin.jvm.internal.o.e(root2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) root2;
        cVar.a(constraintLayout);
        constraintLayout.setConstraintSet(null);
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
                kotlin.jvm.internal.o.o("teamHeartLayout");
                throw null;
            }
            viewGroup.setOnClickListener(this);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            ViewGroup viewGroup2 = this.D;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("teamHeartLayout");
                throw null;
            }
            viewGroup2.setOnClickListener(null);
        }
        k0 k0VarY2 = getPluginAbility().Y();
        if (k0VarY2 == null || (h4VarG = k0VarY2.G()) == null) {
            f0Var2 = null;
        } else if (h4VarG.h() || h4VarG.i()) {
            ViewGroup viewGroup3 = this.C;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            viewGroup3.setVisibility(0);
            TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
            if (finderLiveMicHeartText != null) {
                finderLiveMicHeartText.setVisibility(8);
            }
            W();
            ViewGroup viewGroup4 = this.D;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("teamHeartLayout");
                throw null;
            }
            viewGroup4.setVisibility(0);
            ImageView imageView = this.F;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("teamGiftIcon");
                throw null;
            }
            imageView.setVisibility(8);
            TextView textView = this.E;
            if (textView == null) {
                kotlin.jvm.internal.o.o("teamHeartText");
                throw null;
            }
            textView.setTypeface(Typeface.defaultFromStyle(0));
            TextView textView2 = this.E;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("teamHeartText");
                throw null;
            }
            textView2.setVisibility(8);
            if (h4VarG.f334441h == 1) {
                TextView textView3 = this.E;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("teamHeartText");
                    throw null;
                }
                ImageView imageView2 = this.F;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("teamGiftIcon");
                    throw null;
                }
                P(textView3, imageView2);
            } else {
                TextView textView4 = this.E;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("teamHeartText");
                    throw null;
                }
                Q(textView4);
            }
            if (n()) {
                ViewGroup viewGroup5 = this.D;
                if (viewGroup5 == null) {
                    kotlin.jvm.internal.o.o("teamHeartLayout");
                    throw null;
                }
                viewGroup5.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38578a93));
            } else {
                ViewGroup viewGroup6 = this.D;
                if (viewGroup6 == null) {
                    kotlin.jvm.internal.o.o("teamHeartLayout");
                    throw null;
                }
                viewGroup6.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.f38577a92));
            }
        } else {
            super.e();
            ViewGroup viewGroup7 = this.C;
            if (viewGroup7 == null) {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
            viewGroup7.setVisibility(8);
        }
        if (f0Var2 == null) {
            super.e();
            ViewGroup viewGroup8 = this.C;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("pkHearLayout");
                throw null;
            }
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
        j0 j0Var = this.G;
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
        return "VisitorTeamPkCoverVideoWidget";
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorTeamPkCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.D;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("teamHeartLayout");
            throw null;
        }
        int id6 = viewGroup.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            F();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveMicVisitorTeamPkCoverVideoWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
