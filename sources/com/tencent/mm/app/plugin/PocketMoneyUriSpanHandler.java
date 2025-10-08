package com.tencent.mm.app.plugin;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.autogen.events.ScrollChattingUIConversationListEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r1;
import dl.gt;
import kotlin.Metadata;
import pb0.s3;
import wk5.i0;
import wk5.n0;
import xp4.l3;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/app/plugin/PocketMoneyUriSpanHandler;", "Lcom/tencent/mm/app/plugin/URISpanHandlerSet$BaseUriSpanHandler;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class PocketMoneyUriSpanHandler extends URISpanHandlerSet.BaseUriSpanHandler {
    @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
    public int[] b() {
        return new int[]{73};
    }

    @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
    public l3 c(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String string = n0.q0(url).toString();
        if (!i0.x(string, "native://wcpay/pocketmoney", false, 2, null)) {
            string = null;
        }
        if (string != null) {
            return new l3(string, 73, null);
        }
        return null;
    }

    @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
    public boolean d(View view, l3 hrefInfo, com.tencent.mm.pluginsdk.ui.span.x xVar) {
        kotlin.jvm.internal.o.g(hrefInfo, "hrefInfo");
        if ((hrefInfo.f426039d == 73 ? hrefInfo : null) == null) {
            return false;
        }
        m2.j("PocketMoneyUriSpanHandler", "handle TYPE_POCKET_MONEY_MANAGER", null);
        String queryParameter = Uri.parse(hrefInfo.e()).getQueryParameter("paymsgid");
        if (queryParameter != null) {
            if (!(queryParameter.length() == 0)) {
                ((s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
                ue3.a aVar = new ue3.a();
                aVar.field_payMsgId = queryParameter;
                bv4.m mVarC = bv4.n0.c(se3.l.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((se3.l) mVarC).f355201d.get(aVar, new String[0]);
                long j16 = aVar.field_msgId;
                m2.j("PocketMoneyUriSpanHandler", "%s,find msg: %s", hrefInfo.e(), Long.valueOf(j16));
                if (j16 > 0) {
                    i8 i8VarN = sn0.g0.U0.n("talker-ignore", j16);
                    if ((i8VarN != null ? i8VarN.getMsgId() : 0L) <= 0) {
                        m2.j("PocketMoneyUriSpanHandler", "cannot find msg in msg storage!", null);
                        g().o();
                    } else {
                        ScrollChattingUIConversationListEvent scrollChattingUIConversationListEvent = new ScrollChattingUIConversationListEvent();
                        gt gtVar = scrollChattingUIConversationListEvent.f52089g;
                        gtVar.f212961b = j16;
                        gtVar.f212960a = i8VarN != null ? i8VarN.V0() : null;
                        scrollChattingUIConversationListEvent.e();
                    }
                } else {
                    m2.j("PocketMoneyUriSpanHandler", "handle MSpanConstants.Type.TYPE_POCKET_MONEY_MANAGER, cannot find local msg", null);
                    g().o();
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
    public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
        return false;
    }

    public final r1 g() {
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(a3.f181960a.getString(R.string.i0_));
        r1Var.k(a3.f181960a.getResources().getColor(R.color.f36137vo));
        r1Var.m(R.string.f48130fz1);
        r1Var.l(l.f51074a);
        return r1Var;
    }
}
