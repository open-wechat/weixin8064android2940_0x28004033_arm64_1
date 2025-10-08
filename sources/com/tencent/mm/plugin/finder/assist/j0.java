package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderEnterMentionListStruct;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.finder.activity.FinderActivityProfileUI;
import com.tencent.mm.plugin.finder.activity.music.ui.FinderMusicTopicUI;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.finder.activity.poi.ui.FinderNewPoiUI;
import com.tencent.mm.plugin.finder.activity.topic.ui.FinderNewTopicUI;
import com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC;
import com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC;
import com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailUI;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineUI;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.model.FinderParcelTopicInfo;
import com.tencent.mm.plugin.finder.feed.ui.BizProfileTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderAccountManagent;
import com.tencent.mm.plugin.finder.feed.ui.FinderAlbumTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderAtTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderFavTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelatedTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderFloatBallDetailUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderFriendLikeTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderGalleryTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderGalleryUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderInteractionSearchUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLongFeedDetailUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderNewManagementUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPaidCollectionUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPlayListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiManageUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPostPreviewUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileLongFeedTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileTimeLineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPurchaseUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderRealnameVerifyRouteUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderRelatedTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderSettingGameRankUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderSharePostUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTeenModeTipsUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTemplateCollectionUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderWxProfileShowUI;
import com.tencent.mm.plugin.finder.feed.ui.SelectLocalFileRouterUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberBanUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageCgiSource;
import com.tencent.mm.plugin.finder.search.FinderContactSearchIncludeFollowUI;
import com.tencent.mm.plugin.finder.search.FinderContactSearchUI;
import com.tencent.mm.plugin.finder.search.FinderFeedSearchUI;
import com.tencent.mm.plugin.finder.search.FinderMixSearchUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.plugin.finder.ui.FinderBlockListSearchUI;
import com.tencent.mm.plugin.finder.ui.FinderBlockListUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationTempUI;
import com.tencent.mm.plugin.finder.ui.FinderConversationUI;
import com.tencent.mm.plugin.finder.ui.FinderCreateContactUI;
import com.tencent.mm.plugin.finder.ui.FinderEditTextUI;
import com.tencent.mm.plugin.finder.ui.FinderFansListUI;
import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import com.tencent.mm.plugin.finder.ui.FinderFinderSysMsgUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderImagePreviewUI;
import com.tencent.mm.plugin.finder.ui.FinderImmersiveFeedUI;
import com.tencent.mm.plugin.finder.ui.FinderLikedFeedUI;
import com.tencent.mm.plugin.finder.ui.FinderMediaPreviewUI;
import com.tencent.mm.plugin.finder.ui.FinderMemberQAPostUI;
import com.tencent.mm.plugin.finder.ui.FinderModifyNameUI;
import com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderMultiTaskRouterUI;
import com.tencent.mm.plugin.finder.ui.FinderPostAtUI;
import com.tencent.mm.plugin.finder.ui.FinderSelfUI;
import com.tencent.mm.plugin.finder.ui.FinderSettingInfoUI;
import com.tencent.mm.plugin.finder.ui.FinderSettingMsgUI;
import com.tencent.mm.plugin.finder.ui.FinderSettingProtectUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.FinderUnOpenUI;
import com.tencent.mm.plugin.finder.ui.FinderWxMsgUI;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderAtHalfScreenDialogFragment;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mv.ui.MusicMvMainUI;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIDetailUseFlutter;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import dz0.na;
import dz0.pa;
import dz0.qa;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ia;
import pp2.t9;
import wq4.ag2;
import wq4.al2;
import wq4.bf2;
import wq4.eu0;
import wq4.f14;
import wq4.ft0;
import wq4.gv0;
import wq4.jp1;
import wq4.kr2;
import wq4.kw5;
import wq4.o04;
import wq4.ox0;
import wq4.qr1;
import wq4.s04;
import wq4.ss0;
import wq4.tb2;
import wq4.th1;
import wq4.vr2;
import wq4.wh4;
import wq4.ws0;
import wq4.ws3;
import wq4.yw3;

@cv4.b
/* loaded from: classes2.dex */
public final class j0 extends bv4.w implements na {
    public static /* synthetic */ com.tencent.mm.plugin.finder.view.w2 Gh(j0 j0Var, Context context, String str, Intent intent, int i16, di5.l lVar, int i17, Object obj) {
        return j0Var.Dh(context, str, (i17 & 4) != 0 ? null : intent, i16, (i17 & 16) != 0 ? null : lVar);
    }

