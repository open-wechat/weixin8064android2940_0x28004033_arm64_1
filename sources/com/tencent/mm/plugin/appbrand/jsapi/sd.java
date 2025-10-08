package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes6.dex */
final class sd extends com.tencent.mm.plugin.appbrand.ipc.v {
    private sd() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "IPCSendToFriendEmojiRequest request instance not valid", null);
            return;
        }
        String strX0 = ((JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest) appBrandProxyUIProcessTask$ProcessRequest).f74223d;
        IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(com.tencent.mm.vfs.w6.q(strX0));
        if (iEmojiInfoGa == null) {
            iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).da(com.tencent.mm.sdk.platformtools.a3.f181960a, strX0));
        }
        long jL = iEmojiInfoGa == null ? 0L : com.tencent.mm.vfs.w6.l(((EmojiInfo) iEmojiInfoGa).X0());
        if (iEmojiInfoGa != null) {
            strX0 = ((EmojiInfo) iEmojiInfoGa).X0();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean z16 = (com.tencent.mm.sdk.platformtools.x.F(strX0, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
        if (jL > ho.c.a() || z16) {
            tw4.e1.x(getActivityContext(), getString(R.string.bvm), "", getString(R.string.f48130fz1), null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", iEmojiInfoGa != null ? ((EmojiInfo) iEmojiInfoGa).getMd5() : "");
            intent.putExtra("Retr_Msg_Type", 5);
            intent.putExtra("Retr_MsgImgScene", 1);
            intent.putExtra("content_type_forward_to_wework", 14);
            oq4.l.u(getActivityContext(), ".ui.transmit.MsgRetransmitUI", intent, null);
        }
        finishProcess(null);
    }
}
