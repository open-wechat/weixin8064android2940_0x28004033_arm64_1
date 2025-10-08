package s93;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.x2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import wq4.ao0;
import wq4.gx6;

/* loaded from: classes6.dex */
public abstract class d {
    public static void a(Intent intent, ao0 ao0Var) {
        if (ao0Var == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("app_type", ao0Var.getString(8));
        bundle.putString("app_media_id", ao0Var.getString(9));
        bundle.putLong("app_msg_id", ao0Var.getLong(10));
        bundle.putBoolean("app_show_share", ao0Var.getBoolean(11));
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, ao0Var.getInteger(12));
        bundle.putString("msg_talker", ao0Var.getString(30));
        intent.putExtras(bundle);
    }

    public static void b(Intent intent, gx6 gx6Var) {
        if (gx6Var == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, gx6Var.getString(4));
        bundle.putString("webpageTitle", gx6Var.getString(5));
        bundle.putBoolean("hide_option_menu", gx6Var.getBoolean(6));
        bundle.putBoolean("translate_webview", gx6Var.getBoolean(7));
        bundle.putString("srcUsername", gx6Var.getString(8));
        bundle.putString("srcDisplayname", gx6Var.getString(9));
        bundle.putInt("mode", gx6Var.getInteger(10));
        bundle.putString("KTemplateId", gx6Var.getString(11));
        bundle.putString("KPublisherId", gx6Var.getString(12));
        bundle.putInt("KOpenArticleSceneFromScene", gx6Var.getInteger(13));
        bundle.putInt(x2.f199138g, gx6Var.getInteger(14));
        bundle.putInt("pay_channel", gx6Var.getInteger(15));
        bundle.putInt("key_download_restrict", gx6Var.getInteger(16));
        bundle.putInt("key_wallet_region", gx6Var.getInteger(17));
        bundle.putString("key_function_id", gx6Var.getString(18));
        bundle.putInt(x2.f199141j, gx6Var.getInteger(19));
        bundle.putInt("geta8key_scene", gx6Var.getInteger(20));
        bundle.putString("ad_ux_info_for_jsapi_pay", gx6Var.getString(25));
        bundle.putBoolean("key_menu_hide_expose", gx6Var.getBoolean(26));
        bundle.putString("webviewCurrentProcess", gx6Var.getString(27));
        bundle.putString("rawUrl", gx6Var.getString(1));
        intent.putExtras(bundle);
    }
}