    public static void Oe(j0 j0Var, Context context, Intent intent, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            intent = null;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderTeenModeTipsUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderTeenModeTipsUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderTeenModeTipsUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void Qd(j0 j0Var, Context context, Intent intent, Integer num, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            intent = null;
        }
        if ((i16 & 4) != 0) {
            num = 0;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.putExtra("KEY_SOURCE", num);
        intent.setClass(context, FinderNewManagementUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNewManagementUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNewManagementUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void Ta(j0 j0Var, Context context, Intent intent, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            intent = null;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderBlockListUI.class);
        intent.putExtra("BLOCK_LIST_TYPE", i16);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderBlockListUi", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderBlockListUi", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void Xe(j0 j0Var, Context context, Intent intent, boolean z16, boolean z17, int i16, Object obj) {
        Intent intent2 = (i16 & 2) != 0 ? null : intent;
        boolean z18 = (i16 & 4) != 0 ? false : z16;
        boolean z19 = (i16 & 8) != 0 ? false : z17;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ef()) {
            j0Var.Lh(context, intent2, z18, z19);
            return;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        b0 b0Var = new b0(j0Var, context, intent2, z18, z19);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 34359738368L, null, b0Var, 3);
    }

    public static final boolean aa(j0 j0Var, Context context, int i16, int i17, String str) {
        j0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.e("Finder.ActivityRouter", "checkShowCgiErrorAlter: errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        if (i16 == 0 && i17 == 0) {
            return false;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = str;
        aVar.A = true;
        aVar.f198338v = c05.b.a(context).getString(R.string.x1);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return true;
    }

    public static void eh(j0 j0Var, Context context, jx categoryItem, vc0 enterScene, boolean z16, boolean z17, int i16, Object obj) {
        Intent intent;
        boolean z18 = (i16 & 8) != 0 ? true : z16;
        boolean z19 = (i16 & 16) != 0 ? false : z17;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(categoryItem, "categoryItem");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        vc0 vc0VarB = h70.f119756a.b(context, enterScene);
        boolean zI = x74.l.f421331a.i(context);
        String stringExtra = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("finder_username");
        }
        x74.e eVar = new x74.e(null, 0, vc0VarB.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        x74.f fVar = eVar.f421313s;
        fVar.f421320c = zI;
        if (stringExtra != null) {
            fVar.f421321d.put("finderusername", stringExtra);
        }
        eVar.f421315u = z19;
        vj.h9.e(((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka(), context, categoryItem, vc0VarB, eVar, null, 16, null);
        if (z18) {
            fk2.h0.f230346a.a(context, "TingCategory");
        }
    }

    public static void ge(j0 j0Var, Context context, Intent intent, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            intent = null;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClassName(context, "com.tencent.mm.ui.contact.privacy.FinderBlockListUI");
        intent.putExtra("BLOCK_LIST_TYPE", i16);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPrivacyBlockListNewUi", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPrivacyBlockListNewUi", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void lb(j0 j0Var, Context context, Intent intent, int i16, Object obj) throws JSONException {
        if ((i16 & 2) != 0) {
            intent = null;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_TALKER_TYPE", 1);
        intent.putExtra("KEY_TALKER_SCENE", 2);
        intent.putExtra("KEY_FINDER_PROCESS_ID", 3);
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        jz.f126821y1.c(context, intent);
        intent.setClass(context, FinderConversationUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderConversationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderConversationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void og(j0 j0Var, Context context, Intent intent, boolean z16, int i16, Object obj) throws JSONException {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (j0Var.Ch(context, intent)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        if (!z16) {
            intent.putExtra("key_to_comment_scene", 138);
            jz.f126821y1.c(context, intent);
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMusicTopicUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicTopicUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicTopicUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void rd(j0 j0Var, Activity context, Intent intent, o04 localContent, bf2 bf2Var, boolean z16, boolean z17, int i16, Object obj) {
        bf2 bf2Var2 = (i16 & 8) != 0 ? null : bf2Var;
        boolean z18 = (i16 & 16) != 0 ? false : z16;
        boolean z19 = (i16 & 32) != 0 ? false : z17;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(localContent, "localContent");
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.setClass(context, FinderMediaPreviewUI.class);
        intent2.putExtra("media_list_", localContent.toByteArray());
        intent2.putExtra("media_list_count", localContent.getList(0).size());
        intent2.putExtra("ref_feed_info", bf2Var2 != null ? bf2Var2.toByteArray() : null);
        intent2.putExtra("long_video_preview", z18);
        intent2.putExtra("KEY_SHOW_SEEK_BAR", z19);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMediaPreviewUI", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;Lcom/tencent/mm/protocal/protobuf/FinderObjectRefInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMediaPreviewUI", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;Lcom/tencent/mm/protocal/protobuf/FinderObjectRefInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ad(Context context, Intent intent, String authorFinderUsername, String finderMemberTicket, int i16, int i17, String str, Integer num, Integer num2, Integer num3, int i18) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        kotlin.jvm.internal.o.g(finderMemberTicket, "finderMemberTicket");
        if (Ch(context, intent)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        zh(context, intent);
        intent.putExtra("key_author_finder_name", authorFinderUsername);
        intent.putExtra("key_finder_member_ticket", finderMemberTicket);
        intent.putExtra("key_finder_member_visitor_status", i16);
        intent.putExtra("key_finder_member_feed_type", i17);
        intent.putExtra("key_member_title", str);
        intent.putExtra("key_member_price", num);
        intent.putExtra("key_member_subscribe_price", num2);
        intent.putExtra("key_remain_feed_count", num3);
        intent.putExtra("key_member_preview_mode", i18);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberTimelineUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Af(Context context, Intent i16, String authorFinderUsername, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(i16, "i");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        i16.putExtra("key_author_finder_name", authorFinderUsername);
        i16.putExtra("key_member_qa_type", i17);
        Intent intent = !(context instanceof Activity) ? i16 : null;
        if (intent != null) {
            intent.addFlags(268435456);
        }
        i16.setClass(context, FinderMemberQAPostUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(i16);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostQAUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostQAUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ah(Intent intent, Intent curIntent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(curIntent, "curIntent");
        ah0.v.g(intent, curIntent, "KEY_POST_ENTERSCENE", 0);
        ah0.v.g(intent, curIntent, "key_finder_post_from", -1);
        ah0.v.g(intent, curIntent, "key_ref_comment_scene", 0);
        ah0.v.g(intent, curIntent, "KEY_FINDER_TARGET_TEMPLATE_TYPE", 0);
        ah0.v.k(intent, curIntent, "KEY_FINDER_USERNAME_SELF");
        ah0.v.k(intent, curIntent, "key_context_id");
        ah0.v.k(intent, curIntent, "key_jump_id");
        ah0.v.k(intent, curIntent, "key_click_tab_context_id");
        ah0.v.k(intent, curIntent, "vst_id");
        ah0.v.k(intent, curIntent, "post_entry_type");
        ah0.v.k(intent, curIntent, "CLIENT_KV_REPORTINFO");
        ah0.v.k(intent, curIntent, "KEY_FINDER_POST_TOPIC_WORD");
        ah0.v.k(intent, curIntent, "KEY_FINDER_ACTION_BAR_TITLE");
        ah0.v.k(intent, curIntent, "KEY_FINDER_TARGET_TEMPLATE_ID");
        ah0.v.d(intent, curIntent, "KEY_POST_DIRECTLY_FROM_SNS", false);
        ah0.v.d(intent, curIntent, "key_finder_sns_post_within_30s", false);
        ah0.v.d(intent, curIntent, "key_post_has_show_safe_dialog", false);
        ah0.v.d(intent, curIntent, "KEY_FINDER_MEMBER_VIDEO", false);
        ah0.v.d(intent, curIntent, "key_finder_post_can_switch_account", false);
        ah0.v.d(intent, curIntent, "KEY_FINDER_NEED_POST_TO_COMMENT", false);
        ah0.v.d(intent, curIntent, "KEY_FINDER_POST_IS_HIGHLIGHT_TOPIC", false);
        ah0.v.d(intent, curIntent, "KEY_SYNC_POST_LOADING", false);
        intent.putExtra("key_ref_feed_id", Long.valueOf(curIntent.getLongExtra("key_ref_feed_id", 0L)));
        boolean booleanExtra = curIntent.getBooleanExtra("KEY_POST_WARM_GOODS_SELECT_MEDIA", false);
        intent.putExtra("KEY_POST_WARM_GOODS_SELECT_MEDIA", booleanExtra);
        if (booleanExtra) {
            intent.putExtra("JUMP_INFO", curIntent.getByteArrayExtra("JUMP_INFO"));
        }
    }

    public void Ba(Context context, String fromUsername, th1 toUser, int i16, int i17, di5.a aVar) {
        String username;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (toUser.getBoolean(10)) {
            tw4.u7.makeText(context, R.string.enz, 0).show();
            return;
        }
        FinderContact finderContact = (FinderContact) toUser.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        String str = username;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterChattingUIFromLive] fromUsername=" + fromUsername + " toUsername=" + str + " scene=" + i16, null);
        com.tencent.mm.protobuf.g gVar = g32.c4.f235392t;
        g32.c4.f235392t = toUser.getByteString(9);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
        l lVar = new l(str, this, context, aVar, fromUsername, i17);
        if (!(str.length() == 0)) {
            com.tencent.mm.plugin.finder.service.m4.d(m4Var, context, i16, str, null, 0L, 0L, false, null, null, null, null, null, null, false, false, false, false, false, null, new com.tencent.mm.plugin.finder.service.i4(lVar), 524280, null);
            return;
        }
        lVar.a("", false, 0, 0, "");
        com.tencent.mm.sdk.platformtools.m2.e("Finder.SessionInfoService", "[getSessionId] username=" + str + " is invalid, just return.", null);
    }

    public final void Bf(Context context, Intent intent, int i16, int i17, String str, Integer num, Integer num2) {
        Activity activityYa;
        Context context2 = ((context instanceof Activity) || (activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya()) == null) ? context : activityYa;
        if (num != null && num.intValue() == 2) {
            mf(context2, intent, str, 2, num2 != null ? num2.intValue() : 0);
            return;
        }
        if (num2 != null && num2.intValue() == 0) {
            if (i16 != 0 && i17 != 0) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(i16, i17, 206, intent);
            }
            zf(context2, intent, str);
            return;
        }
        if (i16 != 0 && i17 != 0) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(i16, i17, 204, intent);
        }
        gf(context2, intent, str);
    }

    public void Ca(Context context, int i16, qr1 toUser, String lotteryId, long j16, al2 al2Var, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        if (toUser.getBoolean(5)) {
            tw4.u7.makeText(context, R.string.enz, 0).show();
            return;
        }
        String string = toUser.getString(0);
        if (string == null) {
            string = "";
        }
        String str = string;
        int i17 = z16 ? 1 : 7;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
        n nVar = new n(this, context, al2Var, i16);
        if (!(str.length() == 0)) {
            com.tencent.mm.plugin.finder.service.m4.d(m4Var, context, i16, str, null, j16, 0L, true, lotteryId, null, Integer.valueOf(i17), null, null, null, false, false, false, false, false, null, new com.tencent.mm.plugin.finder.service.d4(nVar), 523560, null);
            return;
        }
        nVar.a("", false, 0, 0, "");
        com.tencent.mm.sdk.platformtools.m2.e("Finder.SessionInfoService", "[getSessionId] username=" + str + " is invalid, just return.", null);
    }

    public final void Cd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderSettingMsgUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMessageSettingUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMessageSettingUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ce(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_FINDER_PROCESS_ID", 1);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderSelfUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSelfUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSelfUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final boolean Ch(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            return false;
        }
        ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
        Object stringExtra = intent != null ? intent.getStringExtra("key_finder_teen_mode_scene") : null;
        if (stringExtra == null) {
            stringExtra = 5;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20912, 3, stringExtra, "", "");
        return true;
    }

    public final void Db(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderEditTextUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderEditTextUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderEditTextUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Dg(MMActivity activity, Intent intent, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!z16) {
            if (intent == null) {
                intent = new Intent();
            }
            intent.setClass(activity, FinderPostAtUI.class);
            activity.startActivityForResult(intent, i16);
            return;
        }
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = activity;
        cVar.d(intent);
        cVar.b(FinderAtHalfScreenDialogFragment.class);
        cVar.a("com.tencent.mm.plugin.finder.ui.FinderPostAtUI");
        cVar.g(i16);
    }

    public final com.tencent.mm.plugin.finder.view.w2 Dh(Context context, String str, Intent intent, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "jump to wx profile %s", str);
        Intent intent2 = new Intent();
        if (intent != null) {
            intent2.putExtras(intent);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            intent2.putExtra("Username", str);
        }
        return xl.f125343a.f(context, intent2, i16, lVar);
    }

    public final void Ed(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        xp2.d dVar = xp2.d.f425846a;
        if (dVar.b(oa.a.SEARCH) != 0) {
            tw4.e1.x(context, dVar.c(oa.a.SEARCH), "", context.getString(R.string.l_e), null);
            return;
        }
        ql3.f.INSTANCE.idkeyStat(1265L, 0L, 1L, false);
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderMixSearchUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMixSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMixSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    public final void Eh(Context context, String feedUserName, sf2.y0 item, String str, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedUserName, "feedUserName");
        kotlin.jvm.internal.o.g(item, "item");
        Intent intent = new Intent();
        if (com.tencent.mm.sdk.platformtools.x8.K0(feedUserName) || !kotlin.jvm.internal.o.b(feedUserName, np2.c.e(context))) {
            intent.putExtra("Action", 2);
            intent.putExtra("IsPoster", false);
            i17 = 5;
        } else {
            intent.putExtra("IsPoster", true);
            intent.putExtra("Action", 1);
            intent.putExtra("feedUser", feedUserName);
            i17 = 3;
        }
        int i18 = i17;
        intent.putExtra("Avatar", item.f355659d.R0());
        intent.putExtra("Nickname", item.f355661f);
        intent.putExtra("CommentId", item.f355659d.y0());
        intent.putExtra("FeedId", item.f355659d.field_feedId);
        intent.putExtra("memberProviderUsername", str);
        intent.putExtra("PreviewScene", i16);
        intent.putExtra("FeedNonceId", item.f355659d.field_objectNonceId);
        intent.putExtra("V5UserName", item.f355659d.e1());
        if (item.f355659d.D0().getMsgInfo() != null) {
            eu0 msgInfo = item.f355659d.D0().getMsgInfo();
            intent.putExtra("ContactMsgInfo", msgInfo != null ? msgInfo.toByteArray() : null);
        }
        Gh(this, context, item.f355659d.e1(), intent, i18, null, 16, null);
        item.f355659d.D0();
        if (item.f355659d.D0().getMsgInfo() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "msgInfo is null ,feedId:" + item.f355659d.field_feedId + ",comentId:" + item.f355659d.y0(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Fa(android.content.Context r27, java.lang.String r28, int r29, android.content.Intent r30, java.lang.Integer r31, java.lang.Integer r32, java.lang.Integer r33, java.lang.Long r34) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Fa(android.content.Context, java.lang.String, int, android.content.Intent, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long):void");
    }

    public void Fd(Context context, Intent intent, int i16, List topicList) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(topicList, "topicList");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderInteractionSearchUI.class);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(topicList, 10));
        Iterator it = topicList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new FinderParcelTopicInfo((vr2) it.next()));
        }
        arrayList.addAll(arrayList2);
        intent.putExtra("KEY_TOPIC_LIST", arrayList);
        intent.putExtra("KEY_MIX_SEARCH_TAB_TYPE", i16);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMixSearchUI", "(Landroid/content/Context;Landroid/content/Intent;ILjava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMixSearchUI", "(Landroid/content/Context;Landroid/content/Intent;ILjava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Fe(Activity context, Intent intent, int i16, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        if (intent == null) {
            intent = new Intent();
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderSettingInfoUI.class);
        intent.putExtra("finder_username", username);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSettingInfoUI", "(Landroid/app/Activity;Landroid/content/Intent;ILjava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Fh(c75.s0 r10, java.lang.String r11, fm2.i r12) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "feedUserName"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r12, r0)
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            java.lang.String r1 = "getContext(...)"
            java.lang.String r2 = "Action"
            java.lang.String r3 = "IsPoster"
            android.content.Context r10 = r10.f20431e
            if (r0 != 0) goto L3d
            kotlin.jvm.internal.o.f(r10, r1)
            java.lang.String r0 = np2.c.e(r10)
            boolean r0 = kotlin.jvm.internal.o.b(r11, r0)
            if (r0 == 0) goto L3d
            r0 = 1
            r4.putExtra(r3, r0)
            r4.putExtra(r2, r0)
            java.lang.String r0 = "feedUser"
            r4.putExtra(r0, r11)
            r11 = 3
            goto L46
        L3d:
            r11 = 0
            r4.putExtra(r3, r11)
            r11 = 2
            r4.putExtra(r2, r11)
            r11 = 5
        L46:
            r5 = r11
            fm2.c r11 = r12.f231789d
            java.lang.String r11 = r11.I0()
            java.lang.String r0 = "Avatar"
            r4.putExtra(r0, r11)
            fm2.c r11 = r12.f231789d
            java.lang.String r11 = r11.K0()
            java.lang.String r0 = "Nickname"
            r4.putExtra(r0, r11)
            fm2.c r11 = r12.f231789d
            java.lang.String r11 = r11.field_objectNonceId
            java.lang.String r0 = "FeedNonceId"
            r4.putExtra(r0, r11)
            fm2.c r11 = r12.f231789d
            java.lang.String r11 = r11.R0()
            java.lang.String r0 = "V5UserName"
            r4.putExtra(r0, r11)
            fm2.c r11 = r12.f231789d
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r11 = r11.D0()
            wq4.eu0 r11 = r11.getMsgInfo()
            r0 = 0
            if (r11 == 0) goto L95
            fm2.c r11 = r12.f231789d
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r11 = r11.D0()
            wq4.eu0 r11 = r11.getMsgInfo()
            if (r11 == 0) goto L8f
            byte[] r11 = r11.toByteArray()
            goto L90
        L8f:
            r11 = r0
        L90:
            java.lang.String r2 = "ContactMsgInfo"
            r4.putExtra(r2, r11)
        L95:
            kotlin.jvm.internal.o.f(r10, r1)
            fm2.c r11 = r12.f231789d
            java.lang.String r3 = r11.R0()
            r6 = 0
            r7 = 16
            r8 = 0
            r1 = r9
            r2 = r10
            Gh(r1, r2, r3, r4, r5, r6, r7, r8)
            fm2.c r10 = r12.f231789d
            r10.D0()
            fm2.c r10 = r12.f231789d
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r10 = r10.D0()
            wq4.eu0 r10 = r10.getMsgInfo()
            if (r10 != 0) goto Ldd
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "msgInfo is null ,feedId:"
            r10.<init>(r11)
            fm2.c r11 = r12.f231789d
            long r1 = r11.field_feedId
            r10.append(r1)
            java.lang.String r11 = ",comentId:"
            r10.append(r11)
            fm2.c r11 = r12.f231789d
            long r11 = r11.y0()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = "Finder.ActivityRouter"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r10, r0)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Fh(c75.s0, java.lang.String, fm2.i):void");
    }

    public final void Hb(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderFansListUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFansListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFansListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void He(Activity context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderSettingProtectUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSettingProtectUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSettingProtectUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Hg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderPostPreviewUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterPreviewAtTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterPreviewAtTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Hh(Context context, FinderJumpInfo finderJumpInfo, Map map, BaseFinderFeed baseFinderFeed, di5.l lVar) throws JSONException {
        JSONObject jSONObject;
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        if (finderJumpInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[openAddTagLiteApp] jumpInfo is null", null);
            return;
        }
        if (map != null) {
            try {
                yw3 lite_app_info = finderJumpInfo.getLite_app_info();
                if (lite_app_info == null || (string = lite_app_info.getString(2)) == null) {
                    string = "";
                }
                jSONObject = new JSONObject(string);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            yw3 lite_app_info2 = finderJumpInfo.getLite_app_info();
            if (lite_app_info2 != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                lite_app_info2.set(2, jSONObject.toString());
            }
        }
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429616f = baseFinderFeed;
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new h0(lVar);
        y42.t2.I(y42.t2.f429717a, context, l0Var, null, sVar, null, 20, null);
    }

    public final void Ia(Context context, String sessionId, String username, int i16, al2 al2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(username, "username");
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
        r rVar = new r(this, context, al2Var);
        if (username.length() == 0) {
            rVar.a("", false, 0, 0, "");
            com.tencent.mm.sdk.platformtools.m2.e("Finder.SessionInfoService", "[getSessionId] username=" + username + " is invalid, just return.", null);
            return;
        }
        t32.x1 x1VarR0 = m4Var.e().R0(sessionId);
        String str = x1VarR0.field_sessionId;
        if (str == null || str.length() == 0) {
            com.tencent.mm.plugin.finder.service.m4.d(m4Var, context, 1, username, null, 0L, 0L, false, null, null, Integer.valueOf(i16), null, null, null, false, false, false, false, false, null, new com.tencent.mm.plugin.finder.service.g4(rVar), 523768, null);
            return;
        }
        String field_sessionId = x1VarR0.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        t9.a(m4Var, context, field_sessionId, Integer.valueOf(i16), null, null, null, new com.tencent.mm.plugin.finder.service.h4(rVar, x1VarR0), 56, null);
    }

    public final void Ie(Activity context, Intent intent, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        j42.z.a(intent, 0, null, 3, null);
        if (z16) {
            intent.putExtra("key_get_relative_open_time", kc.c());
            intent.setClass(context, FinderShareFeedAffinityUI.class);
        } else {
            intent.setClass(context, FinderShareFeedRelUI.class);
        }
        fk2.p1.f230543a.d();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderShareFeedDetailUI", "(Landroid/app/Activity;Landroid/content/Intent;IZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void Ih(Context context, l22.e item, di5.q callback) {
        String postId;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(callback, "callback");
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderPostPromotionShopAppId");
        if (strD == null) {
            strD = "wxalitecd3434f9a28b4db218f4730961d39d55";
        }
        String str = strD;
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "FINDER_POST_PROMOTION_SHOP_APP_ID appId = ".concat(str), null);
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null || (postId = finderFeedReportObject.getPostId()) == null) {
            postId = "";
        }
        StringBuilder sb6 = new StringBuilder();
        String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderPostPromotionShopPath");
        if (strD2 == null) {
            strD2 = "pages/local/postWithCoupon/index";
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "FINDER_POST_PROMOTION_SHOP_PATH path = ".concat(strD2), null);
        sb6.append(strD2);
        sb6.append("?sessionId=");
        sb6.append(postId);
        sb6.append("&poiId=");
        sb6.append(item.f295304d.getString(0));
        String string = sb6.toString();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.m9.a(b32.a1.f11528a, context, str, string, null, false, true, false, new i0(this, callback), 88, null);
    }

    public final void Jb(Context context, ox0 ox0Var, Intent i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(i16, "i");
        com.tencent.mm.plugin.finder.search.k4.f118309c = ox0Var;
        i16.setClass(context, FinderFeedSearchUI.class);
        i16.putExtra("key_to_comment_scene", 6);
        fz.e(jz.f126821y1, context, i16, 0L, null, 0, 0, false, 0, 252, null);
        Intent intent = !(context instanceof Activity) ? i16 : null;
        if (intent != null) {
            intent.addFlags(268435456);
        }
        j42.z.a(i16, 0, null, 3, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(i16);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedSearchUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedSearchUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ql3.f.INSTANCE.idkeyStat(1265L, 1L, 1L, false);
    }

    public void Jc(Context context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMActivity) {
            if (intent == null) {
                intent = new Intent();
            }
            zp2.v0 v0Var = zp2.v0.f446720a;
            intent.setClass(context, (Class) ((oh5.n) zp2.v0.E).getValue());
            ((MMActivity) context).startActivityForResult(intent, i16);
        }
    }

    public final void Jd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        np2.c.c(context, intent);
        intent.setClass(context, FinderMsgFeedDetailUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMsgFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMsgFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Je(android.content.Context r6, android.content.Intent r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            if (r7 != 0) goto Ld
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            goto Le
        Ld:
            r0 = r7
        Le:
            java.lang.String r1 = "KEY_INTENT_ENTER_ITEM_ID"
            r2 = 0
            long r1 = r0.getLongExtra(r1, r2)
            cl2.k r3 = cl2.k.f24702a
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.h(r1)
            r4 = 0
            if (r3 == 0) goto L41
            com.tencent.mm.plugin.finder.storage.a20 r3 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r3 = com.tencent.mm.plugin.finder.storage.a20.W2
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            o32.g r3 = (o32.g) r3
            java.lang.Object r3 = r3.p()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 > 0) goto L3f
            java.lang.String r3 = "intent_enable_immersive"
            boolean r3 = r0.getBooleanExtra(r3, r4)
            if (r3 == 0) goto L41
        L3f:
            r3 = 1
            goto L42
        L41:
            r3 = r4
        L42:
            if (r3 == 0) goto L4a
            java.lang.String r4 = "intent_feed_id"
            r0.putExtra(r4, r1)
            goto L4f
        L4a:
            r1 = 3
            r2 = 0
            j42.z.a(r0, r4, r2, r1, r2)
        L4f:
            r5.Ke(r6, r7, r8, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Je(android.content.Context, android.content.Intent, boolean):void");
    }

    public final void Jg(Activity context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) || (context instanceof FinderHomeUI) || (context instanceof FinderSelfUI)) {
            Nh(context, str);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(context, FinderRealnameVerifyRouteUI.class);
        intent.putExtra("enterRealnameVerifyUI", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRealnameVerifyUI", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRealnameVerifyUI", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Jh(Context context, Intent intent) {
        Intent intent2;
        if (intent == null) {
            intent = new Intent();
        }
        j42.z.a(intent, 0, null, 3, null);
        boolean z16 = context instanceof Activity;
        Intent intent3 = !z16 ? intent : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent.setClass(context, FinderProfileLongFeedTimelineUI.class);
        Activity activity = z16 ? (Activity) context : null;
        if ((activity == null || (intent2 = activity.getIntent()) == null || !intent2.getBooleanExtra("KEY_IS_FROM_FINDER_TASK", false)) ? false : true) {
            intent.putExtra("KEY_IS_FROM_FINDER_TASK", true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFinderProfileLongFeedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFinderProfileLongFeedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ka(Context context, int i16, ft0 ft0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        if (ft0Var == null) {
            return;
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p0.f230542b = jzVar != null ? jzVar.f126832o : null;
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        String string = ft0Var.getString(1);
        String str = string == null ? "" : string;
        String string2 = ft0Var.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        f3Var.rf(al2VarJ3, true, i16, str, string2);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f14 f14Var = new f14();
        f14Var.set(1, (FinderJumpInfo) ft0Var.getCustom(2));
        f14Var.set(4, 1);
        pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
    }

    public final void Kd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderMultiTaskRouterUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMultiTaskRouterUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMultiTaskRouterUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ke(Context context, Intent intent, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        if (z17) {
            hc(context, intent);
            return;
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        if (z16) {
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            intent.putExtra("key_get_relative_open_time", kc.c());
            intent.setClass(context, FinderShareFeedAffinityUI.class);
        } else {
            intent.setClass(context, FinderShareFeedRelUI.class);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderShare finderAffinity " + z16, null);
        fk2.p1.f230543a.d();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderShareFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderShareFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Kg(Context context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderRelatedTimelineUI.class);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Kh(Context context, Intent intent) {
        Intent intent2;
        if (intent == null) {
            intent = new Intent();
        }
        j42.z.a(intent, 0, null, 3, null);
        boolean z16 = context instanceof Activity;
        Intent intent3 = !z16 ? intent : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent.setClass(context, FinderProfileTimeLineUI.class);
        Activity activity = z16 ? (Activity) context : null;
        if ((activity == null || (intent2 = activity.getIntent()) == null || !intent2.getBooleanExtra("KEY_IS_FROM_FINDER_TASK", false)) ? false : true) {
            intent.putExtra("KEY_IS_FROM_FINDER_TASK", true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFinderProfileTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFinderProfileTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ld(Context context, tb2 nativeDramaInfo, long j16, boolean z16, Integer num, int i16) {
        VASActivity vASActivity;
        Activity parentActivity;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(nativeDramaInfo, "nativeDramaInfo");
        Intent intent = new Intent();
        intent.setClass(context, FinderNativeDramaDetailUI.class);
        intent.putExtra("native_drama_id", nativeDramaInfo.getLong(0));
        intent.putExtra("native_drama_info", nativeDramaInfo.toByteArray());
        intent.putExtra("native_drama_object_id", j16);
        intent.putExtra("native_drama_init_position", num);
        if (context instanceof FinderNativeDramaTimelineUI) {
            FinderNativeDramaTimelineUI finderNativeDramaTimelineUI = (FinderNativeDramaTimelineUI) context;
            intent.putExtra("native_drama_enter_object_id", finderNativeDramaTimelineUI.getIntent().getLongExtra("native_drama_enter_object_id", 0L));
            intent.putExtra("native_drama_enter_promotion_comment_scene", finderNativeDramaTimelineUI.getIntent().getIntExtra("native_drama_enter_promotion_comment_scene", -1));
        } else {
            intent.putExtra("native_drama_enter_object_id", j16);
            intent.putExtra("native_drama_enter_promotion_comment_scene", i16);
            String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j16, i16);
            String str = "openDetail enterObjectId " + ah0.v.t(j16) + " buffer " + ah0.v.d0(strMd, strMd.length() - 8, strMd.length());
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((q32.a) ((oh5.n) a20.Ja).getValue()).p()).booleanValue()) {
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = str;
                b4Var.c();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", str, null);
        }
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNativeDramaDetailUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderNativeDramaInfo;JZLjava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNativeDramaDetailUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderNativeDramaInfo;JZLjava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        d05.u uVar = d05.u.f207372a;
        intent.putExtra("key_context_id", ((jz) ((pp2.k9) uVar.b(context).c(pp2.k9.class))).J3().getString(1));
        intent.putExtra("key_click_tab_context_id", ((jz) ((pp2.k9) uVar.b(context).c(pp2.k9.class))).J3().getString(2));
        intent.putExtra("native_drama_drawer_mode", true);
        androidx.lifecycle.c1 c1VarA = uVar.b(context).a(com.tencent.mm.plugin.finder.drama.detail.s.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.drama.detail.s sVar = (com.tencent.mm.plugin.finder.drama.detail.s) c1VarA;
        long longExtra = intent.getLongExtra("native_drama_id", 0L);
        int intExtra = intent.getIntExtra("native_drama_init_position", 0);
        long longExtra2 = intent.getLongExtra("native_drama_object_id", 0L);
        if (longExtra == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderNativeDramaDramaUIC", "no id", null);
            return;
        }
        sVar.f99495e = longExtra2;
        if (sVar.f99494d != longExtra) {
            if (sVar.f99497g == null) {
                View decorView = sVar.getActivity().getWindow().getDecorView();
                ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                if (viewGroup != null) {
                    FrameLayout frameLayout = new FrameLayout(sVar.getContext());
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    frameLayout.setId(R.id.syh);
                    frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
                    sVar.f99498h = frameLayout;
                    int iK = is4.a.k(sVar.getContext()) + oj.p(sVar.getContext());
                    float fA = eo2.a.f222480a.a(sVar.getContext());
                    float dimension = sVar.getContext().getResources().getDimension(R.dimen.di);
                    float f16 = iK * fA;
                    if (dimension < f16) {
                        dimension = f16;
                    }
                    bo2.a aVar = new bo2.a();
                    aVar.f17177d = dimension;
                    aVar.f17178e = new co2.g(sVar.getContext(), 0, 0, 0, false, false, 62, null);
                    FrameLayout frameLayout2 = sVar.f99498h;
                    kotlin.jvm.internal.o.d(frameLayout2);
                    aVar.f17179f = new co2.c(frameLayout2);
                    aVar.f17180g = new co2.b(sVar.getContext(), false, 2, null);
                    aVar.a(new com.tencent.mm.plugin.finder.drama.detail.o(sVar));
                    sVar.f99497g = aVar.c(viewGroup);
                }
            }
            androidx.fragment.app.i2 i2VarBeginTransaction = sVar.getActivity().getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
            FrameLayout frameLayout3 = sVar.f99498h;
            if (frameLayout3 != null) {
                frameLayout3.removeAllViews();
            }
            VASCommonFragment vASCommonFragmentB = j45.o0.b("com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailUI", intent, false, 4, null);
            sVar.f99496f = vASCommonFragmentB;
            vASCommonFragmentB.V(new com.tencent.mm.plugin.finder.drama.detail.p(sVar));
            bo2.q qVar = sVar.f99497g;
            if (qVar != null) {
                qVar.setContentReachTop(new com.tencent.mm.plugin.finder.drama.detail.q(sVar));
            }
            VASCommonFragment vASCommonFragment = sVar.f99496f;
            kotlin.jvm.internal.o.d(vASCommonFragment);
            vASActivity = null;
            i2VarBeginTransaction.k(R.id.syh, vASCommonFragment, null);
            i2VarBeginTransaction.f();
            sVar.f99494d = longExtra;
        } else {
            vASActivity = null;
            bo2.q qVar2 = sVar.f99497g;
            if (qVar2 != null) {
                FinderDraggableLayout.m(qVar2, false, 1, null);
            }
            VASCommonFragment vASCommonFragment2 = sVar.f99496f;
            if (vASCommonFragment2 != null) {
                d05.z zVar = d05.z.f207384a;
                ((com.tencent.mm.plugin.finder.drama.detail.h) zVar.b(vASCommonFragment2).a(com.tencent.mm.plugin.finder.drama.detail.h.class)).f99480u = longExtra2;
                ((FinderNativeDramaDetailTabUIC) zVar.b(vASCommonFragment2).a(FinderNativeDramaDetailTabUIC.class)).m4(intExtra);
                if (!(sVar.getContext() instanceof FinderNativeDramaTimelineUI)) {
                    long longExtra3 = intent.getLongExtra("native_drama_enter_object_id", 0L);
                    int intExtra2 = intent.getIntExtra("native_drama_enter_promotion_comment_scene", -1);
                    for (FinderHomeTabFragment fragment : ((FinderNativeDramaDetailTabUIC) zVar.b(vASCommonFragment2).a(FinderNativeDramaDetailTabUIC.class)).M3()) {
                        kotlin.jvm.internal.o.g(fragment, "fragment");
                        FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC = (FinderNativeDramaDetailEpisodeUIC) d05.z.f207384a.b(fragment).e(FinderNativeDramaDetailEpisodeUIC.class);
                        if (finderNativeDramaDetailEpisodeUIC != null) {
                            finderNativeDramaDetailEpisodeUIC.f99445i = longExtra3;
                            finderNativeDramaDetailEpisodeUIC.f99446m = intExtra2;
                        }
                    }
                }
            }
        }
        Activity context2 = sVar.getContext();
        VASActivity vASActivity2 = context2 instanceof VASActivity ? (VASActivity) context2 : vASActivity;
        if (vASActivity2 == null || (parentActivity = vASActivity2.getParentActivity()) == null) {
            return;
        }
        d05.z zVar2 = d05.z.f207384a;
        if (!(parentActivity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.drama.detail.s sVar2 = (com.tencent.mm.plugin.finder.drama.detail.s) zVar2.a((AppCompatActivity) parentActivity).e(com.tencent.mm.plugin.finder.drama.detail.s.class);
        if (sVar2 != null) {
            sVar2.f99500m.add(new com.tencent.mm.plugin.finder.drama.detail.r(parentActivity));
        }
    }

    public final void Lh(Context context, Intent intent, boolean z16, boolean z17) {
        Activity activityYa;
        if (intent == null) {
            intent = new Intent();
        }
        if (!(context instanceof Activity) && (activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya()) != null) {
            context = activityYa;
        }
        if (!z17) {
            Intent intent2 = !(context instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
        }
        intent.setClass(context, z16 ? FinderFloatBallDetailUI.class : FinderMultiTaskUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFloatBallDetailUI", "(Landroid/content/Context;Landroid/content/Intent;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterFloatBallDetailUI", "(Landroid/content/Context;Landroid/content/Intent;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ma(Context context, qi2.m paidCollectionData, boolean z16, String str) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(paidCollectionData, "paidCollectionData");
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 16);
        String strK = paidCollectionData.k();
        long jM = paidCollectionData.m();
        intent.putExtra("finder_username", str);
        intent.putExtra("KEY_FINDER_SELF_FLAG", z16);
        intent.putExtra("key_topic_title", strK);
        intent.putExtra("KEY_TOPIC_ID", jM);
        intent.putExtra("KEY_FROM_PAID_COLLECTION", true);
        intent.putExtra("paid_collection_username", paidCollectionData.o());
        intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
        intent.putExtra("paid_collection_info", paidCollectionData.f337394d.toByteArray());
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((j0) bv4.n0.c(j0.class)).kh(context, intent);
    }

    public final void Mb(Context context, Intent intent, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        jz.f126821y1.c(context, intent);
        intent.putExtra("key_sys_msg_scene", i16);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderFinderSysMsgUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFinderSysMsgUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFinderSysMsgUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Mc(Activity activity, Intent intent, int i16, gv0 info, Integer num) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(info, "info");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(activity, (Class) ((oh5.n) zp2.v0.K).getValue());
        intent.putExtra("INTENT_KEY_ERROR_PAGE_INFO", info.toByteArray());
        intent.putExtra("INTENT_KEY_ERROR_PAGE_TYPE", num);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLivePostSecurityUI", "(Landroid/app/Activity;Landroid/content/Intent;ILcom/tencent/mm/protocal/protobuf/FinderCreateLiveWarnPageCommon;Ljava/lang/Integer;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void Md(Context context, Intent intent, long j16, long j17, int i16, String str, s04 s04Var, long j18, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderNativeDramaTimelineUI.class);
        intent.putExtra("native_drama_id", j16);
        intent.putExtra("native_drama_object_id", j17);
        intent.putExtra("native_drama_title", str);
        intent.putExtra("native_drama_lock_episode", s04Var != null ? s04Var.toByteArray() : null);
        intent.putExtra("native_drama_consumer_mode", i16);
        intent.putExtra("native_drama_enter_object_id", j18);
        intent.putExtra("native_drama_enter_promotion_comment_scene", i17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNativeDramaTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;JJILjava/lang/String;Lcom/tencent/mm/protocal/protobuf/LocalFinderNativeDramaLockEpisode;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNativeDramaTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;JJILjava/lang/String;Lcom/tencent/mm/protocal/protobuf/LocalFinderNativeDramaLockEpisode;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Me(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        Intent intentB = np2.c.b(context, FinderSharePostUI.class, intent, false, false, 24, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderSharePostUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderSharePostUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Mh(Context context, Intent intent) {
        Activity activityYa;
        if (intent == null) {
            intent = new Intent();
        }
        if (!(context instanceof Activity) && (activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya()) != null) {
            context = activityYa;
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderLongFeedDetailUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterLongFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "realEnterLongFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Na(Activity context, Intent intent, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderFavTimelineUI.class);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFavTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void Nc(Activity context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446727h).getValue());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLivePrecheckLicenseUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void Nh(Activity context, String str) {
        String strSubstring;
        kotlin.jvm.internal.o.g(context, "context");
        Bundle bundle = new Bundle();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            String className = context.getComponentName().getClassName();
            kotlin.jvm.internal.o.f(className, "getClassName(...)");
            if (wk5.i0.w(className, "com.tencent.mm.plugin.finder", false)) {
                strSubstring = className.substring("com.tencent.mm.plugin.finder".length());
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = className;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "fullActivity " + className + ", fromActivity " + strSubstring, null);
            bundle.putString("realname_verify_process_jump_activity", strSubstring);
        } else {
            bundle.putString("realname_verify_process_jump_activity", str);
        }
        bundle.putString("realname_verify_process_jump_plugin", "finder");
        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).fa(context, bundle);
    }

    public void Pa(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderFeedRelatedTimelineUI.class);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFeedRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFeedRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Qb(Context context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        boolean z16 = context instanceof Activity;
        Intent intent2 = !z16 ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderGalleryUI.class);
        if (!z16 || i16 == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGalleryUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGalleryUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGalleryUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Qe(android.content.Context r12, android.content.Intent r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Qe(android.content.Context, android.content.Intent, int, boolean):void");
    }

    public void Ra(Activity activity, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(activity, FinderWxProfileShowUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderAffiliateAccountDoneUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void Rb(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderGameLiveAuthUI", null);
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.A).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLiveAuthUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLiveAuthUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Rd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = intent == null ? new Intent() : intent;
        Intent intent3 = !(context instanceof Activity) ? intent2 : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent2.addFlags(67108864);
        intent2.setClass(context, FinderFinderMsgUI.class);
        intent2.putExtra("key_mention_business_type", 0);
        ArrayList arrayList = FinderFinderMsgUI.f120893q;
        zo.x xVar = zo.y.f446449t;
        zo.y.f446450u.clear();
        int[] iArr = FinderFinderMsgUI.f120895s;
        int length = iArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = iArr[i16];
            int i19 = i17 + 1;
            hi2.g0 g0Var = hi2.a1.f261753r;
            Object obj = FinderFinderMsgUI.f120893q.get(i17);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            hi2.g0.a(g0Var, new FinderMessageCgiSource(1, i18, (int[]) obj, np2.c.e(context), 0), null, null, 6, null);
            i16++;
            i17 = i19;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNotifyMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderNotifyMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Re(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_TALKER_TYPE", 1);
        intent.putExtra("KEY_TALKER_SCENE", 1);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        jz.f126821y1.c(context, intent);
        intent.setClass(context, FinderConversationTempUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderWxConversationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderWxConversationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Sa(Context context, Intent intent, String type) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(type, "type");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderBlockListSearchUI.class);
        int i16 = FinderBlockListSearchUI.f120827w;
        intent.putExtra("BLOCK_LIST_SEARCH_TYPE", type);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderBlockListSearchUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderBlockListSearchUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Sf(Context context, Intent intent, String authorFinderUsername, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        if (Ch(context, intent)) {
            return;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        al2 al2VarJ3 = null;
        if ((context instanceof AppCompatActivity ? context : null) != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            jz jzVar = (jz) zVar.a((AppCompatActivity) context).e(jz.class);
            if (jzVar != null) {
                al2VarJ3 = jzVar.J3();
            }
        }
        ff2.d dVarC = ff2.f.f228669a.c(authorFinderUsername);
        if (dVarC != null) {
            Bf(context, intent2, i16, i17, authorFinderUsername, Integer.valueOf(dVarC.f228664b), Integer.valueOf(dVarC.f228665c));
            return;
        }
        if2.c cVar = new if2.c(al2VarJ3, authorFinderUsername, 0, 4, null);
        qp2.j.r(cVar, context, null, 0L, 6, null);
        ah0.v.S(cVar.j(), new d0(this, context, intent2, i16, i17, authorFinderUsername));
    }

    public final void Te(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        jz.f126821y1.c(context, intent);
        intent.setClass(context, FinderWxMsgUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderWxMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderWxMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Tg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, SelectLocalFileRouterUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSelectLocalFileRouterUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSelectLocalFileRouterUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:383:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Vc(android.content.Context r21, wq4.cv0 r22, android.content.Intent r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Vc(android.content.Context, wq4.cv0, android.content.Intent, boolean):void");
    }

    public final void Vf(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderModifyNameUI.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterModifyNameUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterModifyNameUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Wc(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "userName"
            kotlin.jvm.internal.o.g(r6, r0)
            k12.b r0 = k12.b.f285577e
            q12.i r0 = r0.O2(r6)
            r1 = 0
            if (r0 == 0) goto L4f
            int r2 = r0.f332223a
            r3 = 1
            if (r2 != r3) goto L4f
            java.lang.String r2 = r0.f332224b
            if (r2 == 0) goto L29
            int r2 = r2.length()
            if (r2 <= 0) goto L24
            r2 = r3
            goto L25
        L24:
            r2 = r1
        L25:
            if (r2 != r3) goto L29
            r2 = r3
            goto L2a
        L29:
            r2 = r1
        L2a:
            if (r2 == 0) goto L4f
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.Class<l00.e> r2 = l00.e.class
            bv4.m r2 = bv4.n0.c(r2)
            l00.e r2 = (l00.e) r2
            java.lang.String r0 = r0.f332224b
            k00.f r2 = (k00.f) r2
            java.lang.String r6 = r2.da(r6, r0)
            java.lang.String r0 = "rawUrl"
            r1.putExtra(r0, r6)
            r6 = 0
            java.lang.String r0 = "webview"
            java.lang.String r2 = ".ui.tools.WebViewUI"
            oq4.l.j(r5, r0, r2, r1, r6)
            r1 = r3
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.Wc(android.content.Context, java.lang.String):boolean");
    }

    public void Wd(Context context, Intent intent, BaseFinderFeed baseFinderFeed, ag2 paidCollectionInfo, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(paidCollectionInfo, "paidCollectionInfo");
        qi2.m mVar = new qi2.m(paidCollectionInfo);
        Intent intent2 = intent == null ? new Intent() : intent;
        if (context instanceof MMLiveFinderUI) {
            intent2.putExtra("collection_ref_comment_scene", 65);
        } else {
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            intent2.putExtra("collection_ref_comment_scene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderPayCourseUI %s", ah0.v.t(mVar.m()));
        intent2.putExtra("paid_collection_topic_id", mVar.m());
        intent2.putExtra("paid_collection_feed_id", baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null);
        intent2.putExtra("paid_collection_info", mVar.f337394d.toByteArray());
        intent2.putExtra("paid_collection_username", mVar.o());
        if (!z16) {
            intent2.setClass(context, FinderPaidCollectionUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPaidCollectionUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/protocal/protobuf/FinderPaidCollectionInfo;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPaidCollectionUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/protocal/protobuf/FinderPaidCollectionInfo;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        intent2.putExtra("paid_collection_drawer_mode", true);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(qi2.p.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        qi2.p pVar = (qi2.p) c1VarA;
        long longExtra = intent2.getLongExtra("paid_collection_topic_id", 0L);
        if (longExtra == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPayCollectionDrawerUIC", "no id", null);
            return;
        }
        if (pVar.f337408d == longExtra) {
            bo2.q qVar = pVar.f337410f;
            if (qVar != null) {
                FinderDraggableLayout.m(qVar, false, 1, null);
                return;
            }
            return;
        }
        if (pVar.f337410f == null) {
            View decorView = pVar.getActivity().getWindow().getDecorView();
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup != null) {
                FrameLayout frameLayout = new FrameLayout(pVar.getContext());
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setId(R.id.qf2);
                frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
                pVar.f337411g = frameLayout;
                float fK = (is4.a.k(pVar.getContext()) + oj.p(pVar.getContext())) * eo2.a.f222480a.a(pVar.getContext());
                bo2.a aVar = new bo2.a();
                aVar.f17177d = fK;
                aVar.f17178e = new co2.g(pVar.getContext(), 0, 0, 0, false, false, 62, null);
                FrameLayout frameLayout2 = pVar.f337411g;
                kotlin.jvm.internal.o.d(frameLayout2);
                aVar.f17179f = new co2.c(frameLayout2);
                aVar.f17180g = new co2.b(pVar.getContext(), false, 2, null);
                pVar.f337410f = aVar.c(viewGroup);
            }
        }
        androidx.fragment.app.i2 i2VarBeginTransaction = pVar.getActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        FrameLayout frameLayout3 = pVar.f337411g;
        if (frameLayout3 != null) {
            frameLayout3.removeAllViews();
        }
        VASCommonFragment vASCommonFragmentB = j45.o0.b("com.tencent.mm.plugin.finder.feed.ui.FinderPaidCollectionUI", intent2, false, 4, null);
        pVar.f337409e = vASCommonFragmentB;
        vASCommonFragmentB.V(new qi2.n(pVar));
        bo2.q qVar2 = pVar.f337410f;
        if (qVar2 != null) {
            qVar2.setContentReachTop(new qi2.o(pVar));
        }
        VASCommonFragment vASCommonFragment = pVar.f337409e;
        kotlin.jvm.internal.o.d(vASCommonFragment);
        i2VarBeginTransaction.k(R.id.qf2, vASCommonFragment, null);
        i2VarBeginTransaction.f();
        pVar.f337408d = longExtra;
    }

    public final void Xd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderPlayListUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPlayListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPlayListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Xg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClassName(context, "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSnsAlbumPickerUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterSnsAlbumPickerUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Ye(String str, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        if (str == null) {
            str = "";
        }
        intent.putExtra("Contact_User", str);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void Yf(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).sa()) {
            if (intent == null) {
                intent = new Intent();
            }
            Intent intent2 = !(context instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            try {
                int i16 = MusicMvMainUI.f142045i;
                intent.setClass(context, MusicMvMainUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvMainUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvMainUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (ClassNotFoundException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ActivityRouter", "enterMusicMvMainUI : " + e16, null);
            }
        }
    }

    public final void Yg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderTemplateCollectionUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTemplateCollectionUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTemplateCollectionUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void Zb(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderGameLiveFinishUI", null);
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.B).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLiveFinishUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLiveFinishUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Zd(Context context, Intent intent, int i16, int i17, Boolean bool, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        rj2.t.f346601a.b(context, intent, i16, i17, bool, num, 25);
    }

    public final void Ze(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderFriendLikeTimelineUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFriendLikeTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFriendLikeTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ae(android.content.Context r15, android.content.Intent r16) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.ae(android.content.Context, android.content.Intent):void");
    }

    public final void cb(Context context, ox0 ox0Var, Intent i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(i16, "i");
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        com.tencent.mm.plugin.finder.search.k4.f118309c = ox0Var;
        ql3.f.INSTANCE.idkeyStat(1265L, 2L, 1L, false);
        i16.setClass(context, FinderContactSearchIncludeFollowUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(i16);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContactSearchIncludeFollowUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContactSearchIncludeFollowUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void cf(Activity context, Intent intent, int i16, int i17, byte[] bArr, int i18) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("BIZ_SCENE", i17);
        intent.putExtra("EXT_BUFF", bArr);
        intent.putExtra("TAB_TYPE", i18);
        intent.setClass(context, FinderGalleryTimelineUI.class);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterGalleryTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;II[BI)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void da(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderAccountManagent.class);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAccountManagementUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAccountManagementUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void dd(Activity context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446719J).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryAudienceUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryAudienceUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void de(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        rj2.t.f346601a.c(context, intent);
    }

    public void df(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        if (context instanceof MMActivity) {
            Intent intent2 = !(context instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClass(context, FinderSettingGameRankUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterGameRankSwitchUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterGameRankSwitchUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ef(android.content.Context r6, android.content.Intent r7, int r8, java.lang.String r9) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            if (r7 != 0) goto Lc
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
        Lc:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LIVE_TASK_GUIDE_FLAG_BOOLEAN_SYNC
            r2 = 0
            boolean r0 = r0.o(r1, r2)
            r3 = 1
            r0 = r0 ^ r3
            if (r9 == 0) goto L2c
            int r4 = r9.length()
            if (r4 <= 0) goto L27
            r4 = r3
            goto L28
        L27:
            r4 = r2
        L28:
            if (r4 != r3) goto L2c
            r4 = r3
            goto L2d
        L2c:
            r4 = r2
        L2d:
            if (r4 == 0) goto L30
            goto L37
        L30:
            if (r0 == 0) goto L35
            java.lang.String r9 = "https://channels.weixin.qq.com/mobile-support/pages/anchor-tasks/whatsnew"
            goto L37
        L35:
            java.lang.String r9 = "https://channels.weixin.qq.com/mobile-support/pages/anchor-tasks/tasks"
        L37:
            android.net.Uri r9 = android.net.Uri.parse(r9)
            android.net.Uri$Builder r9 = r9.buildUpon()
            java.lang.String r4 = "buildUpon(...)"
            kotlin.jvm.internal.o.f(r9, r4)
            java.lang.String r4 = "SourceScene"
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r9.appendQueryParameter(r4, r8)
            android.net.Uri r8 = r9.build()
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "toString(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            java.lang.String r9 = "showShare"
            r7.putExtra(r9, r2)
            java.lang.String r9 = "KRightBtn"
            r7.putExtra(r9, r3)
            java.lang.String r9 = "rawUrl"
            r7.putExtra(r9, r8)
            r8 = 0
            java.lang.String r9 = "webview"
            java.lang.String r2 = ".ui.tools.WebViewUI"
            oq4.l.j(r6, r9, r2, r7, r8)
            if (r0 == 0) goto L80
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r6.x(r1, r7)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.ef(android.content.Context, android.content.Intent, int, java.lang.String):void");
    }

    public final void fa(Context context, Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (Ch(context, intent)) {
            return;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        if (!z16) {
            intent2.putExtra("key_to_comment_scene", 59);
            jz.f126821y1.c(context, intent2);
        }
        Intent intent3 = !(context instanceof Activity) ? intent2 : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent2.setClass(context, FinderActivityProfileUI.class);
        int i16 = FinderActivityProfileUI.f96030s;
        long longExtra = intent2.getLongExtra("key_activity_id", 0L);
        String stringExtra = intent2.getStringExtra("key_encrypted_topic_id");
        String str = stringExtra == null ? "" : stringExtra;
        long longExtra2 = intent2.getLongExtra("key_feed_ref_id", 0L);
        String stringExtra2 = intent2.getStringExtra("key_by_pass_info");
        ws3 ws3Var = new ws3();
        String str2 = "KEY_JSAPI_SOURCE_TYPE";
        ws3Var.set(0, Integer.valueOf(intent2.getIntExtra("KEY_JSAPI_SOURCE_TYPE", 0)));
        String str3 = "KEY_JSAPI_SOURCE_BUFFER";
        String stringExtra3 = intent2.getStringExtra("KEY_JSAPI_SOURCE_BUFFER");
        if (stringExtra3 != null) {
            ws3Var.set(1, stringExtra3);
        }
        oh5.g gVar = y12.e.f428737h;
        Iterator it = ((List) ((oh5.n) y12.e.f428737h).getValue()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int i17 = FinderActivityProfileUI.f96030s;
            ws3 ws3Var2 = ws3Var;
            String strB = to2.c2.b(to2.d2.f366195g, longExtra, str, null, iIntValue, 1, 4, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityProfileUI", "preloadTab cacheKey:" + strB, null);
            hi2.g0.a(hi2.a1.f261753r, new f22.a(7, longExtra, Long.valueOf(longExtra2), str, 1, null, null, stringExtra2, strB, 0, ws3Var2), null, null, 6, null);
            str3 = str3;
            str2 = str2;
            ws3Var = ws3Var2;
        }
        String str4 = str3;
        String str5 = str2;
        int i18 = FinderActivityProfileUI.f96030s;
        long longExtra3 = intent2.getLongExtra("key_activity_id", 0L);
        String stringExtra4 = intent2.getStringExtra("key_encrypted_topic_id");
        String str6 = stringExtra4 == null ? "" : stringExtra4;
        long longExtra4 = intent2.getLongExtra("key_feed_id", 0L);
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(hi2.y1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        hi2.y1 y1Var = (hi2.y1) c1VarA;
        ws3 ws3Var3 = new ws3();
        ws3Var3.set(0, Integer.valueOf(intent2.getIntExtra(str5, 0)));
        String stringExtra5 = intent2.getStringExtra(str4);
        if (stringExtra5 != null) {
            ws3Var3.set(1, stringExtra5);
        }
        kotlinx.coroutines.l.d(y1Var.getLifecycleScope(), null, null, new w12.e(longExtra3, str6, longExtra4, ws3Var3, null), 3, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterActivityProfileUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterActivityProfileUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ga(android.content.Context r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.ga(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String):void");
    }

    public void gc(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderImagePreviewUI.class);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderImagePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderImagePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void gf(Context context, Intent intent, String authorFinderUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "#enterMemberAreaUI authorFinderUsername=".concat(authorFinderUsername), null);
        if (Ch(context, intent)) {
            return;
        }
        intent.putExtra("key_to_comment_scene", 204);
        jz.f126821y1.c(context, intent);
        zh(context, intent);
        intent.putExtra("key_author_finder_name", authorFinderUsername);
        intent.putExtra("finder_username", authorFinderUsername);
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberAreaUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberAreaUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberAreaUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void hb(Context context, ox0 ox0Var, Intent i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(i16, "i");
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        com.tencent.mm.plugin.finder.search.k4.f118309c = ox0Var;
        ql3.f.INSTANCE.idkeyStat(1265L, 2L, 1L, false);
        i16.setClass(context, FinderContactSearchUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(i16);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContactSearchUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderContactSearchUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderFeedSearchObj;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void hc(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        boolean z16 = context instanceof Activity;
        Intent intent2 = !z16 ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderImmersiveFeedUI.class);
        if (!intent.getBooleanExtra("key_enter_content_by_red_dot", false) || !z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderImmersiveFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderImmersiveFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(16);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderImmersiveFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void hg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        try {
            int i16 = MusicMvRouterUI.f142074h;
            intent.putExtra("KEY_MUSIC_ROUTER", 3);
            intent.setClass(context, MusicMvRouterUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvMakerUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvMakerUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ClassNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ActivityRouter", "enterMusicMvMakerUI : " + e16, null);
        }
    }

    public final void hh(Context context, kb0 tingItem, vc0 enterScene, List tingItemList, jx jxVar, int i16, boolean z16) {
        Intent intent;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        kotlin.jvm.internal.o.g(tingItemList, "tingItemList");
        boolean z17 = !tingItemList.isEmpty();
        vc0 vc0VarB = h70.f119756a.b(context, enterScene);
        boolean zI = x74.l.f421331a.i(context);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("finder_username");
        x74.e eVar = new x74.e(null, z17 ? i16 : 0, vc0VarB.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388593, null);
        x74.f fVar = eVar.f421313s;
        fVar.f421320c = zI;
        if (stringExtra != null) {
            fVar.f421321d.put("finderusername", stringExtra);
        }
        ((f74.u7) ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka()).z(context, true, tingItem, z17 ? tingItemList : null, eVar, jxVar, null, vc0VarB, null);
        ((f74.b6) ((vj.g9) bv4.n0.c(vj.g9.class))).ma(tingItem, vc0VarB);
        if (z16) {
            fk2.h0.f230346a.a(context, "Ting");
        }
    }

    public void ic(Context context, Intent intent, int i16, List topicList) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(topicList, "topicList");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderInteractionSearchUI.class);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(topicList, 10));
        Iterator it = topicList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new FinderParcelTopicInfo((vr2) it.next()));
        }
        arrayList.addAll(arrayList2);
        intent.putExtra("KEY_TOPIC_LIST", arrayList);
        intent.putExtra("KEY_SCENE", i16);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderInteractionSearchUI", "(Landroid/content/Context;Landroid/content/Intent;ILjava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderInteractionSearchUI", "(Landroid/content/Context;Landroid/content/Intent;ILjava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void jd(Context context, Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        if (z16) {
            intent.putExtra("KEY_IS_FROM_SETTING", true);
        }
        if (!(context instanceof Activity)) {
            context = w1.f97146a.b();
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446737r).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryHistoryUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryHistoryUI", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void je(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ef()) {
            Jh(context, intent);
            return;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        z zVar = new z(this, context, intent);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 34359738368L, null, zVar, 3);
    }

    public void jh(Context context, Intent intent) {
        Activity activityYa;
        kotlin.jvm.internal.o.g(context, "context");
        if (Ch(context, intent)) {
            return;
        }
        if (!(context instanceof Activity) && (activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya()) != null) {
            context = activityYa;
        }
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_IGNORE_REPORT_INIT", false) : false;
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("key_to_comment_scene", 22);
        if (!booleanExtra) {
            fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        if (intent.getIntExtra("key_topic_type", 1) == 1) {
            intent.setClass(context, FinderNewTopicUI.class);
        } else {
            intent.setClass(context, FinderTopicFeedUI.class);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        Context context2 = context;
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTopicFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTopicFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void ke(Activity context, String username, wh4 wh4Var) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        String string = wh4Var != null ? wh4Var.getString(4) : null;
        if (!(string == null || string.length() == 0)) {
            ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Fa(username, kc.a(), 1);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", j42.q0.d(string, 4, false, ""));
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[initEditLayout] onClick username:".concat(username), null);
        Intent intent2 = new Intent();
        fz.e(jz.f126821y1, context, intent2, 0L, null, 0, 0, false, 0, 128, null);
        ((j0) bv4.n0.c(j0.class)).Fe(context, intent2, 10010, username);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarB0 = z8VarKe.b0("FinderSetting", username);
        ra raVarR = pp2.c9.r(z8VarKe, "FinderSetting", username, false, false, 12, null);
        if (raVarR != null && kr2VarB0 != null) {
            fk2.q2.i(fk2.q2.f230565a, "3", raVarR, kr2VarB0, 2, al2VarJ3, 0, null, 0, 0, 480, null);
        }
        z8VarKe.D("FinderSetting", username);
        z8VarKe.R("ProfileEntrance", new int[]{1000}, username);
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Fa(username, kc.a(), 1);
    }

    public void kh(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderTopicTimelineUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTopicTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterTopicTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void lc(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderLikedFeedUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLikedFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLikedFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void ld(Activity context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446739t).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryWinnerListUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLotteryWinnerListUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void le(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ef()) {
            Kh(context, intent);
            return;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        a0 a0Var = new a0(this, context, intent);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 34359738368L, null, a0Var, 3);
    }

    public final void lh(Context context, sf2.j0 continueWatchData) {
        String str;
        long j16;
        int integer;
        byte[] bArr;
        d05.z zVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(continueWatchData, "continueWatchData");
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 16);
        ws0 ws0Var = continueWatchData.f355421d;
        long j17 = ws0Var.getLong(5);
        ss0 ss0Var = (ss0) ws0Var.getCustom(0);
        str = "";
        if (ss0Var != null) {
            String string = ss0Var.getString(1);
            str = string != null ? string : "";
            j16 = ss0Var.getLong(0);
            com.tencent.mm.protobuf.g byteString = ss0Var.getByteString(22);
            bArr = byteString != null ? byteString.f181696a : null;
            integer = ss0Var.getInteger(21);
        } else {
            j16 = 0;
            integer = 0;
            bArr = null;
        }
        intent.putExtra("key_topic_title", str);
        intent.putExtra("KEY_TOPIC_ID", j16);
        intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
        intent.putExtra("key_ref_object_id", j17);
        intent.putExtra("key_topic_type", integer);
        intent.putExtra("KEY_HOT_TOPIC_BUFFER", bArr);
        JSONObject jSONObject = new JSONObject();
        try {
            zVar = d05.z.f207384a;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.ActivityRouter", th6, "enterTopicTimelineUI", new Object[0]);
        }
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar = (jz) zVar.a((AppCompatActivity) context).e(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        jSONObject.put("collection_id", ah0.v.t(j16));
        jSONObject.put("ref_commentscene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.putExtra("key_ref_comment_scene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.putExtra("key_extra_info", jSONObject.toString());
        ((j0) bv4.n0.c(j0.class)).kh(context, intent);
    }

    public final void ma(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.ActivityRouter", "\u9752\u5c11\u5e74\u6a21\u5f0f\u53ea\u770b\u5173\u6ce8\u65f6\uff0c\u7981\u6b62\u8fdb\u5165\u4e13\u8f91.", null);
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderAlbumTimelineUI.class);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAlbumRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAlbumRelatedTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void mc(Context context, qb2.k4 config, String contextId, Intent intent) {
        qb2.f8 f8VarD;
        qb2.f8 f8VarF;
        qb2.f8 f8VarA;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterFinderLiveAnchorUI] " + config, null);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qb2.f8 f8Var = qb2.f8.f334356a;
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Ba("", "goAnchorUIWithCheck");
        xj2.k1.f424159r.b();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = contextId;
        if (contextId.length() == 0) {
            pp2.k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
            if (k9VarWc == null || (str = ((jz) k9VarWc).f126832o) == null) {
                str = "";
            }
            h0Var.f292782d = str;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "goAnchorUIWithCheck locContextId:" + ((String) h0Var.f292782d), null);
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        String string = context.getResources().getString(R.string.vi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        h0Var2.f292782d = string;
        if (!com.tencent.mm.sdk.platformtools.i9.SessionChannels.k(context, null)) {
            f8Var = null;
        }
        if (f8Var != null) {
            qb2.g7 g7Var = new qb2.g7(context, h0Var2);
            if (!md2.k4.f304096e && oj.A()) {
                g7Var.invoke();
                f8Var = null;
            }
            if (f8Var != null) {
                qb2.i7 i7Var = new qb2.i7(context, h0Var2);
                if (!com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    i7Var.invoke();
                    f8Var = null;
                }
                if (f8Var == null || (f8VarD = f8Var.d(new qb2.j7(context))) == null) {
                    return;
                }
                gp.b.r();
                qb2.f8 f8VarE = f8VarD.e(context, true, new qb2.k7(config, context, h0Var, intent, ""));
                if (f8VarE == null || (f8VarF = f8VarE.f(context, new qb2.l7(context))) == null || (f8VarA = f8VarF.a(new qb2.m7(context))) == null) {
                    return;
                }
                if (gp.b.B(com.tencent.mm.sdk.platformtools.a3.f181960a, true)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "checkTingChatRoom conflict with ting chat room", null);
                    f8VarA = null;
                }
                if (f8VarA != null) {
                    qb2.e7 e7Var = new qb2.e7(context);
                    if (gp.b.q(null, false)) {
                        e7Var.invoke();
                        f8VarA = null;
                    }
                    if (f8VarA != null) {
                        f8VarA.g(context, config, (String) h0Var.f292782d, "", intent);
                    }
                }
            }
        }
    }

    public final void mf(Context context, Intent intent, String authorFinderUsername, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        if (intent == null) {
            intent = new Intent();
        }
        zh(context, intent);
        intent.putExtra("key_author_finder_name", authorFinderUsername);
        intent.putExtra("key_finder_member_status", i16);
        intent.putExtra("key_finder_member_visitor_status", i17);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberBanUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberBanUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberBanUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void ob(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderCreateContactUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderCreateContactUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderCreateContactUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pe(android.content.Context r22, android.content.Intent r23) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.pe(android.content.Context, android.content.Intent):void");
    }

    public void qc(Intent intent, Context context, long j16, long j17, String nonceId, String str, String contextId, String str2, String str3) {
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        ph0.g gVar = new ph0.g();
        gVar.f327125a = 0;
        gVar.f327127c = j17;
        gVar.f327140p = nonceId;
        gVar.f327135k = j16;
        gVar.f327130f = np2.c.e(context);
        gVar.f327136l = str;
        gVar.f327147w = str3;
        gVar.f327146v = str2;
        LiveConfig liveConfigA = gVar.a();
        qb2.k4 k4Var = new qb2.k4();
        k4Var.f334544j.add(liveConfigA);
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        k4Var.f334545k = (finderItemH == null || (liveInfo = finderItemH.getLiveInfo()) == null) ? -1 : liveInfo.getInteger(21);
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Te(j17);
        mc(context, k4Var, contextId, intent);
    }

    public final void qh(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) FinderUnOpenUI.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterUnOpenUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterUnOpenUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void rf(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (Ch(context, intent)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        zh(context, intent);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberFanListUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberFanListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberFanListUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void rg(Context context, qi2.m paidCollectionData, boolean z16, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(paidCollectionData, "paidCollectionData");
        Intent intent = new Intent();
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        intent.putExtra("collection_ref_comment_scene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.putExtra("paid_collection_topic_id", paidCollectionData.m());
        intent.putExtra("KEY_FINDER_SELF_FLAG", z16);
        intent.putExtra("paid_collection_info", paidCollectionData.f337394d.toByteArray());
        intent.putExtra("paid_collection_username", str);
        intent.setClass(context, FinderPaidCollectionUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPaidCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionData;ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPaidCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionData;ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void rh(Context context, String appId, String enterPath, int i16, String sceneNote) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enter we app appId:" + appId + ",enterPath:" + enterPath + ",scene:" + i16 + ",sceneNote:" + sceneNote, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(appId)) {
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = appId;
        w0Var.f275960f = enterPath;
        w0Var.f275967k = i16;
        w0Var.f275968l = sceneNote;
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        w0Var.f275954c = md2.j4.f304079a.x();
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
    }

    public final void sa(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderAtTimelineUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAtTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterAtTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        f3Var.getClass();
        FinderEnterMentionListStruct finderEnterMentionListStruct = new FinderEnterMentionListStruct();
        finderEnterMentionListStruct.f53862d = kc.c();
        finderEnterMentionListStruct.f53863e = finderEnterMentionListStruct.b("FinerUsername", np2.c.e(context), true);
        finderEnterMentionListStruct.f53864f = finderEnterMentionListStruct.b("SessionId", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya(), true);
        finderEnterMentionListStruct.k();
        f3Var.Dg(finderEnterMentionListStruct);
    }

    public void sb(Activity activity, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (intent == null) {
            intent = new Intent();
        }
        intent.addFlags(67108864);
        intent.setClass(activity, FinderCreateContactUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderCreateContactUIForResult", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void sd(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = intent == null ? new Intent() : intent;
        Intent intent3 = !(context instanceof Activity) ? intent2 : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent2.addFlags(67108864);
        intent2.setClass(context, FinderFinderMsgUI.class);
        intent2.putExtra("key_mention_business_type", 1);
        ArrayList arrayList = FinderFinderMsgUI.f120893q;
        zo.x xVar = zo.y.f446449t;
        zo.y.f446450u.clear();
        int[] iArr = FinderFinderMsgUI.f120896t;
        int length = iArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = iArr[i16];
            int i19 = i17 + 1;
            hi2.g0 g0Var = hi2.a1.f261753r;
            Object obj = FinderFinderMsgUI.f120894r.get(i17);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            hi2.g0.a(g0Var, new FinderMessageCgiSource(1, i18, (int[]) obj, np2.c.e(context), 1), null, null, 6, null);
            i16++;
            i17 = i19;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberNotifyMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberNotifyMsgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void se(Context context, Intent intent, int i16, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderPurchaseUI.class);
        intent.putExtra("key_purchase_member_count", i16);
        intent.putExtra("key_purchase_live_count", i17);
        intent.putExtra("key_purchase_course_count", i18);
        intent.putExtra("key_purchase_pay_mic_course_count", i26);
        intent.putExtra("key_purchase_paid_collection_count", Math.max(i19, i18));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPurchaseUI", "(Landroid/content/Context;Landroid/content/Intent;IIIII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderPurchaseUI", "(Landroid/content/Context;Landroid/content/Intent;IIIII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void sg(Context context, Intent i16, kw5 location, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(i16, "i");
        kotlin.jvm.internal.o.g(location, "location");
        if (Ch(context, i16)) {
            return;
        }
        boolean z16 = context instanceof Activity;
        Intent intent = !z16 ? i16 : null;
        if (intent != null) {
            intent.addFlags(268435456);
        }
        i16.addFlags(134217728);
        int intExtra = i16.getIntExtra("key_entrance_type", -1);
        q22.d dVar = q22.d.f332549a;
        Serializable serializableExtra = i16.getSerializableExtra("key_from_type");
        pp2.l8 l8Var = serializableExtra instanceof pp2.l8 ? (pp2.l8) serializableExtra : null;
        Serializable serializableExtra2 = i16.getSerializableExtra("key_half_screen_mode");
        int i18 = l8Var == pp2.l8.f329501e ? 81 : (serializableExtra2 instanceof q22.a ? (q22.a) serializableExtra2 : null) == q22.a.f332540f ? 303 : 26;
        location.set(16, Boolean.TRUE);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Me(context, i16, i18, intExtra);
        dVar.c(context, i16, i17, location, (64 & 16) != 0 ? true : true, (64 & 32) != 0 ? 15 : 15, (64 & 64) != 0, (64 & 128) != 0 ? false : i16.getBooleanExtra("key_enable_flutter_poi", false));
        if (z16) {
            ((Activity) context).overridePendingTransition(R.anim.e0, R.anim.p);
        }
    }

    public final void sh(Context context, String appName, String enterPath, int i16, String sceneNote, Boolean bool) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appName, "appName");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enter we app appId:" + appName + ",enterPath:" + enterPath + ",scene:" + i16 + ",sceneNote:" + sceneNote, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(appName)) {
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = appName;
        w0Var.f275960f = enterPath;
        w0Var.f275967k = i16;
        w0Var.f275968l = sceneNote;
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            w0Var.f275954c = 2;
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
    }

    public void tg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (Ch(context, intent)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        boolean booleanExtra = intent.getBooleanExtra("key_enable_flutter_poi", false);
        if (new RepairerConfigPOIDetailUseFlutter().o() || booleanExtra) {
            intent.setClass(context, FinderFlutterPOIActivity.class);
        } else {
            intent.setClass(context, FinderNewPoiUI.class);
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        int intExtra = intent.getIntExtra("key_entrance_type", -1);
        Serializable serializableExtra = intent.getSerializableExtra("key_from_type");
        pp2.l8 l8Var = serializableExtra instanceof pp2.l8 ? (pp2.l8) serializableExtra : null;
        Serializable serializableExtra2 = intent.getSerializableExtra("key_half_screen_mode");
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Me(context, intent, l8Var == pp2.l8.f329501e ? 81 : (serializableExtra2 instanceof q22.a ? (q22.a) serializableExtra2 : null) == q22.a.f332540f ? 303 : 26, intExtra);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void vb(Activity context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446744y).getValue());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderCreateLotteryUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        context.overridePendingTransition(R.anim.e0, R.anim.p);
    }

    public final void vg(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderPoiManageUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiManageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiManageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void we(Context context, Intent intent, int i16, int i17, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        Intent intent2 = intent == null ? new Intent() : intent;
        boolean z16 = context instanceof Activity;
        Intent intent3 = !z16 ? intent2 : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent2.setClassName(context, "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
        intent2.putExtra("key_can_select_video_and_pic", true);
        intent2.putExtra("is_hide_album_footer", false);
        intent2.putExtra("show_header_view", false);
        intent2.putExtra("max_select_count", i17);
        intent2.putExtra("query_source_type", 37);
        intent2.putExtra("query_media_type", i16);
        a20 a20Var = a20.f118939a;
        intent2.putExtra("album_video_max_duration", a20Var.e1());
        intent2.putExtra("album_video_min_duration", a20Var.f1().f66758i);
        intent2.putExtra("key_max_video_duration", ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ca() - 1);
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderQuestionAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderQuestionAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        int iIntValue = num != null ? num.intValue() : -1;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iIntValue));
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderQuestionAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Integer;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void xd(Context context, Intent intent, long j16, String nonceId, o04 o04Var, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        if (Ch(context, intent)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        zh(context, intent);
        intent.putExtra("key_feed_id", j16);
        intent.putExtra("key_nonce_id", nonceId);
        intent.putExtra("key_local_media", o04Var != null ? o04Var.toByteArray() : null);
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberQAVideoUI.class);
        if (num == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberQAVideoUI", "(Landroid/content/Context;Landroid/content/Intent;JLjava/lang/String;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberQAVideoUI", "(Landroid/content/Context;Landroid/content/Intent;JLjava/lang/String;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        int iIntValue = num.intValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iIntValue));
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderMemberQAVideoUI", "(Landroid/content/Context;Landroid/content/Intent;JLjava/lang/String;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;Ljava/lang/Integer;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void xf(android.content.Context r17, com.tencent.mm.plugin.finder.storage.FinderItem r18, int r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.j0.xf(android.content.Context, com.tencent.mm.plugin.finder.storage.FinderItem, int, java.lang.String):void");
    }

    public final void xg(Activity context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.addFlags(67108864);
        intent.setClass(context, FinderPoiRelateListUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiRelativeList", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void ya(Activity context, Intent intent, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, BizProfileTimelineUI.class);
        jz.f126821y1.c(context, intent);
        j42.z.a(intent, 0, null, 3, null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterBizProfileTimelineUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void yc(Activity context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446729j).getValue());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveCreateVisitorRoleUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void yg(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderPoiTimelineUI.class);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterPoiTimelineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void zf(Context context, Intent intent, String authorFinderUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "#enterMemberPreviewUI authorFinderUsername=".concat(authorFinderUsername), null);
        if (Ch(context, intent)) {
            return;
        }
        intent.putExtra("key_to_comment_scene", 206);
        jz.f126821y1.c(context, intent);
        zh(context, intent);
        intent.putExtra("key_author_finder_name", authorFinderUsername);
        intent.putExtra("finder_username", authorFinderUsername);
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderMemberPreviewUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberPreviewUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMemberPreviewUI", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void zh(Context context, Intent intent) {
        if (context instanceof AppCompatActivity) {
            if (intent.getIntExtra("key_member_inlet_source", 0) == 0) {
                AppCompatActivity activity = (AppCompatActivity) context;
                kotlin.jvm.internal.o.g(activity, "activity");
                ff2.b bVar = (ff2.b) d05.z.f207384a.a(activity).e(ff2.b.class);
                intent.putExtra("key_member_inlet_source", bVar != null ? bVar.f228662d : 0);
            }
        }
    }
}
