package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Bundle;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mt;
import java.util.Iterator;
import nt0.b2;
import rn0.d1;
import rn0.e1;
import ww.w0;

/* loaded from: classes7.dex */
class v implements com.tencent.mm.ipcinvoker.j {
    private v() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("editText", "");
        rn0.q qVar = new rn0.q();
        qVar.f347423f = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        qVar.f347435i = bundle.getInt("type");
        qVar.f347430g2 = bundle.getString("appbrandUsername");
        qVar.f347434h2 = bundle.getString("appbrandAppId");
        qVar.f347438i2 = bundle.getInt("appbrandType");
        qVar.I1 = bundle.getString("publisherId");
        qVar.f347499y = bundle.getString("thumburl");
        qVar.f347439j = bundle.getString("url");
        qVar.f347487v = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        qVar.f347491w = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        rn0.a aVar = new rn0.a();
        aVar.f347175o = bundle.getInt("appbrandTradingGuaranteeFlag");
        aVar.f347176p = bundle.getInt("showRelievedBuyFlag");
        aVar.f347179s = bundle.getInt("showFinancialLicenseFlag");
        aVar.L = bundle.getInt("wxaTradeCommentScore", 0);
        qVar.f(aVar);
        Iterator<String> it = bundle.getStringArrayList("toUserList").iterator();
        while (it.hasNext()) {
            String next = it.next();
            m2.j("MicroMsg.ShareSpecificWeapp", "sendAppMsg, username=" + next, null);
            if (!x8.K0(string)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = next;
                mtVar.f213612b = string;
                mtVar.f213613c = b2.A(next);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            e1 e1VarA = d1.a();
            String string2 = bundle.getString("appbrandAppId");
            String string3 = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            ((w0) e1VarA).getClass();
            t0.I(qVar, string2, string3, next, null, null);
        }
    }
}
