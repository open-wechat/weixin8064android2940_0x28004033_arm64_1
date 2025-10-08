package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class rd implements d9 {

    /* renamed from: c, reason: collision with root package name */
    public static final ht4.t0 f190100c = new od();

    /* renamed from: a, reason: collision with root package name */
    public final Context f190101a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f190102b = new HashMap();

    public rd(Context context) {
        this.f190101a = context;
    }

    @Override // com.tencent.mm.ui.chatting.d9
    public void a(Bundle bundle) {
        Uri.parse(bundle.getString(ConstantsAPI.CONTENT)).getQueryParameter("appid");
        ShowMessageFromWX.Resp resp = new ShowMessageFromWX.Resp(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WXAppMessageShower", "handleResp, errCode = " + resp.errCode + ", type = " + resp.getType(), null);
        Map map = this.f190102b;
        if (((ShowMessageFromWX.Req) ((HashMap) map).get(resp.transaction)) != null) {
            ((HashMap) map).remove(resp.transaction);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WXAppMessageShower", "invalid resp, check transaction failed, transaction=" + resp.transaction, null);
        }
    }
}
