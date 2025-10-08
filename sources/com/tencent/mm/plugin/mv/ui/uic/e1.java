package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.UniCommentDrawer;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import wq4.vh4;

/* loaded from: classes2.dex */
public final class e1 extends UIComponent {

    /* renamed from: d */
    public com.tencent.mm.plugin.finder.view.s4 f142291d;

    /* renamed from: e */
    public com.tencent.mm.plugin.finder.uniComments.c2 f142292e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.mv.ui.view.h2 f142293f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.mv.ui.view.z3 f142294g;

    /* renamed from: h */
    public final d74.u f142295h;

    /* renamed from: i */
    public final HashMap f142296i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142293f = new com.tencent.mm.plugin.mv.ui.view.h2(getContext());
        this.f142294g = new com.tencent.mm.plugin.mv.ui.view.z3(activity, new d1(activity));
        oh5.h.a(z0.f142745d);
        this.f142295h = new c1(this, activity);
        this.f142296i = new HashMap();
    }

    public final void B3(String username, boolean z16) {
        Integer numValueOf;
        kotlin.jvm.internal.o.g(username, "username");
        if (z16) {
            vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 7, vh4.class);
            numValueOf = vh4Var != null ? Integer.valueOf(vh4Var.f412540w + 1) : null;
            vh4 vh4Var2 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 7, vh4.class);
            if (vh4Var2 != null) {
                vh4Var2.f412540w = numValueOf.intValue();
            }
        } else {
            vh4 vh4Var3 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 7, vh4.class);
            numValueOf = vh4Var3 != null ? Integer.valueOf(vh4Var3.f412541x + 1) : null;
            vh4 vh4Var4 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 7, vh4.class);
            if (vh4Var4 != null) {
                vh4Var4.f412541x = numValueOf.intValue();
            }
        }
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("report_scene", 19);
        intent.putExtra("key_enter_profile_type", 1);
        intent.putExtra("key_not_request_focus", true);
        intent.putExtra("key_hide_float_ball", true);
        intent.putExtra("key_from_comment_scene", 91);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(7, 2, 32, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.t(getActivity(), intent);
    }

    public final void C3() {
        if (this.f142291d == null) {
            com.tencent.mm.plugin.finder.view.q4 q4Var = com.tencent.mm.plugin.finder.view.s4.f124977i;
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            View decorView = getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            this.f142291d = q4Var.b((MMActivity) activity, decorView, 2, false, 70);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(xa3.u r24, long r25, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback r27) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.e1.D3(xa3.u, long, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$CloseDrawerCallback):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        com.tencent.mm.plugin.finder.view.s4 s4Var = this.f142291d;
        if (!(s4Var != null && s4Var.b())) {
            return false;
        }
        com.tencent.mm.plugin.finder.view.s4 s4Var2 = this.f142291d;
        if (s4Var2 != null) {
            s4Var2.a();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        C3();
        if (this.f142292e == null) {
            int i16 = com.tencent.mm.plugin.finder.uniComments.c2.f122436b;
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            View decorView = getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            mMActivity.getWindow().setSoftInputMode(50);
            com.tencent.mm.plugin.finder.uniComments.c2 c2Var = new com.tencent.mm.plugin.finder.uniComments.c2(2, false, null, 4, null);
            c2Var.f122437a = mMActivity;
            int i17 = UniCommentDrawer.R;
            com.tencent.mm.plugin.finder.uniComments.a5 a5Var = new com.tencent.mm.plugin.finder.uniComments.a5(new com.tencent.mm.plugin.finder.uniComments.q3(mMActivity));
            UniCommentDrawer uniCommentDrawer = new UniCommentDrawer(mMActivity);
            Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i18 = pointB.x;
            int i19 = pointB.y;
            System.nanoTime();
            boolean z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z16) {
                if (i19 >= i18) {
                    i18 = i19;
                }
                i19 = i18;
            }
            uniCommentDrawer.setTopOffset((int) (i19 * 0.25d));
            Context context = uniCommentDrawer.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            a5Var.f122420q = context;
            uniCommentDrawer.setId(R.id.ean);
            a5Var.f122414h = uniCommentDrawer;
            uniCommentDrawer.setSquaresBackgroundResource(R.drawable.w3);
            uniCommentDrawer.setEnableClickBackgroundToCloseDrawer(true);
            uniCommentDrawer.h(a5Var);
            a5Var.h().setScene(2);
            a5Var.h().setSelfProfile(a5Var.h().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() == 1);
            com.tencent.mm.plugin.finder.uniComments.g2 g2Var = a5Var.f122410d;
            com.tencent.mm.plugin.finder.uniComments.q3 q3Var = g2Var instanceof com.tencent.mm.plugin.finder.uniComments.q3 ? (com.tencent.mm.plugin.finder.uniComments.q3) g2Var : null;
            if (q3Var != null) {
                q3Var.f122592e = 70;
            }
            kotlin.jvm.internal.o.e(g2Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.uniComments.UniCommentDrawerPresenter");
            ((com.tencent.mm.plugin.finder.uniComments.q3) g2Var).f122606v = false;
            decorView.post(new com.tencent.mm.plugin.finder.uniComments.e2(mMActivity, decorView, uniCommentDrawer, new FrameLayout.LayoutParams(-1, -1), a5Var, false));
            this.f142292e = c2Var;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.view.s4 s4Var = this.f142291d;
        if (s4Var != null) {
            s4Var.a();
        }
    }
}
