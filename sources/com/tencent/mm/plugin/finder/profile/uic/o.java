package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a92;
import wq4.al2;
import wq4.hj0;
import wq4.yw3;

/* loaded from: classes2.dex */
public final class o implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ i0 f117182d;

    public o(i0 i0Var) {
        this.f117182d = i0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int i17;
        int i18;
        HashMap map;
        String string;
        boolean z16;
        boolean z17;
        HashMap map2;
        String string2;
        fk2.o0 o0VarN3;
        al2 al2Var;
        fk2.o0 o0VarN32;
        al2 al2Var2;
        String string3;
        int itemId = menuItem.getItemId();
        i0 i0Var = this.f117182d;
        if (itemId == 10002) {
            yo3.l.INSTANCE.b(540999703);
            i0Var.getClass();
            b32.s1 s1VarB = b32.h.f11556a.b(i0Var.getUsername());
            if (s1VarB != null) {
                com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
                AppCompatActivity activity = i0Var.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                com.tencent.mm.plugin.finder.assist.r7.v(r7Var, (MMActivity) activity, s1VarB, null, 4, null);
                return;
            }
            return;
        }
        if (itemId == 10010) {
            AppCompatActivity activity2 = i0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            lb lbVar = (lb) d05.z.f207384a.a(activity2).a(lb.class);
            lbVar.getClass();
            b32.g gVar = b32.h.f11556a;
            boolean zA = j42.r.a(gVar.b(lbVar.getUsername()));
            boolean z18 = !zA;
            ((jm2.v) ((jm2.g0) bv4.n0.c(jm2.g0.class))).da(2, lbVar.getUsername(), z18);
            if (zA || !b32.g.h(gVar, lbVar.getUsername(), null, true, false, 10, null)) {
                i17 = 0;
                i18 = 1;
                lbVar.F3(z18, true);
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) lbVar.getContext(), 1, true);
                i17 = 0;
                i1Var.q(lbVar.getContext().getResources().getString(R.string.eoh), 17, 0);
                i1Var.f198461i = new ba(lbVar);
                i1Var.f198469q = new ca(lbVar, zA);
                i1Var.u();
                i18 = 1;
            }
            String stringExtra = i0Var.getIntent().getStringExtra("key_aditional_client_udf_kv");
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (stringExtra.length() != 0) {
                i18 = i17;
            }
            if (i18 != 0) {
                map = null;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(stringExtra);
                    Iterator<String> itKeys = jSONObject.keys();
                    kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                    map = new HashMap();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Any");
                        map.put(next, obj);
                    }
                } catch (JSONException unused) {
                }
            }
            if (map == null) {
                map = new HashMap();
            }
            map.put("view_id", "panel_unlook_button");
            AppCompatActivity context = i0Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            map.put("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : i17));
            map.put("finder_username", i0Var.getUsername());
            map.put("source_feedid", ah0.v.t(i0Var.O3()));
            String str = (String) ((oh5.n) i0Var.C).getValue();
            if (str == null) {
                str = "";
            }
            map.put("source_feed_sessionbuffer", str);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 25496);
            return;
        }
        String str2 = "null cannot be cast to non-null type kotlin.Any";
        if (itemId == 10011) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            AppCompatActivity context2 = i0Var.getActivity();
            j0Var.getClass();
            kotlin.jvm.internal.o.g(context2, "context");
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            if (bVarV2 == null || (string = bVarV2.D0().getString(8)) == null) {
                string = "";
            }
            String str3 = String.format(string.concat("?wechat_real_lang=%s&username=%s"), Arrays.copyOf(new Object[]{com.tencent.mm.sdk.platformtools.k2.d(), np2.c.e(context2)}, 2));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                tw4.u7.makeText(context2, "url:".concat(str3), 1).show();
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str3);
            oq4.l.j(context2, "webview", ".ui.tools.WebViewUI", intent, null);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.Mc((fk2.f3) mVarC, context2, 9L, 1L, false, 0, 0, null, 120, null);
            return;
        }
        fz fzVar = jz.f126821y1;
        switch (itemId) {
            case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                long longExtra = i0Var.getActivity().getIntent().getLongExtra("KEY_FINDER_FEEDID", 0L);
                long longExtra2 = i0Var.getActivity().getIntent().getLongExtra("finder_read_feed_id", 0L);
                if (longExtra == 0) {
                    longExtra = longExtra2;
                }
                jz jzVarF = fzVar.f(i0Var.getContext());
                int integer = (jzVarF == null || (o0VarN32 = jzVarF.N3(-1)) == null || (al2Var2 = o0VarN32.f230518h) == null) ? 0 : al2Var2.getInteger(5);
                String strValueOf = String.valueOf(i0Var.getActivity().getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
                if (((Boolean) ((o32.g) ((oh5.n) a20.Ra).getValue()).p()).booleanValue()) {
                    String str6 = String.format("t=weixin_report/w_type&scene=58&wechat_real_lang=%s&user_ID=%s&commentscene=%s&refid=%s&from_scene=%s", Arrays.copyOf(new Object[]{com.tencent.mm.sdk.platformtools.k2.d(), i0Var.getUsername(), String.valueOf(integer), ah0.v.t(longExtra), strValueOf}, 5));
                    kotlin.jvm.internal.o.f(str6, "format(...)");
                    jz jzVarF2 = fzVar.f(i0Var.getContext());
                    if (jzVarF2 == null || (o0VarN3 = jzVarF2.N3(-1)) == null || (al2Var = o0VarN3.f230518h) == null || (string2 = al2Var.getString(1)) == null) {
                        string2 = "";
                    }
                    if (string2.length() > 0) {
                        str6 = String.format(str6.concat("&context_id=%s"), Arrays.copyOf(new Object[]{string2}, 1));
                        kotlin.jvm.internal.o.f(str6, "format(...)");
                    }
                    Activity context3 = i0Var.getContext();
                    kotlin.jvm.internal.o.g(context3, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context3 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    String str7 = ((jz) zVar.a((AppCompatActivity) context3).a(jz.class)).f126836q;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (str7.length() > 0) {
                        str6 = String.format(str6.concat("&tabcontextid=%s&clicktabcontextid=%s"), Arrays.copyOf(new Object[]{str7, str7}, 2));
                        kotlin.jvm.internal.o.f(str6, "format(...)");
                    }
                    y42.t2 t2Var = y42.t2.f429717a;
                    Activity context4 = i0Var.getContext();
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    yw3 yw3Var = new yw3();
                    yw3Var.set(0, "wxalite949d20096e938e0a9b88fb5793431a26");
                    yw3Var.set(2, str6);
                    finderJumpInfo.setLite_app_info(yw3Var);
                    y42.t2.I(t2Var, context4, new y42.l0(finderJumpInfo), null, null, null, 28, null);
                } else {
                    String string4 = i0Var.getActivity().getString(R.string.cu6, com.tencent.mm.sdk.platformtools.k2.d(), i0Var.getUsername(), String.valueOf(integer), ah0.v.t(longExtra), strValueOf);
                    kotlin.jvm.internal.o.f(string4, "getString(...)");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfProfileActionBarUIC", "ConstantsProfile.MenuId.EXPOSE URL=".concat(string4), null);
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", string4);
                    oq4.l.j(i0Var.getActivity(), "webview", ".ui.tools.WebViewUI", intent2, null);
                }
                String stringExtra2 = i0Var.getIntent().getStringExtra("key_aditional_client_udf_kv");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                if (stringExtra2.length() > 0) {
                    bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.T1, md2.j4.f304079a.w(stringExtra2), null, null, null, null, false, 124, null);
                }
                if (stringExtra2.length() == 0) {
                    map2 = null;
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject(stringExtra2);
                        Iterator<String> itKeys2 = jSONObject2.keys();
                        kotlin.jvm.internal.o.f(itKeys2, "keys(...)");
                        map2 = new HashMap();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object obj2 = jSONObject2.get(next2);
                            String str8 = str2;
                            kotlin.jvm.internal.o.e(obj2, str8);
                            map2.put(next2, obj2);
                            str2 = str8;
                        }
                    } catch (JSONException unused2) {
                    }
                }
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put("view_id", "panel_complaint_button");
                jz jzVarF3 = fzVar.f(i0Var.getActivity());
                map2.put("comment_scene", Integer.valueOf(jzVarF3 != null ? jzVarF3.f126830m : 0));
                map2.put("finder_username", i0Var.getUsername());
                map2.put("source_feedid", ah0.v.t(i0Var.O3()));
                String str9 = (String) ((oh5.n) i0Var.C).getValue();
                if (str9 == null) {
                    str9 = "";
                }
                map2.put("source_feed_sessionbuffer", str9);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map2, 25496);
                hj0 hj0Var = new hj0();
                hj0Var.set(3, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 14))));
                hj0Var.set(0, Long.valueOf(longExtra));
                Activity context5 = i0Var.getContext();
                kotlin.jvm.internal.o.g(context5, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context5 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                hj0Var.set(1, ((n2) zVar2.a((AppCompatActivity) context5).a(n2.class)).getUsername());
                fk2.s3 s3Var = fk2.a4.D;
                jz jzVarF4 = fzVar.f(i0Var.getContext());
                s3Var.a(jzVarF4 != null ? jzVarF4.J3() : null, hj0Var);
                return;
            case 10005:
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[5];
                lVarArr[0] = new oh5.l("view_id", "profile_more_information");
                jz jzVarF5 = fzVar.f(i0Var.getActivity());
                lVarArr[1] = new oh5.l("finder_tab_context_id", jzVarF5 != null ? jzVarF5.f126836q : null);
                jz jzVarF6 = fzVar.f(i0Var.getActivity());
                lVarArr[2] = new oh5.l("finder_context_id", jzVarF6 != null ? jzVarF6.f126832o : null);
                jz jzVarF7 = fzVar.f(i0Var.getActivity());
                lVarArr[3] = new oh5.l("comment_scene", jzVarF7 != null ? Integer.valueOf(jzVarF7.f126830m) : null);
                lVarArr[4] = new oh5.l("author_finder_username", i0Var.getUsername());
                ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
                Activity context6 = i0Var.getContext();
                kotlin.jvm.internal.o.g(context6, "context");
                d05.z zVar3 = d05.z.f207384a;
                if (!(context6 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((lj2.j) ((oh5.n) ((lb) zVar3.a((AppCompatActivity) context6).a(lb.class)).L1).getValue()).i();
                return;
            case 10006:
                a92 a92Var = ((j2) n2.f117144s.get(i0Var.getUsername())).f116979v;
                if (a92Var == null || (string3 = a92Var.getString(0)) == null) {
                    return;
                }
                Intent intent3 = new Intent();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfProfileActionBarUIC", "url=".concat(string3), null);
                intent3.putExtra("rawUrl", string3);
                oq4.l.j(i0Var.getContext(), "webview", ".ui.tools.WebViewUI", intent3, null);
                return;
            default:
                return;
        }
    }
}
