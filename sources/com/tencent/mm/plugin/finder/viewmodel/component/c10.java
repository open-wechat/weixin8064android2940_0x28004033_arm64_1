package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;
import wq4.t92;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class c10 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m10 f125929d;

    public c10(m10 m10Var) {
        this.f125929d = m10Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        c75.s0 s0Var;
        tw4.g4 g4Var2;
        Object obj;
        Object obj2;
        char c16;
        int i16;
        char c17;
        Integer numValueOf;
        int i17;
        int i18;
        TextView textView;
        t92 mod_feed_info;
        Object obj3;
        long j16;
        String str;
        g4Var.clear();
        m10 m10Var = this.f125929d;
        BaseFinderFeed baseFinderFeed = m10Var.f127065e;
        if (baseFinderFeed == null || (s0Var = m10Var.f127067g) == null) {
            return;
        }
        String strE = np2.c.e(m10Var.getContext());
        t42.j8 j8Var = new t42.j8();
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "getCreateSecondMoreMenuListener: username=" + strE + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        v4Var.g(m10Var.getContext(), g4Var, baseFinderFeed);
        v4Var.s(m10Var.getContext(), g4Var, baseFinderFeed);
        v4Var.x(m10Var.getContext(), baseFinderFeed, g4Var, null, 200);
        v4Var.w(m10Var.getContext(), baseFinderFeed, g4Var);
        j8Var.a(g4Var, m10Var.getContext(), 204, 203, baseFinderFeed.getFeedObject().getStickyTime() != 0);
        boolean z16 = j42.i0.z(baseFinderFeed.getFeedObject().getFeedObject(), false, 1, null);
        Context context = s0Var.f20431e;
        if (!z16) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            pp2.h7 h7Var = (pp2.h7) d05.z.f207384a.a((MMActivity) context).d(pp2.h7.class);
            if (h7Var != null && ((p62.b4) h7Var).f324651d != null) {
                String username = baseFinderFeed.getFeedObject().getFeedObject().getUsername();
                if (username == null) {
                    username = "";
                }
                if (com.tencent.mm.plugin.finder.feed.model.j1.f102216a.d(username) != null) {
                    Activity context2 = m10Var.getContext();
                    kotlin.jvm.internal.o.g(context2, "context");
                    if (baseFinderFeed.getFeedObject().isLiveNoticeHide()) {
                        g4Var.g(124, context2.getString(R.string.m2u), R.raw.icon_regular_preview_on);
                    } else {
                        g4Var.g(123, context2.getString(R.string.m2s), R.raw.icon_regular_preview_off);
                    }
                }
            }
        }
        sf2.r1 r1Var = baseFinderFeed instanceof sf2.r1 ? (sf2.r1) baseFinderFeed : null;
        if (r1Var != null && r1Var.N1()) {
            if (j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject()) && v4Var.a0(m10Var.getContext())) {
                g4Var.g(304, m10Var.getContext().getString(R.string.gyt), R.raw.bullet_screen_lock_regular);
            } else {
                g4Var.g(303, m10Var.getContext().getString(R.string.gyx), R.raw.bullet_screen_regular);
            }
        }
        if (baseFinderFeed.getFeedObject().canShowSubtitleBtn()) {
            if (baseFinderFeed.getFeedObject().canShowSubtitle()) {
                g4Var.g(322, m10Var.getContext().getResources().getString(R.string.nst), R.raw.caption_lock_regular);
            } else {
                g4Var.g(321, m10Var.getContext().getResources().getString(R.string.nsv), R.raw.caption_regular);
            }
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (ah0.v.z(object_extend != null ? object_extend.getLong(30) : 0L, 1024L)) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "hasLiveCommentButton", null);
            FinderObject finderObject = baseFinderFeed.getFeedObject().getFeedObject();
            kotlin.jvm.internal.o.g(finderObject, "finderObject");
            zd2 object_extend2 = finderObject.getObject_extend();
            if (object_extend2 != null) {
                j16 = object_extend2.getLong(30);
                obj3 = "finder_tab_context_id";
            } else {
                obj3 = "finder_tab_context_id";
                j16 = 0;
            }
            boolean z17 = ah0.v.z(j16, 2048L) && v4Var.a0(m10Var.getContext());
            if (z17) {
                g4Var2 = g4Var;
                g4Var2.g(311, m10Var.getContext().getString(R.string.o0o), R.raw.icon_regular_disable_replay);
            } else {
                g4Var2 = g4Var;
                g4Var2.g(310, m10Var.getContext().getString(R.string.o0p), R.raw.icon_regular_replay);
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("view_id", "forward_menu_live_comment");
            fz fzVar = jz.f126821y1;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVarF = fzVar.f(context);
            if (jzVarF != null) {
                str = jzVarF.f126832o;
                obj = "view_id";
            } else {
                obj = "view_id";
                str = null;
            }
            lVarArr[1] = new oh5.l("finder_context_id", str);
            jz jzVarF2 = fzVar.f(context);
            obj2 = obj3;
            oh5.l lVar = new oh5.l(obj2, jzVarF2 != null ? jzVarF2.f126836q : null);
            c16 = 2;
            lVarArr[2] = lVar;
            jz jzVarF3 = fzVar.f(context);
            lVarArr[3] = new oh5.l("comment_scene", jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null);
            lVarArr[4] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
            lVarArr[5] = new oh5.l("live_commen_state", Integer.valueOf(z17 ? 2 : 1));
            ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
        } else {
            g4Var2 = g4Var;
            obj = "view_id";
            obj2 = "finder_tab_context_id";
            c16 = 2;
        }
        v4Var.G(m10Var.getContext(), baseFinderFeed, g4Var2);
        if (j42.s.e(m10Var.getContext())) {
            g4Var2.g(217, m10Var.getContext().getString(R.string.nfg), R.raw.bubble_setting_regular);
        } else {
            v4Var.d(m10Var.getContext(), baseFinderFeed, g4Var2);
        }
        Object obj4 = obj;
        Object obj5 = obj2;
        com.tencent.mm.plugin.finder.assist.v4.t(v4Var, g4Var, m10Var.getContext(), baseFinderFeed.getFeedObject().getMediaType(), 206, 205, baseFinderFeed.getFeedObject().getPrivate_flag() == 1, false, 64, null);
        Activity context3 = m10Var.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        String strT = ah0.v.t(baseFinderFeed.getItemId());
        if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_PROMOTION_SWITCH_BOOLEAN_SYNC, false)) {
            int color = context3.getResources().getColor(R.color.FG_1);
            int color2 = context3.getResources().getColor(R.color.FG_0);
            boolean zDisableHelpPromotion = baseFinderFeed.getFeedObject().disableHelpPromotion();
            String string = zDisableHelpPromotion ? context3.getResources().getString(R.string.mrw) : context3.getResources().getString(R.string.a_6);
            kotlin.jvm.internal.o.d(string);
            int i19 = zDisableHelpPromotion ? R.raw.icon_outlined_promote : R.raw.icons_outlined_heat_off;
            i16 = R.color.FG_1;
            g4Var.i(212, string, color, i19, color2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addIncreasePopularityMenu] feeId:" + strT + " no permission", null);
            i16 = R.color.FG_1;
        }
        v4Var.a(m10Var.getContext(), g4Var2, baseFinderFeed);
        com.tencent.mm.plugin.finder.feed.j8 j8Var2 = m10Var.f127068h;
        if ((j8Var2 != null && j8Var2.b0()) || ((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.I7).getValue()).p()).booleanValue()) {
            Activity context4 = m10Var.getContext();
            kotlin.jvm.internal.o.g(context4, "context");
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            g4Var2.g(125, context4.getResources().getString(((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118952ac).getValue()).p()).booleanValue() ? R.string.ded : R.string.mrq), R.raw.icons_outlined_data);
            jz jzVar = context4 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context4).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr2 = new oh5.l[6];
            lVarArr2[0] = new oh5.l(obj4, "forward_menu_administration");
            lVarArr2[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
            if (al2VarJ3 != null) {
                c17 = 5;
                numValueOf = Integer.valueOf(al2VarJ3.getInteger(5));
            } else {
                c17 = 5;
                numValueOf = null;
            }
            oh5.l lVar2 = new oh5.l("comment_scene", numValueOf);
            i17 = 2;
            lVarArr2[2] = lVar2;
            i18 = 3;
            lVarArr2[3] = new oh5.l("selfUin", Long.valueOf(new rj.v(rg0.j1.b().h()).longValue()));
            lVarArr2[4] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr2[c17] = new oh5.l(obj5, al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            ((kq1.a) vVar2).lc("view_exp", ph5.c1.j(lVarArr2), 25496);
        } else {
            i17 = 2;
            i18 = 3;
        }
        Activity context5 = m10Var.getContext();
        kotlin.jvm.internal.o.g(context5, "context");
        String strT2 = ah0.v.t(baseFinderFeed.getItemId());
        FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        if (objectDesc == null || (mod_feed_info = objectDesc.getMod_feed_info()) == null) {
            textView = null;
        } else if (mod_feed_info.getInteger(i18) == 0) {
            textView = null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addModFeedMenu] feeId:" + strT2 + " not displayed", null);
        } else {
            textView = null;
            g4Var.i(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, context5.getResources().getString(R.string.ns_), context5.getResources().getColor(i16), R.raw.icons_outlined_pencil2, mod_feed_info.getInteger(i18) == i17 ? context5.getResources().getColor(R.color.FG_0) : context5.getResources().getColor(R.color.FG_2));
        }
        g4Var2.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
        v4Var.b(m10Var.getContext(), baseFinderFeed, g4Var2);
        v4Var.q(m10Var.getContext(), baseFinderFeed, g4Var2);
        v4Var.n(m10Var.getContext(), baseFinderFeed, g4Var2);
        v4Var.e(m10Var.getContext(), baseFinderFeed, g4Var2);
        v4Var.i(m10Var.getContext(), baseFinderFeed, g4Var2);
        v4Var.f(m10Var.getContext(), baseFinderFeed, g4Var2);
        fk2.n3.f230498a.b(g4Var2);
        if (g4Var.z()) {
            com.tencent.mm.plugin.finder.view.xh xhVar = m10Var.f127064d;
            TextView textView2 = xhVar != null ? xhVar.f125332o : textView;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.view.xh xhVar2 = m10Var.f127064d;
            View view = xhVar2 != null ? xhVar2.f125326i : textView;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        com.tencent.mm.plugin.finder.view.xh xhVar3 = m10Var.f127064d;
        TextView textView3 = xhVar3 != null ? xhVar3.f125332o : textView;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.view.xh xhVar4 = m10Var.f127064d;
        View view2 = xhVar4 != null ? xhVar4.f125326i : textView;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        m10.B3(m10Var, g4Var2);
    }
}
