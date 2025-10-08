package com.tencent.mm.plugin.lite.ui;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.maas_api.MovieComposingOption;
import com.tencent.mm.mj_publisher.finder.movie_composing.MovieComposingUI;
import com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tc;
import com.tencent.mm.ui.v9;
import com.tencent.mm.vfs.u6;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.oa;
import rq0.v5;

@com.tencent.mm.ui.c2
@tw4.a(7)
/* loaded from: classes.dex */
public class WxaLiteAppApiProxyUI extends MMActivity {

    /* renamed from: e */
    public static final /* synthetic */ int f135671e = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NumberFormatException, ClassNotFoundException {
        String str;
        boolean z16;
        JSONObject jSONObject;
        int i16;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        super.onCreate(bundle);
        if (eo.h.c(21)) {
            getWindow().setStatusBarColor(0);
        }
        Intent intent = getIntent();
        switch (intent.getIntExtra("proxyui_action_code_key", 0)) {
            case 0:
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                boolean zK0 = x8.K0(stringExtra);
                ds2.v vVar = ds2.v.f215831a;
                if (!zK0) {
                    final int intExtra = intent.getIntExtra("callback_id", 0);
                    HashMap map = (HashMap) intent.getSerializableExtra("webview_params");
                    com.tencent.mm.ui.widget.dialog.g gVar = new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$d
                        @Override // com.tencent.mm.ui.widget.dialog.g
                        public final void a(boolean z17, String str2, int i17) {
                            int i18 = WxaLiteAppApiProxyUI.f135671e;
                            WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135676a;
                            wxaLiteAppApiProxyUI.getClass();
                            Intent intent2 = new Intent();
                            intent2.putExtra("Select_Conv_User", wxaLiteAppApiProxyUI.getIntent().getStringExtra("Select_Conv_User"));
                            intent2.putExtra("custom_send_text", str2);
                            vz2.j.d(intExtra, 1, z17 ? -1 : 0, intent2);
                            wxaLiteAppApiProxyUI.finish();
                        }
                    };
                    DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$e
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i17 = WxaLiteAppApiProxyUI.f135671e;
                            WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135678d;
                            wxaLiteAppApiProxyUI.getClass();
                            vz2.j.d(intExtra, 1, 0, new Intent());
                            wxaLiteAppApiProxyUI.finish();
                        }
                    };
                    ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                    gy4.a aVar = new gy4.a();
                    aVar.m(vVar.c(map));
                    ds2.t tVar = new ds2.t();
                    tVar.f215825a = gVar;
                    tVar.f215828d = onDismissListener;
                    ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(getContext(), aVar, stringExtra, tVar);
                    return;
                }
                final int intExtra2 = intent.getIntExtra("callback_id", 0);
                HashMap map2 = (HashMap) intent.getSerializableExtra("webview_params");
                v9 v9Var = new v9() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$a
                    @Override // com.tencent.mm.ui.qc
                    public final void mmOnActivityResult(int i17, int i18, Intent intent2) {
                        int i19 = WxaLiteAppApiProxyUI.f135671e;
                        WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135672d;
                        wxaLiteAppApiProxyUI.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "startAppActivityForResult %d %d", Integer.valueOf(i17), Integer.valueOf(i18));
                        vz2.j.d(intExtra2, i17, i18, intent2);
                        wxaLiteAppApiProxyUI.finish();
                    }
                };
                boolean zContainsKey = map2.containsKey("is_game_card");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "start SelectConversationUI", null);
                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                ds2.r rVar = new ds2.r();
                rVar.f215817b = 1;
                rVar.f215818c = v9Var;
                if (getIntent().getIntExtra("Select_Conv_Type", 0) == 259) {
                    rVar.f215823h = false;
                    ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
                    AppCompatActivity context = getContext();
                    b45.d0 d0Var = (b45.d0) b0Var;
                    d0Var.getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    d0Var.aa(context, null, null, rVar);
                    return;
                }
                rVar.f215816a = true;
                if (zContainsKey) {
                    String str2 = map2.get("nickname") == null ? "" : (String) map2.get("nickname");
                    String str3 = map2.get("card_desc") == null ? "" : (String) map2.get("card_desc");
                    String str4 = map2.get("url") == null ? "" : (String) map2.get("url");
                    String str5 = map2.get("card_image_url") == null ? "" : (String) map2.get("card_image_url");
                    str = map2.get("card_tail") != null ? (String) map2.get("card_tail") : "";
                    by4.a aVar2 = new by4.a();
                    aVar2.m(vVar.b(str5, str3, str2, str, str4, map2));
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(getContext(), aVar2, rVar);
                    return;
                }
                if (!(map2.get("isWeb") == null ? "" : (String) map2.get("isWeb")).equals("true")) {
                    gy4.a aVar3 = new gy4.a();
                    aVar3.m(vVar.c(map2));
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(getContext(), aVar3, rVar);
                    return;
                } else {
                    oz4.a aVar4 = new oz4.a();
                    map2.put("appId", map2.get("srcId") != null ? (String) map2.get("srcId") : "");
                    aVar4.o(vVar.d(map2));
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(getContext(), aVar4, rVar);
                    return;
                }
            case 1:
                int intExtra3 = intent.getIntExtra("callback_id", 0);
                HashMap map3 = (HashMap) intent.getSerializableExtra("batch_add_card_params");
                String str6 = (String) map3.get("card_list");
                String str7 = (String) map3.get("srcUsername");
                String str8 = (String) map3.get("url");
                String str9 = (String) map3.get("consumedCardId");
                String str10 = (String) map3.get("template_id");
                int i17 = Integer.parseInt((String) map3.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
                Intent intent2 = new Intent();
                intent2.putExtra("key_in_card_list", str6);
                intent2.putExtra("key_from_scene", i17);
                intent2.putExtra("src_username", str7);
                intent2.putExtra("js_url", str8);
                intent2.putExtra("key_consumed_card_id", str9);
                intent2.putExtra("key_template_id", str10);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "start batchAddCard", null);
                mmSetOnActivityResultCallback(new m0(this, intExtra3));
                oq4.l.o(this, "card", ".ui.CardAddEntranceUI", intent2, 1, false);
                return;
            case 2:
                int intExtra4 = intent.getIntExtra("callback_id", 0);
                HashMap map4 = (HashMap) intent.getSerializableExtra("add_contact_params");
                String str11 = (String) map4.get(d4.COL_USERNAME);
                String str12 = (String) map4.get("addscene");
                String str13 = (String) map4.get("scenenote");
                String str14 = (String) map4.get("profileReportInfo");
                if (x8.O(str12, -1) == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "start addContact", null);
                    qo4.a aVar5 = new qo4.a();
                    aVar5.f338453a = str14;
                    aVar5.f338455c = str13;
                    ((xp4.o) ((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(this, str11, 33, new n0(this, intExtra4), aVar5)).f();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppApiProxyUI", "unknown addScene = " + str12, null);
                HashMap map5 = vz2.j.f387517f;
                com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map5.get(Integer.valueOf(intExtra4));
                if (pVar != null) {
                    pVar.d(-1);
                    map5.remove(Integer.valueOf(intExtra4));
                }
                finish();
                return;
            case 3:
                int intExtra5 = intent.getIntExtra("callback_id", 0);
                HashMap map6 = (HashMap) intent.getSerializableExtra("jump_to_biz_profile_params");
                String str15 = (String) map6.get("tousername");
                String str16 = (String) map6.get("extmsg");
                String str17 = (String) map6.get("url");
                Intent intent3 = new Intent();
                intent3.putExtra("toUserName", str15);
                intent3.putExtra("extInfo", str16);
                intent3.putExtra("fromURL", str17);
                intent3.putExtra(oa.b.SOURCE, 2);
                o0 o0Var = new o0(this, intExtra5);
                intent3.setClassName(this, "com.tencent.mm.ui.CheckCanSubscribeBizUI");
                mmStartActivityForResult((v9) o0Var, intent3, 3);
                return;
            case 4:
                int intExtra6 = intent.getIntExtra("callback_id", 0);
                try {
                    if (((fp2.i) ((oa) bv4.n0.c(oa.class))).aa(this, new JSONObject((String) intent.getSerializableExtra("open_finder_search_view_param")))) {
                        vz2.j.b(intExtra6, true);
                    } else {
                        vz2.j.b(intExtra6, false);
                    }
                    finish();
                    return;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaLiteAppApiProxyUI", e16, "", new Object[0]);
                    vz2.j.b(intExtra6, false);
                    finish();
                    return;
                }
            case 5:
                int intExtra7 = intent.getIntExtra("callback_id", 0);
                try {
                    if (((fp2.i) ((oa) bv4.n0.c(oa.class))).da(this, new JSONObject((String) intent.getSerializableExtra("open_finder_timeline_view_param")))) {
                        vz2.j.c(intExtra7, true);
                    } else {
                        vz2.j.c(intExtra7, false);
                    }
                    finish();
                    return;
                } catch (JSONException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaLiteAppApiProxyUI", e17, "", new Object[0]);
                    vz2.j.c(intExtra7, false);
                    finish();
                    return;
                }
            case 6:
                mmSetOnActivityResultCallback(new p0(this, intent.getIntExtra("callback_id", 0)));
                Intent intent4 = new Intent();
                intent4.setClassName(this, "com.tencent.mm.plugin.account.ui.VerifyPwdUI");
                intent4.putExtra("key_scenen", 0);
                startActivityForResult(intent4, 1000);
                return;
            case 7:
                int intExtra8 = intent.getIntExtra("callback_id", 0);
                HashMap map7 = (HashMap) intent.getSerializableExtra("download_game_video_params");
                String str18 = (String) map7.get("videoUrl");
                String str19 = (String) map7.get("thumbUrl");
                Intent intent5 = new Intent();
                intent5.putExtra("game_from", 11);
                intent5.putExtra("video_url", str18);
                intent5.putExtra("thumb_url", str19);
                mmSetOnActivityResultCallback(new q0(this, intExtra8));
                oq4.l.n(this, "game", ".media.GameVideoDownloadUI", intent5, 1137);
                return;
            case 8:
                int intExtra9 = intent.getIntExtra("callback_id", 0);
                HashMap map8 = (HashMap) intent.getSerializableExtra("open_game_life_chatroom_params");
                String str20 = (String) map8.get("chatroom_name");
                String str21 = (String) map8.get("chatroom_icon");
                boolean z17 = Boolean.parseBoolean((String) map8.get("is_auto_join"));
                long j16 = Long.parseLong((String) map8.get("sourceid"));
                long j17 = Long.parseLong((String) map8.get(TPDownloadProxyEnum.USER_SSID));
                boolean z18 = Boolean.parseBoolean((String) map8.get("backToRoomList"));
                int i18 = Integer.parseInt((String) map8.get("targetChannelId"));
                long j18 = Long.parseLong((String) map8.get("targetSeq"));
                boolean z19 = Boolean.parseBoolean((String) map8.get("is_real_time"));
                String str22 = (String) map8.get("extInfo");
                mmSetOnActivityResultCallback(new r0(this, 3345, intExtra9));
                cu2.e eVar = new cu2.e(str20, str21, j17, j16, z17, null);
                eVar.f206150j = 3345;
                eVar.f206146f = z18;
                eVar.f206149i = j18;
                eVar.f206148h = i18;
                eVar.f206151k = z19;
                eVar.f206152l = str22;
                ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
                bu2.n.f18076b = true;
                GameChatRoomUI.S6(this, eVar, null, null, true);
                return;
            case 9:
                int intExtra10 = intent.getIntExtra("callback_id", 0);
                HashMap map9 = (HashMap) intent.getSerializableExtra("choose_chat_room_member_params");
                String str23 = (String) map9.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                String str24 = (String) map9.get("chatRoomUserName");
                String strSubstring = (String) map9.get("selectedUserNameList");
                strSubstring.getClass();
                if (strSubstring.length() > 0 && strSubstring.charAt(strSubstring.length() - 1) == ']') {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                if (strSubstring.equals("[")) {
                    strSubstring = "";
                }
                String strSubstring2 = (String) map9.get("allUserNameList");
                strSubstring2.getClass();
                if (strSubstring2.length() > 0 && strSubstring2.charAt(strSubstring2.length() - 1) == ']') {
                    strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                }
                str = strSubstring2.equals("[") ? "" : strSubstring2;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (String str25 : strSubstring.split(",")) {
                    if (!str25.isEmpty()) {
                        arrayList.add(str25);
                    }
                }
                for (String str26 : str.split(",")) {
                    if (!str26.isEmpty()) {
                        arrayList2.add(str26);
                    }
                }
                ((tc) startActivityForResult(((c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class))).aa(this, str23, str24, arrayList, arrayList2))).f196675a = new s0(this, intExtra10);
                return;
            case 10:
                int intExtra11 = intent.getIntExtra("callback_id", 0);
                String str27 = (String) ((HashMap) intent.getSerializableExtra("get_msg_proof_items_params")).get("chat_username");
                Intent intent6 = new Intent();
                intent6.putExtra("Chat_User", str27);
                intent6.putExtra("finish_direct", true);
                intent6.putExtra("expose_edit_mode", true);
                intent6.setFlags(536870912);
                oq4.l.w(this, ".ui.chatting.ChattingUI", intent6, 0, new t0(this, intExtra11));
                return;
            case 11:
                mmSetOnActivityResultCallback(new e0(this, intent.getIntExtra("callback_id", 0)));
                oq4.l.m(this, "wallet_core", ".ui.WalletBankCardSelectUI", 1000);
                return;
            case 12:
                int intExtra12 = intent.getIntExtra("callback_id", 0);
                HashMap map10 = (HashMap) intent.getSerializableExtra("crop_image_params");
                String str28 = (String) map10.get("src");
                int i19 = Integer.parseInt((String) map10.get("width"));
                int i26 = Integer.parseInt((String) map10.get("height"));
                String strQb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb((String) map10.get("appId"), Long.parseLong((String) map10.get("appUuid")), str28);
                String str29 = vj0.b.L() + "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
                Intent intent7 = new Intent();
                intent7.putExtra("CropImageMode", 1);
                intent7.putExtra("CropImage_OutputPath", str29);
                intent7.putExtra("CropImage_ImgPath", strQb);
                intent7.putExtra("CropImage_from_scene", 6);
                float f16 = i26 > 0 ? i19 / i26 : 1.0f;
                mmSetOnActivityResultCallback(new f0(this, intExtra12));
                intent7.putExtra("CropImage_aspect_ratio", f16);
                oq4.l.o(this, "gallery", ".picker.view.ImageCropUI", intent7, 1000, false);
                return;
            case 13:
                int intExtra13 = intent.getIntExtra("callback_id", 0);
                HashMap map11 = (HashMap) intent.getSerializableExtra("edit_image_params");
                String str30 = (String) map11.get("src");
                String str31 = (String) map11.get("appId");
                long j19 = Long.parseLong((String) map11.get("appUuid"));
                try {
                    jSONObject = new JSONObject((String) map11.get("editingOptions"));
                    z16 = false;
                } catch (JSONException e18) {
                    z16 = false;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaLiteAppApiProxyUI", e18, "json parse error", new Object[0]);
                    jSONObject = null;
                }
                boolean z26 = jSONObject != null && jSONObject.optBoolean("crop", z16) && jSONObject.length() == 1;
                RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str31, j19, str30), vj0.b.L() + "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG);
                recordConfigProviderB.F = 296;
                recordConfigProviderB.f146474z = false;
                UICustomParam uICustomParam = new UICustomParam((go.a) null);
                Map map12 = uICustomParam.f61692h;
                Boolean bool = Boolean.TRUE;
                HashMap map13 = (HashMap) map12;
                map13.put("plugin_filter", bool);
                map13.put("plugin_poi", bool);
                map13.put("plugin_tip", bool);
                map13.put("plugin_menu", bool);
                uICustomParam.f61704w = z26;
                if (z26) {
                    HashMap map14 = (HashMap) map12;
                    map14.put("plugin_doodle", bool);
                    map14.put("plugin_emoji", bool);
                    map14.put("plugin_text", bool);
                    map14.put("plugin_music", bool);
                    map14.put("plugin_filter", bool);
                }
                recordConfigProviderB.f146463o = uICustomParam;
                mmSetOnActivityResultCallback(new g0(this, intExtra13));
                gi3.i.f247264a.e(this, 1000, R.anim.e0, -1, recordConfigProviderB, 1, 1);
                return;
            case 14:
                ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa(this, (RecordConfigProvider) intent.getParcelableExtra("record_provider"), new l0(this, intent.getIntExtra("callback_id", 0)));
                return;
            case 15:
                final int intExtra14 = intent.getIntExtra("callback_id", 0);
                HashMap map15 = (HashMap) intent.getSerializableExtra("send_file_message_params");
                String str32 = (String) map15.get(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                String str33 = (String) map15.get("type");
                String stringExtra2 = getIntent().getStringExtra("Select_Conv_User");
                final Intent intent8 = new Intent();
                intent8.putExtra("Retr_File_Name", str32);
                if (str33.equals("image")) {
                    if (!x8.K0((String) map15.get("tailInfo"))) {
                        try {
                            String str34 = (String) map15.get("tailInfo");
                            if (!x8.K0(str34)) {
                                intent8.putExtra("sourceImgInfo", new SourceImgInfo(new JSONObject(str34).optString("url", ""), 1));
                            }
                        } catch (JSONException e19) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppApiProxyUI", e19.getMessage(), null);
                        }
                    }
                    intent8.putExtra("Retr_Compress_Type", 1);
                    intent8.putExtra("Retr_Msg_Type", 0);
                    intent8.putExtra("Retr_show_success_tips", false);
                    intent8.putExtra("content_type_forward_to_wework", 2);
                    intent8.putExtra("Select_Data_Send_To_WeWork", new ImgData(str32));
                    if (x8.K0(stringExtra2)) {
                        oq4.l.w(this, ".ui.transmit.MsgRetransmitUI", intent8, 1, new h0(this, intExtra14));
                        return;
                    }
                    com.tencent.mm.ui.widget.dialog.g gVar2 = new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$f
                        @Override // com.tencent.mm.ui.widget.dialog.g
                        public final void a(boolean z27, String str35, int i27) {
                            int i28 = WxaLiteAppApiProxyUI.f135671e;
                            WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135680a;
                            int i29 = intExtra14;
                            if (!z27) {
                                wxaLiteAppApiProxyUI.getClass();
                                vz2.j.e(i29, 0, 0, new Intent());
                                wxaLiteAppApiProxyUI.finish();
                                return;
                            }
                            String stringExtra3 = wxaLiteAppApiProxyUI.getIntent().getStringExtra("Select_Conv_User");
                            Intent intent9 = intent8;
                            intent9.putExtra("Select_Conv_User", stringExtra3);
                            intent9.putExtra("custom_send_text", str35);
                            intent9.putExtra("Retr_MsgQuickShare", true);
                            oq4.l.w(wxaLiteAppApiProxyUI, ".ui.transmit.MsgRetransmitUI", intent9, 1, new WxaLiteAppApiProxyUI$$c());
                            vz2.j.e(i29, 0, -1, new Intent());
                            wxaLiteAppApiProxyUI.finish();
                        }
                    };
                    WxaLiteAppApiProxyUI$$g wxaLiteAppApiProxyUI$$g = new WxaLiteAppApiProxyUI$$g();
                    DialogInterface.OnDismissListener onDismissListener2 = new DialogInterface.OnDismissListener() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$h
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i27 = WxaLiteAppApiProxyUI.f135671e;
                            this.f135683d.finish();
                        }
                    };
                    ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                    ey4.a aVar6 = new ey4.a();
                    aVar6.s(str32);
                    ds2.t tVar2 = new ds2.t();
                    tVar2.f215825a = gVar2;
                    tVar2.f215827c = wxaLiteAppApiProxyUI$$g;
                    tVar2.f215828d = onDismissListener2;
                    ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(getContext(), aVar6, stringExtra2, tVar2);
                    return;
                }
                if (str33.equals("video")) {
                    String str35 = (String) map15.get("thumbPath");
                    if (x8.K0(stringExtra2)) {
                        v9 v9Var2 = new v9() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$i
                            @Override // com.tencent.mm.ui.qc
                            public final void mmOnActivityResult(int i27, int i28, Intent intent9) {
                                int i29 = WxaLiteAppApiProxyUI.f135671e;
                                WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135684d;
                                wxaLiteAppApiProxyUI.getClass();
                                vz2.j.e(intExtra14, 0, i28, intent9);
                                wxaLiteAppApiProxyUI.finish();
                            }
                        };
                        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                        rz4.a aVar7 = new rz4.a();
                        aVar7.s(str32);
                        aVar7.o(str35);
                        ds2.r rVar2 = new ds2.r();
                        rVar2.f215816a = true;
                        rVar2.f215817b = 1;
                        rVar2.f215818c = v9Var2;
                        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(getContext(), aVar7, rVar2);
                        return;
                    }
                    com.tencent.mm.ui.widget.dialog.g gVar3 = new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$j
                        @Override // com.tencent.mm.ui.widget.dialog.g
                        public final void a(boolean z27, String str36, int i27) {
                            int i28 = WxaLiteAppApiProxyUI.f135671e;
                            WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135686a;
                            wxaLiteAppApiProxyUI.getClass();
                            Intent intent9 = new Intent();
                            intent9.putExtra("Select_Conv_User", wxaLiteAppApiProxyUI.getIntent().getStringExtra("Select_Conv_User"));
                            intent9.putExtra("custom_send_text", str36);
                            vz2.j.e(intExtra14, 0, z27 ? -1 : 0, intent9);
                            wxaLiteAppApiProxyUI.finish();
                        }
                    };
                    WxaLiteAppApiProxyUI$$k wxaLiteAppApiProxyUI$$k = new WxaLiteAppApiProxyUI$$k();
                    DialogInterface.OnDismissListener onDismissListener3 = new DialogInterface.OnDismissListener() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$l
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i27 = WxaLiteAppApiProxyUI.f135671e;
                            this.f135688d.finish();
                        }
                    };
                    ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                    rz4.a aVar8 = new rz4.a();
                    aVar8.s(str32);
                    aVar8.o(str35);
                    ds2.t tVar3 = new ds2.t();
                    tVar3.f215825a = gVar3;
                    tVar3.f215827c = wxaLiteAppApiProxyUI$$k;
                    tVar3.f215828d = onDismissListener3;
                    ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(getContext(), aVar8, stringExtra2, tVar3);
                    return;
                }
                return;
            case 16:
                int intExtra15 = intent.getIntExtra("callback_id", 0);
                HashMap map16 = (HashMap) intent.getSerializableExtra("open_finder_movie_editor_params");
                String outputVideoPath = (String) map16.get("savePath");
                String strSubstring3 = (String) map16.get("mediaPathsStr");
                strSubstring3.getClass();
                if (strSubstring3.isEmpty() || strSubstring3.charAt(strSubstring3.length() - 1) != ']') {
                    i16 = 0;
                } else {
                    i16 = 0;
                    strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
                }
                if (!strSubstring3.isEmpty() && strSubstring3.charAt(i16) == '[') {
                    strSubstring3 = strSubstring3.substring(1, strSubstring3.length());
                }
                ArrayList arrayList3 = new ArrayList();
                try {
                    for (String str36 : strSubstring3.split(",")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "doOpenFinderMovieEditor path:" + str36, null);
                        if (!str36.isEmpty()) {
                            new u6(str36);
                            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Rb(str36).equals("image")) {
                                arrayList3.add(new MJMediaItem(zj0.u0.f445197e, str36, str36, -1, -1, 0));
                            } else {
                                arrayList3.add(new MJMediaItem(zj0.u0.f445196d, str36, str36, -1, -1, 0));
                            }
                        }
                    }
                } catch (Exception e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppApiProxyUI", "read file error:" + e26, null);
                }
                mmSetOnActivityResultCallback(new i0(this, intExtra15));
                MovieComposingOption movieComposingOption = new MovieComposingOption(true, true);
                js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
                m0Var.getClass();
                kotlin.jvm.internal.o.g(outputVideoPath, "outputVideoPath");
                if (!m0Var.Fa()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MJPublisher", "startStandaloneMovieComposingForResult isMovieComposingEnabled == false", null);
                    throw new IllegalStateException("MovieComposing not enabled");
                }
                Intent intent9 = new Intent(this, (Class<?>) MovieComposingUI.class);
                intent9.putExtra("KEY_PARAMS_CONFIG_NEW", new MovieComposingConfig(outputVideoPath, arrayList3, movieComposingOption, v5.f348420f, ph5.p0.f327427d));
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList4.add(1000);
                arrayList4.add(intent9);
                Collections.reverse(arrayList4);
                ie0.a.k(this, arrayList4.toArray(), "com/tencent/mm/mj_template/feature_service/MJPublisherFeatureServiceImpl", "startStandaloneMovieComposingForResult", "(Landroid/app/Activity;ILjava/lang/String;Ljava/util/List;Lcom/tencent/mm/maas_api/MovieComposingOption;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            case 17:
                mmSetOnActivityResultCallback(new j0(this, intent.getIntExtra("callback_id", 0)));
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.f(new Intent(), getContext(), 1000);
                return;
            case 18:
                int intExtra16 = intent.getIntExtra("callback_id", 0);
                HashMap map17 = (HashMap) intent.getSerializableExtra("open_ctid_params");
                String str37 = (String) map17.get("orgID");
                String str38 = (String) map17.get("appID");
                String str39 = (String) map17.get("bizSeq");
                String str40 = (String) map17.get("type");
                Intent intent10 = new Intent();
                intent10.setComponent(new ComponentName("cn.cyberIdentity.certification", "cn.wh.project.view.v.authorization.WAuthActivity"));
                intent10.setFlags(8388608);
                intent10.putExtra("orgID", str37);
                intent10.putExtra("appID", str38);
                intent10.putExtra("bizSeq", str39);
                intent10.putExtra("type", str40);
                intent10.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, a3.f181961b);
                mmStartActivityForResult((v9) new k0(this, intExtra16), intent10, 18);
                return;
            case 19:
                final int intExtra17 = intent.getIntExtra("callback_id", 0);
                Intent intent11 = new Intent();
                intent11.putExtra("max_select_count", 1);
                intent11.putExtra("query_source_type", 46);
                intent11.putExtra("query_media_type", 3);
                intent11.putExtra("album_business_tag", "album_business_bubble_media_by_coordinate");
                intent11.putExtra("show_header_view", false);
                intent11.addFlags(67108864);
                intent11.putExtra("animation_push_up_in", true);
                intent11.putExtra("key_force_hide_edit_image_button", false);
                oq4.l.n(this, "gallery", ".ui.AlbumPreviewUI", intent11, 0);
                mmSetOnActivityResultCallback(new v9() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI$$b
                    @Override // com.tencent.mm.ui.qc
                    public final void mmOnActivityResult(int i27, int i28, Intent intent12) {
                        int i29 = WxaLiteAppApiProxyUI.f135671e;
                        WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135674d;
                        wxaLiteAppApiProxyUI.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "startActivityForResult: %d %d", Integer.valueOf(i27), Integer.valueOf(i28));
                        HashMap map18 = vz2.j.N;
                        int i36 = intExtra17;
                        com.tencent.mm.plugin.lite.api.p pVar2 = (com.tencent.mm.plugin.lite.api.p) map18.get(Integer.valueOf(i36));
                        if (pVar2 != null) {
                            pVar2.s(i27, i28, intent12);
                            map18.remove(Integer.valueOf(i36));
                        }
                        wxaLiteAppApiProxyUI.finish();
                    }
                });
                return;
            default:
                return;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
    }
}
