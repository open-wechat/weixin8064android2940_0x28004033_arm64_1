package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;

/* loaded from: classes6.dex */
public class kd implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wc f76565a;

    public kd(wc wcVar) {
        this.f76565a = wcVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "sendToFriend path:%s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.c(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new jd(this, str));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "sendToFriend as emoji", null);
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest = new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest();
        jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest.f74223d = str;
        Context context = this.f76565a.f78794c.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCSendToFriendEmojiRequest, null, null);
    }
}
