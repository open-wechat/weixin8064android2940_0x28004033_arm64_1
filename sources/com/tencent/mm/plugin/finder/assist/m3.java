package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.va;
import com.tencent.mm.plugin.finder.viewmodel.component.xa;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.jp1;
import wq4.mj;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class m3 {

    /* renamed from: a, reason: collision with root package name */
    public static final m3 f96899a = new m3();

    public final void a(c75.s0 holder, BaseFinderFeed item, com.tencent.mm.plugin.finder.feed.j8 j8Var, int i16, int i17, boolean z16, int i18) {
        String userName;
        String str;
        int i19;
        Class cls;
        boolean z17;
        c75.s0 s0Var;
        String str2;
        fz fzVar;
        String str3;
        al2 al2Var;
        BaseFinderFeed baseFinderFeed;
        boolean z18;
        ss0 ss0Var;
        fz fzVar2;
        Class cls2;
        String sessionBuffer;
        String string;
        String string2;
        String str4;
        Context context;
        String str5;
        String string3;
        String string4;
        MMActivity f115726d;
        Intent intent;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        mj bizInfo = item.getFeedObject().getBizInfo();
        boolean z19 = bizInfo != null;
        if (!z19) {
            userName = item.getFeedObject().getUserName();
        } else if (bizInfo == null || (userName = bizInfo.getString(0)) == null) {
            userName = "";
        }
        kotlin.jvm.internal.o.d(userName);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileUtils", "isBizProfile: " + z19, null);
        fz fzVar3 = jz.f126821y1;
        if (z19) {
            if (userName.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderProfileUtils", "jumpBizProfile: biz username is null", null);
                return;
            }
            Intent intent2 = new Intent();
            Context context2 = holder.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            fz.e(fzVar3, context2, intent2, item.getItemId(), null, 0, 1, false, 0, 192, null);
            intent2.putExtra("Contact_User", userName);
            intent2.putExtra("Contact_Scene", 213);
            intent2.putExtra("biz_profile_enter_from_finder", true);
            intent2.putExtra("force_get_contact", true);
            intent2.putExtra("key_use_new_contact_profile", true);
            intent2.putExtra("finder_feed_id", item.getItemId());
            intent2.putExtra("biz_profile_tab_type", 1);
            String sessionBuffer2 = item.getFeedObject().getFeedObject().getSessionBuffer();
            if (sessionBuffer2 == null || sessionBuffer2.length() == 0) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long itemId = item.getItemId();
                fzVar2 = fzVar3;
                cls2 = com.tencent.mm.plugin.finder.viewmodel.component.f4.class;
                jz jzVarF = fzVar2.f(context2);
                sessionBuffer = f3Var.Md(itemId, jzVarF != null ? jzVarF.f126830m : 0);
            } else {
                fzVar2 = fzVar3;
                cls2 = com.tencent.mm.plugin.finder.viewmodel.component.f4.class;
                sessionBuffer = item.getFeedObject().getFeedObject().getSessionBuffer();
            }
            intent2.putExtra("Contact_Scene_Note", sessionBuffer);
            intent2.putExtra("finder_from_feed_id", item.getFeedObject().getId());
            jz jzVarF2 = fzVar2.f(context2);
            intent2.putExtra("finder_from_feed_comment_scene", jzVarF2 != null ? jzVarF2.f126830m : 0);
            intent2.putExtra("finder_from_feed_type", item.getFeedObject().isLiveFeed() ? 1 : 2);
            jz jzVarF3 = fzVar2.f(context2);
            al2 al2VarJ3 = jzVarF3 != null ? jzVarF3.J3() : null;
            if ((j8Var == null || (f115726d = j8Var.getF115726d()) == null || (intent = f115726d.getIntent()) == null || !intent.getBooleanExtra("is_from_ad", false)) ? false : true) {
                jz jzVarF4 = fzVar2.f(context2);
                if (jzVarF4 != null && (str5 = jzVarF4.f126848w) != null) {
                    try {
                        String strOptString = new JSONObject(str5).optString("sns_ad");
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("adReportInfo", strOptString);
                            jSONObject.put("commentscene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
                            if (al2VarJ3 == null || (string3 = al2VarJ3.getString(2)) == null) {
                                string3 = "";
                            }
                            jSONObject.put("clicktabcontextid", string3);
                            if (al2VarJ3 == null || (string4 = al2VarJ3.getString(1)) == null) {
                                string4 = "";
                            }
                            jSONObject.put("findercontextid", string4);
                            jSONObject.put("feedid", ah0.v.t(item.getItemId()));
                            String string5 = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string5, "toString(...)");
                            intent2.putExtra("Contact_Finder_Buffer", wk5.i0.r(string5, ",", ";", false));
                        }
                    } catch (Exception unused) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderProfileUtils", "jumpBizProfile parse ad info", null);
                    }
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("commentscene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
                if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
                    string = "";
                }
                jSONObject2.put("clicktabcontextid", string);
                if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
                    string2 = "";
                }
                jSONObject2.put("findercontextid", string2);
                jSONObject2.put("feedid", ah0.v.t(item.getItemId()));
                String string6 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string6, "toString(...)");
                intent2.putExtra("Contact_Finder_Buffer", wk5.i0.r(string6, ",", ";", false));
            }
            if (((Number) a20.f118939a.P().p()).intValue() == 1) {
                l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
                boolean zIsTeenMode = a0Var != null ? a0Var.isTeenMode() : false;
                boolean z26 = ((context2 instanceof FinderShareFeedRelUI) || (context2 instanceof FinderShareFeedDetailUI) || (context2 instanceof FinderMsgFeedDetailUI)) ? false : true;
                if (zIsTeenMode && !z26) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context2);
                } else if (context2 instanceof MMActivity) {
                    d05.z zVar = d05.z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                    com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var = (com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a(appCompatActivity).a(cls2);
                    yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
                    FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
                    g3 g3Var = new g3(context2);
                    h3 h3Var = new h3(context2);
                    f4Var.getClass();
                    Activity context3 = f4Var.getContext();
                    kotlin.jvm.internal.o.g(context3, "context");
                    if (!(context3 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context3).a(xa.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    str4 = ";";
                    w65.d dVarC3 = xa.C3((xa) c1VarA, 6, com.tencent.mm.plugin.finder.viewmodel.component.f4.M3(f4Var, finderHomeTabFragment, item, holder, g3Var, h3Var, false, 32, null), null, 4, null);
                    com.tencent.mm.plugin.finder.viewmodel.component.u5 u5Var = (com.tencent.mm.plugin.finder.viewmodel.component.u5) zVar.a(appCompatActivity).e(com.tencent.mm.plugin.finder.viewmodel.component.u5.class);
                    context = context2;
                    if (u5Var != null) {
                        u5Var.C3((MMActivity) context, intent2, dVarC3, i17);
                    }
                }
                str4 = ";";
                context = context2;
            } else {
                str4 = ";";
                context = context2;
                oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            }
            if (context instanceof MMActivity) {
                od.N.c((MMActivity) context, item, i18 == 2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("finderusername", item.getFeedObject().getUserName());
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var2 = (fk2.f3) mVarC;
            String string7 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string7, "toString(...)");
            String strR = wk5.i0.r(string7, ",", str4, false);
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var2, 1, "link_avatar_profile", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
            return;
        }
        Context context4 = holder.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        jz jzVarF5 = fzVar3.f(context4);
        if (jzVarF5 != null) {
            i19 = jzVarF5.f126830m;
            str = ",";
        } else {
            str = ",";
            i19 = 0;
        }
        Intent intent3 = new Intent();
        Context context5 = holder.f20431e;
        MMActivity mMActivity = context5 instanceof MMActivity ? (MMActivity) context5 : null;
        if (mMActivity != null) {
            intent3.putExtra("key_to_user_name", mMActivity.getIntent().getStringExtra("key_to_user_name"));
            intent3.putExtra("from_user", mMActivity.getIntent().getStringExtra("from_user"));
            intent3.putExtra("key_from_user_name", mMActivity.getIntent().getStringExtra("key_from_user_name"));
            intent3.putExtra("report_scene", mMActivity.getIntent().getIntExtra("report_scene", 0));
        }
        intent3.putExtra("finder_username", item.getFeedObject().getUserName());
        intent3.putExtra("finder_read_feed_id", item.getFeedObject().getId());
        intent3.putExtra("finder_from_feed_id", item.getFeedObject().getId());
        intent3.putExtra("finder_from_feed_comment_scene", i19);
        intent3.putExtra("finder_from_feed_type", item.getFeedObject().isLiveFeed() ? 1 : 2);
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        intent3.putExtra("key_finder_collection_id", (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? null : Long.valueOf(ss0Var.getLong(0)));
        Context context6 = holder.f20431e;
        if (!(context6 instanceof FinderShareFeedRelUI) && !(context6 instanceof FinderShareFeedDetailUI) && !(context6 instanceof FinderMsgFeedDetailUI)) {
            intent3.putExtra("KEY_FROM_TIMELINE", true);
        }
        intent3.putExtra("key_entrance_type", i16);
        intent3.putExtra("key_click_avatar_type", i18);
        intent3.putExtra("key_if_living", z16);
        if (item.getFeedObject().isLiveFeed()) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("live_feedid", ah0.v.t(item.getFeedObject().getFeedObject().getId()));
            jp1 liveInfo = item.getFeedObject().getFeedObject().getLiveInfo();
            jSONObject4.put("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
            intent3.putExtra("key_aditional_client_udf_kv", jSONObject4.toString());
            JSONObject jSONObject5 = new JSONObject();
            cls = com.tencent.mm.plugin.finder.viewmodel.component.f4.class;
            jSONObject5.put("feedid", ah0.v.t(item.getFeedObject().getFeedObject().getId()));
            jp1 liveInfo2 = item.getFeedObject().getFeedObject().getLiveInfo();
            jSONObject5.put("liveid", ah0.v.t(liveInfo2 != null ? liveInfo2.getLong(0) : 0L));
            jSONObject5.put("panel_sence", "5");
            intent3.putExtra("key_aditional_client_udf_kv", jSONObject5.toString());
        } else {
            cls = com.tencent.mm.plugin.finder.viewmodel.component.f4.class;
        }
        Context context7 = holder.f20431e;
        kotlin.jvm.internal.o.f(context7, "getContext(...)");
        fz.e(fzVar3, context7, intent3, item.getItemId(), null, 0, 1, false, 0, 192, null);
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).sb(item, holder.getAdapterPosition(), String.valueOf(i19));
        d05.u uVar = d05.u.f207372a;
        Context context8 = holder.f20431e;
        kotlin.jvm.internal.o.f(context8, "getContext(...)");
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) uVar.b(context8).c(pp2.s8.class))).F3(item.getItemId(), intent3);
        if (((Number) a20.f118939a.P().p()).intValue() == 1) {
            Context context9 = holder.f20431e;
            kotlin.jvm.internal.o.f(context9, "getContext(...)");
            jz jzVar2 = context9 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context9).a(jz.class) : null;
            int i26 = jzVar2 != null ? jzVar2.f126830m : 0;
            boolean z27 = (i26 == 1 && item.getFeedObject().getBizInfo() == null) || i26 == 8 || i26 == 120;
            l44.a0 a0Var2 = (l44.a0) bv4.n0.c(l44.a0.class);
            boolean zIsTeenMode2 = a0Var2 != null ? a0Var2.isTeenMode() : false;
            boolean booleanExtra = intent3.getBooleanExtra("KEY_FROM_TIMELINE", false);
            if (!zIsTeenMode2 || booleanExtra) {
                String userName2 = item.getFeedObject().getUserName();
                Context context10 = holder.f20431e;
                kotlin.jvm.internal.o.f(context10, "getContext(...)");
                if (uVar.b(context10).e(FinderProfileDrawerUIC.class) != null) {
                    ((rd5.t0) rd5.t0.f344539d).g(new f3(userName2, item));
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    intent3.putExtra("finder_read_feed_id", z27 ? 0L : item.getFeedObject().getId());
                    intent3.putExtra("finder_from_feed_id", item.getFeedObject().getId());
                    intent3.putExtra("finder_from_feed_comment_scene", i26);
                    intent3.putExtra("finder_from_feed_type", item.getFeedObject().isLiveFeed() ? 1 : 2);
                    if (i26 == 212) {
                        intent3.putExtra("key_newlife_comment_scene", i26);
                    }
                    Context context11 = holder.f20431e;
                    kotlin.jvm.internal.o.f(context11, "getContext(...)");
                    FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) uVar.b(context11).e(FinderProfileDrawerUIC.class);
                    Context context12 = holder.f20431e;
                    kotlin.jvm.internal.o.f(context12, "getContext(...)");
                    com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var2 = (com.tencent.mm.plugin.finder.viewmodel.component.f4) uVar.b(context12).a(cls);
                    yx yxVar2 = j8Var instanceof yx ? (yx) j8Var : null;
                    FinderHomeTabFragment finderHomeTabFragment2 = yxVar2 != null ? yxVar2.f105315h : null;
                    f4Var2.getClass();
                    fzVar = fzVar3;
                    str3 = "finderusername";
                    z17 = true;
                    com.tencent.mm.plugin.finder.viewmodel.component.f4.M3(f4Var2, finderHomeTabFragment2, item, holder, new com.tencent.mm.plugin.finder.viewmodel.component.s3(finderProfileDrawerUIC), new com.tencent.mm.plugin.finder.viewmodel.component.t3(finderProfileDrawerUIC), false, 32, null);
                    if (finderProfileDrawerUIC != null) {
                        Activity context13 = f4Var2.getContext();
                        kotlin.jvm.internal.o.g(context13, "context");
                        d05.z zVar2 = d05.z.f207384a;
                        if (!(context13 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        xa xaVar = (xa) zVar2.a((AppCompatActivity) context13).a(xa.class);
                        com.tencent.mm.plugin.finder.viewmodel.component.u3 u3Var = new com.tencent.mm.plugin.finder.viewmodel.component.u3(finderProfileDrawerUIC);
                        xaVar.getClass();
                        finderProfileDrawerUIC.f125618q.add(new va(u3Var, xaVar, 5, null));
                    }
                    s0Var = holder;
                    Context context14 = s0Var.f20431e;
                    str2 = "getContext(...)";
                    kotlin.jvm.internal.o.f(context14, str2);
                    FinderProfileDrawerUIC finderProfileDrawerUIC2 = (FinderProfileDrawerUIC) uVar.b(context14).e(FinderProfileDrawerUIC.class);
                    if (finderProfileDrawerUIC2 != null) {
                        finderProfileDrawerUIC2.D3(intent3, 0);
                    }
                    al2Var = null;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderProfileUtils", "profile updateData COST: " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", null);
                }
            } else {
                ((l44.a0) bv4.n0.c(l44.a0.class)).b8(holder.f20431e);
            }
            s0Var = holder;
            str2 = "getContext(...)";
            z17 = true;
            fzVar = fzVar3;
            str3 = "finderusername";
            al2Var = null;
        } else {
            z17 = true;
            s0Var = holder;
            str2 = "getContext(...)";
            fzVar = fzVar3;
            str3 = "finderusername";
            al2Var = null;
            j0 j0Var = (j0) bv4.n0.c(j0.class);
            Context context15 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context15, str2);
            j0Var.pe(context15, intent3);
        }
        if (s0Var.f20431e instanceof MMActivity) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, item.getItemId(), item.getFeedObject());
            com.tencent.mm.plugin.finder.convert.w7 w7Var = od.N;
            Context context16 = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context16, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity2 = (MMActivity) context16;
            if (i18 == 2) {
                baseFinderFeed = item;
                z18 = z17;
            } else {
                baseFinderFeed = item;
                z18 = false;
            }
            w7Var.c(mMActivity2, baseFinderFeed, z18);
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put(str3, item.getFeedObject().getUserName());
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        fk2.f3 f3Var3 = (fk2.f3) mVarC2;
        String string8 = jSONObject6.toString();
        kotlin.jvm.internal.o.f(string8, "toString(...)");
        String strR2 = wk5.i0.r(string8, str, ";", false);
        Context context17 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context17, str2);
        jz jzVarF6 = fzVar.f(context17);
        fk2.f3.Ma(f3Var3, 1, "link_avatar_profile", strR2, jzVarF6 != null ? jzVarF6.J3() : al2Var, null, 16, null);
    }
}
