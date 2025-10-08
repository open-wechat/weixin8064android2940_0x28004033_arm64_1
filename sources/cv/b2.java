package cv;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareActionResult;
import com.tencent.pigeon.biz.BizShareInfo;
import com.tencent.pigeon.biz.BizShareInfoType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import tw4.t4;

/* loaded from: classes7.dex */
public final class b2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f206185d;

    /* renamed from: e */
    public final /* synthetic */ BizShareInfo f206186e;

    /* renamed from: f */
    public final /* synthetic */ MMActivity f206187f;

    public b2(di5.l lVar, BizShareInfo bizShareInfo, MMActivity mMActivity) {
        this.f206185d = lVar;
        this.f206186e = bizShareInfo;
        this.f206187f = mMActivity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        MMActivity mMActivity = this.f206187f;
        BizShareInfo bizShareInfo = this.f206186e;
        if (itemId == 1) {
            di5.l lVar = this.f206185d;
            if (lVar != null) {
                lVar.invoke(new BizShareActionResult(1L, Boolean.TRUE));
            }
            Long shareType = bizShareInfo.getShareType();
            if (shareType != null && ((int) shareType.longValue()) == BizShareInfoType.TYPE_IMAGE.ordinal()) {
                e2 e2Var = e2.f206205a;
                if (bizShareInfo.getImgUrl() != null) {
                    e2Var.c(bizShareInfo.getImgUrl(), new p1(new WeakReference(mMActivity)));
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "doDownloadAndSendImgMsgToFriend img url is null", null);
                    return;
                }
            }
            e2 e2Var2 = e2.f206205a;
            HashMap map = new HashMap();
            map.put("url", bizShareInfo.getUrl());
            map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bizShareInfo.getTitle());
            map.put("img_url", bizShareInfo.getImgUrl());
            map.put("desc", bizShareInfo.getDesc());
            map.put("item_show_type", bizShareInfo.getItemShowType());
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 35);
            intent.putExtra("scene_from", 20);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("webview_params", map);
            oq4.l.w(mMActivity, ".ui.transmit.SelectConversationUI", intent, e2.f206206b, new r1(bizShareInfo, mMActivity));
            c9.a(bizShareInfo.getImgUrl());
            return;
        }
        if (menuItem.getItemId() == 2) {
            Long shareType2 = bizShareInfo.getShareType();
            if (shareType2 != null && ((int) shareType2.longValue()) == BizShareInfoType.TYPE_IMAGE.ordinal()) {
                e2 e2Var3 = e2.f206205a;
                if (bizShareInfo.getImgUrl() != null) {
                    e2Var3.c(bizShareInfo.getImgUrl(), new q1(new WeakReference(mMActivity), bizShareInfo));
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "doDownloadAndSendImgMsgToTimeline img url is null", null);
                    return;
                }
            }
            e2 e2Var4 = e2.f206205a;
            Intent intent2 = new Intent();
            intent2.putExtra("Ksnsupload_width", 640);
            intent2.putExtra("Ksnsupload_height", 640);
            intent2.putExtra("Ksnsupload_link", bizShareInfo.getUrl());
            intent2.putExtra("Ksnsupload_title", bizShareInfo.getTitle());
            intent2.putExtra("Ksnsupload_imgurl", bizShareInfo.getImgUrl());
            intent2.putExtra("ksnsupload_link_desc", bizShareInfo.getDesc());
            intent2.putExtra("Ksnsupload_source", 4);
            intent2.putExtra("Ksnsupload_type", 1);
            intent2.putExtra("sns_upload_is_show_dialog", true);
            intent2.putExtra("ShareUrlOpen", bizShareInfo.getUrl());
            intent2.putExtra("ShareUrlOriginal", bizShareInfo.getUrl());
            if (nt0.b2.E(bizShareInfo.getSrcUsername())) {
                intent2.putExtra("src_username", bizShareInfo.getSrcUsername());
                intent2.putExtra("src_displayname", bizShareInfo.getDisplayUsername());
            }
            nt0.i2 i2VarC = nt0.k2.d().c(nt0.k2.a(bizShareInfo.getMsgId()), true);
            Long itemShowType = bizShareInfo.getItemShowType();
            i2VarC.i("_DATA_CENTER_ITEM_SHOW_TYPE", itemShowType != null ? Integer.valueOf((int) itemShowType.longValue()) : null);
            i2VarC.i("_tmpl_webview_transfer_scene", 10);
            oq4.l.v(mMActivity, "com.tencent.mm.plugin.sns.ui.SnsUploadUI", intent2, e2.f206206b);
        }
    }
}
