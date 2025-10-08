package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.Scopes;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.autogen.events.OnSearchSearchBoxCtrlInfoChangedEvent;
import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.jx;
import dl.zl;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class p8 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p8 f176326d = new p8();

    public final void A(Context context) {
        oq4.l.h(context, "account", ".security.ui.MySafeDeviceListUI");
    }

    public final void B(Context context) {
        ((com.tencent.mm.plugin.appbrand.app.n2) ((com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class))).aa(context, 16, false);
    }

    public final void C(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageMessageNotificationUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageMessageNotificationUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void D(Context context) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) || !com.tencent.mm.storage.d3.I3(nt0.w1.s()) || ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0) {
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0) {
                Intent intent = new Intent();
                intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsAliasUI");
                intent.putExtra("WizardRootClass", "com.tencent.mm.plugin.setting.ui.setting.SettingsAccountInfoUI");
                intent.addFlags(268435456);
                MMWizardActivity.O6(context, intent);
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsCreateAliasUI");
        intent2.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageModifyAliaseUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageModifyAliaseUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void E(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageMyqrcodeUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageMyqrcodeUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void F(Context context) {
        oq4.l.j(context, "subapp", ".ui.friend.FMessageConversationUI", new Intent(), null);
    }

    public final void G(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI");
        intent.putExtra("key_upload_scene", 4);
        intent.addFlags(268435456);
        MMWizardActivity.O6(context, intent);
    }

    public final void H(Context context) {
        oq4.l.j(context, "setting", ".ui.setting.SettingsAboutCamera", new Intent(), null);
    }

    public final void I(Context context) {
        Intent intent = new Intent();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("labs_browse");
        intent.putStringArrayListExtra("key_exclude_apps", arrayList);
        intent.addFlags(268435456);
        ((el4.q) ((fl4.x) bv4.n0.c(fl4.x.class))).fa(context, intent);
    }

    public final void J(Context context) {
        Intent intent = new Intent();
        intent.putExtra("k_sns_tag_id", 4L);
        intent.putExtra("k_sns_from_settings_about_sns", 1);
        intent.addFlags(268435456);
        intent.setClassName(context, "com.tencent.mm.ui.contact.privacy.SnsTagDetailUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPagePrivacyManageTimeLineBlockListUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPagePrivacyManageTimeLineBlockListUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void K(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        oq4.l.j(context, "setting", ".ui.setting.SettingsSnsPrivacyUI", intent, null);
    }

    public final void L(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        oq4.l.j(context, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
    }

    public final void M(Context context) {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "qqmail");
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void N(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.PreviewHdHeadImg");
        intent.putExtra("need_show_menu_choose", true);
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageSetheadportraitUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageSetheadportraitUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void O(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsActiveTimeUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageSettingsActiveTimeUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageSettingsActiveTimeUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void P(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.shake.ui.ShakePersonalInfoUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageShakeSettingsUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageShakeSettingsUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Q(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(context, intent, true);
    }

    public final void R(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI");
        intent.addFlags(268435456);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageStorageManageUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageStorageManageUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void S(Context context) {
        boolean z16 = (nt0.w1.o() & 32768) == 0;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "goToPageTimelinePublishSuffix, enable = " + z16, null);
        } else {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.addFlags(67108864);
            intent.putExtra("sns_timeline_NeedFirstLoadint", true);
            intent.putExtra("sns_timeline_NeedShowPushlistDialog", true);
            ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).Ba(context, intent);
        }
    }

    public final void T(Context context) {
        boolean z16 = (nt0.w1.o() & 32768) == 0;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "goToPageTimelinePublishSuffix, enable = " + z16, null);
        } else {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.addFlags(67108864);
            intent.putExtra("sns_timeline_NeedFirstLoadint", true);
            intent.putExtra("sns_timeline_NeedShowPulistText", true);
            ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).Ba(context, intent);
        }
    }

    public final void U(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageTimelineSetbackgroundCoverUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageTimelineSetbackgroundCoverUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void V(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.dbbackup.DBRecoveryUI");
        intent.addFlags(268435456);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageToolRecoverSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageToolRecoverSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void W(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageVersionUpdateSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageVersionUpdateSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void X(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsModifyPatSuffixUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToSetPatSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToSetPatSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final boolean Y(String str, boolean z16, Bundle bundle) {
        String str2;
        boolean z17;
        try {
            Context contextB = com.tencent.mm.sdk.platformtools.a3.b();
            kotlin.jvm.internal.o.f(contextB, "getContext(...)");
            Uri uri = Uri.parse(str);
            if (z16) {
                str2 = str != null ? str : "";
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "handlePageUrl pagePath:".concat(str2));
            } else {
                String scheme = uri.getScheme();
                str2 = uri.getHost() + uri.getPath();
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "handlePageUrl scheme:" + scheme + " pagePath:" + str2 + " query:" + uri.getQuery());
            }
            if (wk5.i0.n(str2, "page/wesport", true)) {
                a0(contextB, "gh_43f2581f6fd6");
            } else if (wk5.i0.n(str2, "page/wechatteam", true)) {
                Intent intent = new Intent();
                intent.putExtra("Chat_User", "weixin");
                intent.putExtra("finish_direct", true);
                intent.putExtra("specific_chat_from_scene", 3);
                intent.putExtra("preChatTYPE", 9);
                intent.putExtra("chat_from_scene", 5);
                oq4.l.t(contextB, ".ui.chatting.ChattingUI", intent);
            } else if (wk5.i0.n(str2, "page/masssend", true)) {
                if (nt0.w1.y()) {
                    Z(contextB);
                } else if (nt0.w1.E()) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("finish_direct", true);
                    oq4.l.i(contextB, "masssend", ".ui.MassSendHistoryUI", intent2);
                } else {
                    oq4.l.i(contextB, Scopes.PROFILE, ".ui.ContactInfoUI", new Intent().putExtra("Contact_User", "masssendapp"));
                }
            } else if (wk5.i0.n(str2, "page/groups", true)) {
                Intent intent3 = new Intent();
                intent3.setClassName(contextB, "com.tencent.mm.ui.contact.ChatroomContactUI");
                intent3.addFlags(268435456);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.d(contextB, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextB.startActivity((Intent) arrayList.get(0));
                ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (wk5.i0.n(str2, "page/textsize", true)) {
                Intent intent4 = new Intent();
                intent4.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI");
                intent4.addFlags(268435456);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent4);
                Collections.reverse(arrayList2);
                ie0.a.d(contextB, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextB.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (wk5.i0.n(str2, "page/securitycenter", true)) {
                g(contextB);
            } else if (wk5.i0.n(str2, "page/contactblacklist", true)) {
                e(contextB);
            } else if (wk5.i0.n(str2, "page/EmojiStorev2", true)) {
                Intent intent5 = new Intent();
                intent5.setClassName(contextB, "com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2UI");
                intent5.addFlags(268435456);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent5);
                Collections.reverse(arrayList3);
                ie0.a.d(contextB, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextB.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (wk5.i0.n(str2, "page/Sns", true)) {
                r90.o4 o4Var = new r90.o4(false, false, false, false, 0, null, false, false, null, 511, null);
                Intent intent6 = new Intent();
                intent6.addFlags(268435456);
                o4Var.a(true);
                o4Var.c(false);
                o4Var.d(false);
                o4Var.b(false);
                ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).ya(contextB, intent6, 2, o4Var);
            } else if (wk5.i0.n(str2, "page/SafetyLock", true)) {
                ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletSecuritySetting(contextB, new Intent());
            } else if (wk5.i0.n(str2, "page/TingMusic", true)) {
                vc0 vc0Var = vc0.TingScene_LocalSearchMusicTab;
                Bundle bundle2 = new Bundle();
                bundle2.putInt("key_enter_tab", 1);
                x74.e eVar = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
                eVar.a(vc0Var.getNumber());
                bv4.m mVarC = bv4.n0.c(vj.i9.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                f74.k8 k8Var = (f74.k8) ((vj.i9) mVarC);
                ((f74.u7) k8Var.Ka()).K(true);
                ((f74.u7) k8Var.Ka()).M(false);
                ((f74.u7) k8Var.Ka()).y(contextB, bundle2, vc0Var, eVar, null);
            } else if (wk5.i0.n(str2, "page/TingAudio", true)) {
                vc0 vc0Var2 = vc0.TingScene_LocalSearchAudioTab;
                Bundle bundle3 = new Bundle();
                bundle3.putInt("key_enter_tab", 2);
                x74.e eVar2 = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
                eVar2.a(vc0Var2.getNumber());
                bv4.m mVarC2 = bv4.n0.c(vj.i9.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                f74.k8 k8Var2 = (f74.k8) ((vj.i9) mVarC2);
                ((f74.u7) k8Var2.Ka()).K(true);
                ((f74.u7) k8Var2.Ka()).M(false);
                ((f74.u7) k8Var2.Ka()).y(contextB, bundle3, vc0Var2, eVar2, null);
            } else if (wk5.i0.n(str2, "page/CustomerServiceMsg", true)) {
                Intent intent7 = new Intent();
                intent7.putExtra("Contact_User", "opencustomerservicemsg");
                intent7.putExtra("open_im_kefu_jump_chatting", true);
                intent7.putExtra("open_im_kefu_conversation_list_ui_from_scene", 2);
                intent7.addFlags(67108864);
                oq4.l.t(contextB, ".ui.conversation.OpenImKefuServiceConversationUI", intent7);
            } else if (wk5.i0.n(str2, "page/NearBy", true)) {
                if (com.tencent.mm.sdk.platformtools.i9.DiscoveryNearby.j(contextB)) {
                    oq4.l.h(contextB, "nearby", ".ui.NearbyFriendsUI");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_NEARBY, disable.");
                    Z(contextB);
                }
            } else if (wk5.i0.n(str2, "page/AAPay", true)) {
                Intent intent8 = new Intent();
                intent8.putExtra("enter_scene", 2);
                oq4.l.i(contextB, "aa", ".ui.AAEntranceUI", intent8);
            } else if (wk5.i0.n(str2, "page/TencentNews", true)) {
                com.tencent.mm.sdk.platformtools.d9.a();
                if (ga5.a.f236988a.a()) {
                    Intent intent9 = new Intent();
                    intent9.addFlags(67108864);
                    intent9.putExtra("type", 20);
                    oq4.l.i(contextB, "readerapp", ".ui.ReaderAppUI", intent9);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_TENCENTNEWS, disable.");
                    Z(contextB);
                }
            } else if (wk5.i0.n(str2, "page/SubscribeAccount", true)) {
                if (com.tencent.mm.sdk.platformtools.i9.HomeServiceOa.j(contextB)) {
                    Intent intent10 = new Intent();
                    intent10.putExtra("biz_enter_source", 2);
                    intent10.putExtra("KOpenArticleSceneFromScene", 7);
                    if (((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).ma()) {
                        ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).ga(contextB, intent10);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_SUBSCRIBEACCOUNT, disable.");
                        Z(contextB);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_SUBSCRIBEACCOUNT, disable.");
                    Z(contextB);
                }
            } else if (!wk5.i0.n(str2, "page/CollectQrCode", true)) {
                if (wk5.i0.n(str2, "page/BaseScan", true)) {
                    if (gp.b.g(contextB) || gp.b.v(contextB) || gp.b.e(contextB)) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_PAGE_BASESCAN, disable.");
                    } else {
                        Intent intent11 = new Intent();
                        intent11.putExtra("BaseScanUI_qrcode_right_btn_direct_album", true);
                        intent11.putExtra("key_scan_report_enter_scene", 5);
                        intent11.putExtra("key_config_black_interval", true);
                        intent11.putExtra("key_enable_multi_code", true);
                        intent11.putExtra("key_scan_goods_enable_dynamic_wording", true);
                        intent11.putExtra("key_enable_scan_code_product_merge", true);
                        oq4.l.i(contextB, "scanner", ".ui.BaseScanUI", intent11);
                    }
                } else if (wk5.i0.n(str2, "page/FixTool", true)) {
                    Intent intent12 = new Intent();
                    intent12.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUI");
                    intent12.putExtra("entry_fix_tools", 1);
                    intent12.addFlags(268435456);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intent12);
                    Collections.reverse(arrayList4);
                    ie0.a.d(contextB, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    contextB.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else if (wk5.i0.n(str2, "page/WCPayCollAssist", true)) {
                    a0(contextB, "gh_f0a92aa7146c");
                } else if (wk5.i0.n(str2, "page/WCPay", true)) {
                    a0(contextB, "gh_3dfda90e39d6");
                } else if (wk5.i0.n(str2, "page/wegame", true)) {
                    a0(contextB, "gh_25d9ac85a4bc");
                } else if (wk5.i0.n(str2, "page/ServiceMsg", true)) {
                    a0(contextB, "notifymessage");
                } else if (wk5.i0.n(str2, "page/Recharge", true)) {
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceRechargeUIUseCase(contextB);
                } else if (wk5.i0.n(str2, "page/ZeroMoney", true)) {
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceEntryUseCase(contextB);
                } else if (wk5.i0.n(str2, "page/ZeroMoneyUse", true)) {
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(contextB);
                } else if (wk5.i0.n(str2, "page/Wallet", true)) {
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("walletUseCase", ITransmitKvData.create(), j8.f176155a);
                } else {
                    if (wk5.i0.n(str2, "page/FetchMoney", true)) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceFetchPageUseCase(contextB, null);
                    } else if (wk5.i0.n(str2, "page/BankCard", true)) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("bankCard", ITransmitKvData.create(), k8.f176175a);
                    } else if (wk5.i0.n(str2, "page/HoneyPay", true)) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HoneyPayPayerUseCase", ITransmitKvData.create(), l8.f176203a);
                    } else if (!wk5.i0.n(str2, "page/PayQrCode", true)) {
                        if (wk5.i0.n(str2, "page/darkmode", true)) {
                            f(contextB);
                        } else if (wk5.i0.n(str2, "page/aboutversion", true)) {
                            h(contextB);
                        } else if (wk5.i0.n(str2, "page/globalsearch", true)) {
                            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).da(contextB, ".ui.FTSMainUI", new Intent(), null);
                        } else if (wk5.i0.n(str2, "page/chatlogmigrate", true)) {
                            if (((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).da()) {
                                ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).ma(contextB);
                            } else {
                                Intent intent13 = new Intent();
                                intent13.setClassName(contextB, "com.tencent.mm.plugin.backup.backupmoveui.BackupUI");
                                MMWizardActivity.O6(contextB, intent13);
                            }
                        } else if (wk5.i0.n(str2, "page/chatlog", true)) {
                            Intent className = new Intent().setClassName(contextB, "com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI");
                            kotlin.jvm.internal.o.f(className, "setClassName(...)");
                            className.addFlags(268435456);
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(className);
                            Collections.reverse(arrayList5);
                            ie0.a.d(contextB, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList5.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/chatbackground", true)) {
                            Intent intent14 = new Intent();
                            intent14.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsChattingBackgroundUI");
                            intent14.addFlags(268435456);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(intent14);
                            Collections.reverse(arrayList6);
                            ie0.a.d(contextB, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList6.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/setpat", true)) {
                            X(contextB);
                        } else if (wk5.i0.n(str2, "page/channel/publish", true)) {
                            p(contextB);
                        } else if (wk5.i0.n(str2, "page/tool/recover", true)) {
                            V(contextB);
                        } else if (wk5.i0.n(str2, "page/fileHelper", true)) {
                            x(contextB);
                        } else if (wk5.i0.n(str2, "page/contact/faceToFaceCreateRoom", true)) {
                            u(contextB);
                        } else if (wk5.i0.n(str2, "page/deeplink/groupchat", true)) {
                            r(contextB);
                        } else if (wk5.i0.n(str2, "page/tool/discoverPageManage", true)) {
                            y(contextB);
                        } else if (wk5.i0.n(str2, "page/contacts", true)) {
                            i(contextB);
                        } else if (wk5.i0.n(str2, "page/tool/bindPhoneNumber", true)) {
                            G(contextB);
                        } else if (wk5.i0.n(str2, "page/deeplink/setname", true)) {
                            s(contextB);
                        } else if (wk5.i0.n(str2, "page/versionUpdate", true) || wk5.i0.n(str2, "page/aboutWeChat", true)) {
                            W(contextB);
                        } else if (wk5.i0.n(str2, "page/brandService", true)) {
                            n(contextB);
                        } else if (wk5.i0.n(str2, "page/timeline/publish", true)) {
                            S(contextB);
                        } else if (wk5.i0.n(str2, "page/contact/tagList", true)) {
                            q(contextB);
                        } else if (wk5.i0.n(str2, "page/contact/addFriend", true)) {
                            k(contextB);
                        } else if (wk5.i0.n(str2, "page/channel/auth", true)) {
                            o(contextB);
                        } else if (wk5.i0.n(str2, "page/favorites", true)) {
                            w(contextB);
                        } else if (wk5.i0.n(str2, "page/Favorites/NewWeNote", true)) {
                            v(contextB);
                        } else if (wk5.i0.n(str2, "page/modifyAliase", true)) {
                            D(contextB);
                        } else if (wk5.i0.n(str2, "page/setHeadPortrait", true)) {
                            N(contextB);
                        } else if (wk5.i0.n(str2, "page/storageManage", true)) {
                            R(contextB);
                        } else if (wk5.i0.n(str2, "page/newFriends", true)) {
                            F(contextB);
                        } else if (wk5.i0.n(str2, "page/settingsActiveTimeUI", true)) {
                            O(contextB);
                        } else if (wk5.i0.n(str2, "page/privacyManage", true)) {
                            L(contextB);
                        } else if (wk5.i0.n(str2, "page/privacyManage/timeline", true)) {
                            K(contextB);
                        } else if (wk5.i0.n(str2, "page/privacyManage/timeline/blackList", true)) {
                            J(contextB);
                        } else if (wk5.i0.n(str2, "page/deeplink/settings", true)) {
                            t(contextB);
                        } else if (wk5.i0.n(str2, "page/setting/photosVideosFilesCalls", true)) {
                            H(contextB);
                        } else if (wk5.i0.n(str2, "page/messageNotification", true)) {
                            C(contextB);
                        } else if (wk5.i0.n(str2, "page/bindPhoneInfo", true)) {
                            m(contextB);
                        } else if (wk5.i0.n(str2, "page/timeline/publishText", true)) {
                            T(contextB);
                        } else if (wk5.i0.n(str2, "page/loginDeviceManage", true)) {
                            A(contextB);
                        } else if (wk5.i0.n(str2, "page/bindQQ", true)) {
                            l(contextB);
                        } else if (wk5.i0.n(str2, "page/shake", true)) {
                            Q(contextB);
                        } else if (wk5.i0.n(str2, "page/shake/setting", true)) {
                            P(contextB);
                        } else if (wk5.i0.n(str2, "page/miniProgram", true)) {
                            ShouldShowAppBrandEntranceInFindMoreEvent shouldShowAppBrandEntranceInFindMoreEvent = new ShouldShowAppBrandEntranceInFindMoreEvent();
                            shouldShowAppBrandEntranceInFindMoreEvent.f52121g.f213712a = true;
                            shouldShowAppBrandEntranceInFindMoreEvent.e();
                            boolean z18 = shouldShowAppBrandEntranceInFindMoreEvent.f52122h.f213787a;
                            boolean z19 = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "shouldShowMiniProgram %s, isTeenModeAndNotAccessRight:%s", Boolean.valueOf(z18), Boolean.valueOf(z19));
                            if (z18 && !z19) {
                                if ((nt0.w1.k() & 16777216) == 0) {
                                    B(contextB);
                                } else {
                                    y(contextB);
                                }
                            }
                        } else if (wk5.i0.n(str2, "page/qqMailReminder", true)) {
                            M(contextB);
                        } else if (wk5.i0.n(str2, "page/plugin", true)) {
                            I(contextB);
                        } else if (wk5.i0.n(str2, "page/MyQRCode", true)) {
                            E(contextB);
                        } else if (wk5.i0.n(str2, "page/TopStories", true)) {
                            boolean z26 = (nt0.w1.k() & 67108864) == 0;
                            Object objK = rg0.j1.u().d().k(274436);
                            kotlin.jvm.internal.o.e(objK, "null cannot be cast to non-null type kotlin.String");
                            if (cv0.c.f((String) objK)) {
                                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "european user");
                                z26 = false;
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "isInExperiment %s ,openLook %s, isTeenMode:%s", Boolean.valueOf(z17), Boolean.valueOf(z26), Boolean.valueOf(zIsTeenMode));
                            if (z17 && z26 && !zIsTeenMode) {
                                j(contextB);
                            } else {
                                y(contextB);
                            }
                        } else if (wk5.i0.n(str2, "page/language", true)) {
                            z(contextB);
                        } else if (wk5.i0.n(str2, "page/timeline/setBackgroundCover", true)) {
                            U(contextB);
                        } else if (wk5.i0.n(str2, "page/wxpaysetting", true)) {
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("paySettingsUseCase", ITransmitKvData.create(), m8.f176235a);
                        } else if (wk5.i0.n(str2, "page/channel", true)) {
                            if (contextB instanceof Activity) {
                                Bundle bundle4 = new Bundle();
                                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                                bundle4.putString("realname_verify_process_jump_activity", a20.f118939a.b0() ? ".ui.FinderHomeAffinityUI" : ".ui.FinderHomeUI");
                                bundle4.putString("realname_verify_process_jump_plugin", "finder");
                                ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).fa((Activity) contextB, bundle4);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "context is no activity.");
                                Intent intent15 = new Intent();
                                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                                intent15.setClassName(contextB, a20.f118939a.b0() ? "com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI" : "com.tencent.mm.plugin.finder.ui.FinderHomeUI");
                                intent15.addFlags(268435456);
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(intent15);
                                Collections.reverse(arrayList7);
                                ie0.a.d(contextB, arrayList7.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                contextB.startActivity((Intent) arrayList7.get(0));
                                ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            }
                        } else if (wk5.i0.n(str2, "page/RegByMobileSetPwdUI", true)) {
                            Intent intent16 = new Intent();
                            intent16.setClassName(contextB, "com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI");
                            intent16.addFlags(268435456);
                            intent16.putExtra("kintent_hint", contextB.getResources().getString(R.string.itc));
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(intent16);
                            Collections.reverse(arrayList8);
                            ie0.a.d(contextB, arrayList8.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList8.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/ContactMgrOnlyChatUI", true)) {
                            Intent intent17 = new Intent();
                            intent17.setClassName(contextB, "com.tencent.mm.ui.contact.privacy.ContactMgrOnlyChatUI");
                            intent17.addFlags(268435456);
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(intent17);
                            Collections.reverse(arrayList9);
                            ie0.a.d(contextB, arrayList9.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList9.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/CardHomePageV3UI", true)) {
                            Intent intent18 = new Intent();
                            intent18.setClassName(contextB, "com.tencent.mm.plugin.card.ui.v3.CardHomePageV3UI");
                            intent18.addFlags(268435456);
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.add(intent18);
                            Collections.reverse(arrayList10);
                            ie0.a.d(contextB, arrayList10.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList10.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/SettingsPersonalMoreUI", true)) {
                            Intent intent19 = new Intent();
                            intent19.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalMoreUI");
                            intent19.addFlags(268435456);
                            ArrayList arrayList11 = new ArrayList();
                            arrayList11.add(intent19);
                            Collections.reverse(arrayList11);
                            ie0.a.d(contextB, arrayList11.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList11.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/systemCapabilityAuthorization", true)) {
                            Intent intent20 = new Intent();
                            intent20.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsSystemPermissionUI");
                            intent20.addFlags(268435456);
                            ArrayList arrayList12 = new ArrayList();
                            arrayList12.add(intent20);
                            Collections.reverse(arrayList12);
                            ie0.a.d(contextB, arrayList12.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList12.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/jumpSystemSetting", true)) {
                            Intent intent21 = new Intent();
                            intent21.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent21.setData(Uri.parse("package:" + contextB.getPackageName()));
                            intent21.addFlags(268435456);
                            ArrayList arrayList13 = new ArrayList();
                            arrayList13.add(intent21);
                            Collections.reverse(arrayList13);
                            ie0.a.d(contextB, arrayList13.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList13.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/BrandServiceIndexUI", true)) {
                            Intent intent22 = new Intent();
                            intent22.setClassName(contextB, "com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI");
                            intent22.addFlags(268435456);
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(intent22);
                            Collections.reverse(arrayList14);
                            ie0.a.d(contextB, arrayList14.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList14.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/TextStatusDoWhatActivity", true)) {
                            Intent intent23 = new Intent();
                            intent23.setClassName(contextB, "com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity");
                            intent23.addFlags(268435456);
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(intent23);
                            Collections.reverse(arrayList15);
                            ie0.a.d(contextB, arrayList15.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList15.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/RingtoneSettingsUI", true)) {
                            Intent intent24 = new Intent();
                            intent24.setClassName(contextB, "com.tencent.mm.plugin.ringtone.ui.RingtoneSettingsUI");
                            intent24.putExtra("ringtone_channel", 5);
                            intent24.addFlags(268435456);
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(intent24);
                            Collections.reverse(arrayList16);
                            ie0.a.d(contextB, arrayList16.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList16.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/SettingsMessageNotificationUI", true)) {
                            Intent intent25 = new Intent();
                            intent25.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsMessageNotificationUI");
                            intent25.addFlags(268435456);
                            ArrayList arrayList17 = new ArrayList();
                            arrayList17.add(intent25);
                            Collections.reverse(arrayList17);
                            ie0.a.d(contextB, arrayList17.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            contextB.startActivity((Intent) arrayList17.get(0));
                            ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else if (wk5.i0.n(str2, "page/SettingsCareModeIntro", true)) {
                            com.tencent.mm.sdk.platformtools.d9.a();
                            if (ga5.a.f236988a.a()) {
                                Intent intent26 = new Intent();
                                intent26.setClassName(contextB, "com.tencent.mm.plugin.setting.ui.setting.SettingsCareModeIntro");
                                intent26.addFlags(268435456);
                                ArrayList arrayList18 = new ArrayList();
                                arrayList18.add(intent26);
                                Collections.reverse(arrayList18);
                                ie0.a.d(contextB, arrayList18.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                contextB.startActivity((Intent) arrayList18.get(0));
                                ie0.a.f(contextB, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "handlePageUrl", "(Ljava/lang/String;ZLandroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "PAGE_SETTINGSCAREMODEINTRO, disable.");
                                Z(contextB);
                            }
                        } else if (wk5.i0.n(str2, "page/setting/friendPrivate/friendingMeMethods", true)) {
                            Intent intent27 = new Intent();
                            intent27.addFlags(268435456);
                            oq4.l.i(contextB, "setting", ".ui.setting.SettingsAddMeUI", intent27);
                        } else {
                            if (!wk5.i0.n(str2, "page/chatbot", true)) {
                                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "handlePageUrl not exist path");
                                return false;
                            }
                            String string = bundle != null ? bundle.getString(gl.d4.COL_USERNAME) : null;
                            if (string != null) {
                                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.JsApiOpenWeiXinPage", "[+] openWeiXinPage handled. username:".concat(string));
                                Context contextN = com.tencent.mm.app.x.INSTANCE.n();
                                Context context = contextN == null ? contextB : contextN;
                                bw.m1 m1Var = (bw.m1) bv4.n0.c(bw.m1.class);
                                String strA = com.tencent.mm.ui.n2.a(string);
                                ((bw.d0) m1Var).Fa(context, string, 5, strA, new n8(strA, m1Var, context, string));
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.JsApiOpenWeiXinPage", "[-] openWeiXinPage tries to open chatbot without target username.");
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenWeiXinPage", th6, "handlePageErr!!", new Object[0]);
            return false;
        }
    }

    public final void Z(Context context) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getString(R.string.f48485hf3));
        r1Var.m(R.string.f46425vi);
        r1Var.l(o8.f176290a);
        r1Var.o();
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "OpenWeiXinPage:" + msg.f247333a, null);
        Map params = msg.f247333a;
        kotlin.jvm.internal.o.f(params, "params");
        oh5.l[] lVarArr = (oh5.l[]) ph5.e1.t(params).toArray(new oh5.l[0]);
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, c4.f.a((oh5.l[]) Arrays.copyOf(lVarArr, lVarArr.length)), h8.class, new i8(env, msg));
        return true;
    }

    public final boolean a0(Context context, String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        boolean z16 = false;
        if (d3VarN != null && d3VarN.u2()) {
            z16 = true;
        }
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", true);
            intent.putExtra("chat_from_scene", 5);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 396;
    }

    @Override // gj4.q2
    public String c() {
        return "openWeiXinPage";
    }

    public final void e(Context context) {
        nt0.e7 e7VarA = nt0.f7.a(context.getString(R.string.fsb));
        Intent intent = new Intent();
        intent.putExtra("filter_type", e7VarA.a());
        intent.putExtra("titile", context.getString(R.string.ix6));
        intent.putExtra("list_attr", 32768);
        intent.addFlags(268435456);
        intent.setClassName(context, "com.tencent.mm.ui.contact.SelectSpecialContactUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goBlackList", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goBlackList", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void f(Context context) {
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_red_dot", false);
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingDarkMode");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goDarkMode", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goDarkMode", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void g(Context context) {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("WeChatSafeCenterUrl");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "safe center url %s", strD);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            strD = context.getString(R.string.l8n) + com.tencent.mm.sdk.platformtools.k2.d();
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strD);
        intent.putExtra("showShare", true);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public final void h(Context context) {
        int iH = rg0.j1.b().h();
        Object objL = rg0.j1.u().d().l(12304, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Int");
        String string = context.getString(R.string.iz_, Integer.valueOf(iH), Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.q1((Integer) objL)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (wk5.n0.K(string)) {
            return;
        }
        rg0.j1.u().d().w(12304, 0);
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.iz9));
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void i(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 1);
        oq4.l.u(context, "com.tencent.mm.ui.LauncherUI", intent, null);
    }

    public final void j(Context context) {
        if (!com.tencent.mm.plugin.websearch.o1.g(1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWeiXinPage", "fts h5 template not avail", null);
            return;
        }
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
        String strOptString = mh4.i2.d("discoverRecommendEntry").optString("wording");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWeiXinPage", "empty query", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "look one look clikced", null);
        ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).getClass();
        wu0.g gVar = o94.u.f317452a;
        o94.u.u(context, 20, new Bundle(), "", new HashMap());
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ga("labs_browse");
        OnSearchSearchBoxCtrlInfoChangedEvent onSearchSearchBoxCtrlInfoChangedEvent = new OnSearchSearchBoxCtrlInfoChangedEvent();
        onSearchSearchBoxCtrlInfoChangedEvent.f51928g.f212429a = 0;
        onSearchSearchBoxCtrlInfoChangedEvent.e();
        mh4.e3.a(20, strOptString);
        mh4.e3.f(20, 0);
        ((wa0.u) ((xa0.z) bv4.n0.c(xa0.z.class))).getClass();
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().I();
    }

    public final void k(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageAddMoreFriendsUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageAddMoreFriendsUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void l(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.account.bind.ui.BindQQUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageBindQQUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageBindQQUIUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void m(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageBindphoneInfoUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageBindphoneInfoUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void n(Context context) {
        boolean zSa = ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).sa();
        if (!zSa) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeiXinPage", "goToPageBrandServiceSuffix, enable = " + zSa, null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("biz_enter_source", 2);
            intent.putExtra("KOpenArticleSceneFromScene", 7);
            ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).ma(context, intent);
        }
    }

    public final void o(Context context) {
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = "gh_4ee148a6ecaa@app";
        jxVar.f213343h = "wxdfda2588e999a42d";
        jxVar.f213337b = "pages/index/index.html";
        jxVar.f213339d = 1201;
        startAppBrandUIFromOuterEvent.e();
    }

    public final void p(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.finder.ui.FinderSelfUI");
        intent.addFlags(268435456);
        intent.putExtra("key_need_done_post_action", true);
        intent.putExtra("key_from_search_post", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageChannelPublishSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageChannelPublishSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void q(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.label.ui.ContactLabelManagerUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageContactTaglistSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageContactTaglistSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void r(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.contact.SelectContactUI");
        je.a.a(intent);
        intent.putExtra("titile", context.getString(R.string.f45900fw));
        intent.putExtra("list_type", 0);
        intent.addFlags(268435456);
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193828d, 256, 512));
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 7);
        intent.putExtra("menu_mode", 2);
        intent.putExtra("create_group_recommend", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageCreateroomSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageCreateroomSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void s(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsModifyNameUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageDeeplinkSetnameSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageDeeplinkSetnameSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void t(Context context) {
        oq4.l.j(context, "setting", ".ui.setting.SettingsUI", new Intent(), null);
    }

    public final void u(Context context) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11140, 0);
        oq4.l.h(context, "pwdgroup", ".ui.FacingCreateChatRoomAllInOneUI");
    }

    public final void v(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.field_localId = jCurrentTimeMillis;
        zlVar.f214752d = context;
        zlVar.f214749a = 9;
        notifyWNNoteOperationEvent.e();
    }

    public final void w(Context context) throws ClassNotFoundException {
        zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
        Intent intent = new Intent();
        ((yz.q) uVar).getClass();
        vz1.o1.C0(context, ".ui.FavoriteIndexUI", intent, null);
    }

    public final void x(Context context) {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "filehelper");
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 23);
        intent.addFlags(268435456);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka("filehelper", 10L);
    }

    public final void y(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI");
        intent.addFlags(268435456);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageFinderManagerSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageFinderManagerSuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void z(Context context) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsLanguageUI");
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageLanguageUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenWeiXinPage", "goToPageLanguageUISuffix", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
