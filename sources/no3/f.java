package no3;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.storage.a20;
import dz0.w6;
import iw1.d0;
import iw1.e0;
import oq4.l;
import pa0.z2;
import pp2.f5;
import vj.q8;

/* loaded from: classes9.dex */
public abstract class f {

    /* renamed from: a */
    public static final SparseArray f313034a;

    static {
        SparseArray sparseArray = new SparseArray();
        f313034a = sparseArray;
        sparseArray.put(19, new e(19, -1, ".ui.improve.ImproveSnsTimelineUI", "sns", ""));
        sparseArray.put(30, new e(19, -1, ".ui.BaseScanUI", "scanner", "", true));
        if (!((z2) ((q8) n0.c(q8.class))).Ca()) {
            sparseArray.put(18, new e(18, -1, ".ui.ShakeReportUI", "shake", ""));
        }
        sparseArray.put(17, new e(17, -1, ".ui.NearbyFriendsIntroUI", "nearby", ""));
        sparseArray.put(16, new e(16, -1, ".ui.BottleBeachUI", "bottle", ""));
        sparseArray.put(31, new e(31, -1, ".ui.GameCenterUI", "game", ""));
        sparseArray.put(20, new e(20, -1, ".plugin.profile.ui.ContactInfoUI", "", "voiceinputapp"));
        sparseArray.put(21, new e(21, -1, ".plugin.profile.ui.ContactInfoUI", "", "linkedinplugin"));
        sparseArray.put(26, new e(26, -1, ".plugin.profile.ui.ContactInfoUI", "", "qqfriend"));
        sparseArray.put(29, new e(29, -1, ".plugin.profile.ui.ContactInfoUI", "", "voipapp"));
        sparseArray.put(23, new e(23, 1, ".ui.chatting.ChattingUI", "", "qqmail"));
        sparseArray.put(1, new e(1, -1, ".ui.MallIndexUIv2", "mall", ""));
        sparseArray.put(24, new e(24, 8, ".ui.chatting.ChattingUI", "", "weibo"));
        sparseArray.put(27, new e(27, 65536, ".ui.MassSendHistoryUI", "masssend", "masssendapp"));
        sparseArray.put(28, new e(28, 524288, ".ui.ReaderAppUI", "readerapp", "newsapp"));
        sparseArray.put(32, new e(32, -1, ".ui.v2.EmojiStoreV2UI", "emoji", ""));
        sparseArray.put(33, new e(33, -1, ".ui.FavoriteIndexUI", "favorite", ""));
        sparseArray.put(34, new e(34, -1, ".ui.MallIndexUIv2", "mall", ""));
        sparseArray.put(35, new e(35, -1, ".backupmoveui.BackupUI", "backup", ""));
        sparseArray.put(38, new e(38, 16, ".ui.chatting.ChattingUI", "", "medianote"));
        sparseArray.put(39, new e(39, -1, ".ui.chatting.ChattingUI", "", "filehelper"));
        sparseArray.put(6, new e(6, -1, ".ui.LuckyMoneyIndexUI", "luckymoney", ""));
        sparseArray.put(41, new e(41, -1, ".ui.WalletOfflineEntranceUI", "offline", ""));
        sparseArray.put(42, new e(42, -1, ".ui.CollectAdapterUI", "collect", ""));
        sparseArray.put(40, new e(40, -1, ".balance.ui.WalletBalanceManagerUI", "wallet", ""));
        sparseArray.put(43, new e(43, -1, ".ui.chatting.ChattingUI", "", "gh_43f2581f6fd6"));
        sparseArray.put(50, new e(50, -1, ".ui.conversation.BizConversationUI", "app", ""));
        sparseArray.put(51, new e(51, -1, ".ui.setting.SettingsPrivacyUI", "setting", ""));
        sparseArray.put(66, new e(66, -1, ".ui.AppBrandLauncherUI", "appbrand", ""));
        sparseArray.put(63, new e(63, -1, ".ui.conversation.BizConversationUI", "app", ""));
        sparseArray.put(64, new e(64, -1, ".plugin.setting.ui.fixtools.FixToolsUI", "app", ""));
        sparseArray.put(65, new e(65, -1, "", "", ""));
        sparseArray.put(67, new e(67, -1, ".plugin.brandservice.ui.timeline.BizTimeLineUI", "app", ""));
        sparseArray.put(79, new e(79, -1, "", "", ""));
        sparseArray.put(80, new e(80, -1, "", "", ""));
        sparseArray.put(68, new e(68, -1, ".ui.chatting.ChattingUI", "", "gh_3dfda90e39d6"));
        sparseArray.put(69, new e(69, -1, ".ui.conversation.AppBrandServiceConversationUI", "app", ""));
        sparseArray.put(70, new e(70, -1, ".ui.chatting.ChattingUI", "", "gh_f0a92aa7146c"));
        sparseArray.put(71, new e(71, -1, ".ui.chatting.ChattingUI", "", "appbrand_notify_message"));
        if (1 == ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_minishop_plugin_enabled, 1)) {
            sparseArray.put(72, new e(72, -1, ".ui.chatting.ChattingUI", "", "gh_579db1f2cf89"));
        }
        sparseArray.put(73, new e(73, -1, ".ui.chatting.ChattingUI", "", "gh_b4af18eac3d5"));
        ((w6) ((f5) n0.c(f5.class))).getClass();
        sparseArray.put(75, new e(75, -1, a20.f118939a.b0() ? ".ui.FinderHomeAffinityUI" : ".ui.FinderHomeUI", "finder", ""));
        sparseArray.put(74, new e(74, -1, ".ui.conversation.OpenImKefuServiceConversationUI", "app", ""));
        sparseArray.put(76, new e(76, -1, ".ui.chatting.ChattingUI", "", "gh_e087bb5b95e6"));
        sparseArray.put(87, new e(87, -1, ".ui.conversation.ConvBoxServiceConversationUI", "app", "conversationboxservice"));
        sparseArray.put(78, new e(78, -1, ".ui.chatting.ChattingUI", "", "gh_25d9ac85a4bc"));
        sparseArray.put(84, new e(84, -1, ".plugin.backup.roambackup.ui.pkg.SelectPackageUI", "app", ""));
        sparseArray.put(85, new e(85, -1, ".plugin.clean.ui.fileindexui.CleanNewUI", "app", ""));
        sparseArray.put(88, new e(88, -1, ".ui.brandservice.BrandServiceTimelineUI", "app", ""));
        sparseArray.put(95, new e(95, -1, "", "", ""));
        sparseArray.put(96, new e(96, -1, ".ui.chatting.ChattingUI", "", "gh_051d9102de63"));
    }

    public static boolean a(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return true;
    }
}
