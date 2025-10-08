package ja2;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import qb2.h4;
import zd2.d4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class f extends o {
    public final View A;
    public final View B;
    public final ImageView C;
    public final TextView D;
    public final View E;
    public final ImageView F;
    public final TextView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup root, ia2.e server) {
        super(root, server);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(server, "server");
        this.A = root.findViewById(R.id.eoy);
        View viewFindViewById = root.findViewById(R.id.eow);
        this.B = viewFindViewById;
        this.C = (ImageView) root.findViewById(R.id.eov);
        this.D = (TextView) root.findViewById(R.id.eox);
        View viewFindViewById2 = root.findViewById(R.id.eos);
        this.E = viewFindViewById2;
        this.F = (ImageView) root.findViewById(R.id.eor);
        this.G = (TextView) root.findViewById(R.id.eot);
        int i16 = nk.b(root.getContext()).x / 2;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(((i16 * 7) / 25) + i16);
        }
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 == null) {
            return;
        }
        marginLayoutParams2.setMarginStart(i16 + ((i16 * 7) / 25));
    }

    @Override // ja2.n0
    public void a(boolean z16) {
        View view = this.f278889i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278895o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        e4 e4Var = this.f278906z;
        e4Var.d();
        e4Var.c(1000L, 1000L);
        xi0.l lVar = xi0.m.f423963a;
        ia2.e eVar = this.f278882b;
        b8 b8Var = (b8) eVar;
        h4 h4Var = ((d4) b8Var.a().a(d4.class)).Y;
        this.f278898r.setText(lVar.b(h4Var != null ? h4Var.f334436c : 0, ":"));
        h(false);
        setVisible(0);
        if (!z16) {
            View view3 = this.A;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i();
            View view4 = this.f278895o;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f278899s;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f278900t;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!(((d4) ((b8) eVar).a().a(d4.class)).f443706s.size() == 1)) {
            View view7 = this.A;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        b32.g gVar = b32.h.f11556a;
        s1 s1VarB = gVar.b(((v0) b8Var.a().a(v0.class)).f444185n);
        String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : null;
        xd2.p pVarV3 = ((d4) b8Var.a().a(d4.class)).V3();
        String str = pVarV3 != null ? pVarV3.f422720b : null;
        s1 s1VarB2 = gVar.b(((v0) b8Var.a().a(v0.class)).f444185n);
        String strG0 = s1VarB2 != null ? s1VarB2.G0() : null;
        xd2.p pVarV32 = ((d4) b8Var.a().a(d4.class)).V3();
        String str2 = pVarV32 != null ? pVarV32.f422722d : null;
        p1 p1Var = p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
        ImageView battleStartSelfUserAvatar = this.C;
        kotlin.jvm.internal.o.f(battleStartSelfUserAvatar, "battleStartSelfUserAvatar");
        o1 o1Var = o1.f319029h;
        dVarA.c(wVar, battleStartSelfUserAvatar, p1Var.h(o1Var));
        fj0.d dVarA2 = p1Var.a();
        oe2.w wVar2 = new oe2.w(str, null, 2, null);
        ImageView battleStartOtherUserAvatar = this.F;
        kotlin.jvm.internal.o.f(battleStartOtherUserAvatar, "battleStartOtherUserAvatar");
        dVarA2.c(wVar2, battleStartOtherUserAvatar, p1Var.h(o1Var));
        this.D.setText(strG0);
        this.G.setText(str2);
        m2.j(this.f278883c, "selfAvatar:" + avatarUrl + " otherAvatarUrl:" + str + " selfNickname:" + strG0 + " otherNickname:" + str2, null);
    }

    @Override // ja2.o, ja2.n0
    public void e() {
        t();
        super.e();
    }

    @Override // ja2.o, ja2.n0
    public void f() {
        m2.j(this.f278883c, "onAnimationStart status:", null);
        if (((d4) ((b8) this.f278882b).a().a(d4.class)).f443706s.size() == 1) {
            View view = this.A;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "onStartBattleAnimateStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "onStartBattleAnimateStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = this.A;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "onStartBattleAnimateStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleBarWidget", "onStartBattleAnimateStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.A.animate().alpha(1.0f).setListener(null).setDuration(500L).setInterpolator(new AccelerateInterpolator()).start();
            this.f278881a.postDelayed(new e(this), 2500L);
            t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    @Override // ja2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja2.f.i():void");
    }

    @Override // ja2.o
    public String n() {
        return "FinderLiveBattleBarWidget";
    }

    @Override // ja2.o
    public void r() {
        super.r();
        setVisible(0);
    }

    public final void t() {
        View view = this.f278889i;
        RoundCornerRelativeLayout roundCornerRelativeLayout = view instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) view : null;
        if (roundCornerRelativeLayout != null) {
            ia2.e eVar = this.f278882b;
            h4 h4Var = ((d4) ((b8) eVar).a().a(d4.class)).Y;
            if (h4Var != null && h4Var.f() && h4Var.f334440g == 1) {
                l92.c cVar = (l92.c) ((d4) ((b8) eVar).a().a(d4.class)).B.getValue();
                int i16 = cVar != null ? cVar.f296819c : 0;
                if (!(i16 == 7 && h4Var.f334448o == 1) && (i16 == 7 || h4Var.f334448o == 1)) {
                    m2.j(this.f278883c, "stateError", null);
                    return;
                }
                int i17 = h4Var.f334448o;
                View view2 = this.f278881a;
                float fB = i17 == 1 ? is4.a.b(view2.getContext(), 12) : 0.0f;
                int iB = h4Var.f334448o == 1 ? is4.a.b(view2.getContext(), 16) : 0;
                if (this.f278888h != iB) {
                    roundCornerRelativeLayout.setRadius(fB);
                    ViewGroup.LayoutParams layoutParams = roundCornerRelativeLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.leftMargin = iB;
                        marginLayoutParams.rightMargin = iB;
                    }
                    this.f278888h = iB;
                }
            }
        }
    }
}
