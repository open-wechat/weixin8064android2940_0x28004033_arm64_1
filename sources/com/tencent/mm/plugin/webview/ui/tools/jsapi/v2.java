package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import dl.np;
import java.util.HashMap;

/* loaded from: classes.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RcptRecentAddrEvent f175353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175355f;

    public v2(y0 y0Var, RcptRecentAddrEvent rcptRecentAddrEvent, String str) {
        this.f175355f = y0Var;
        this.f175353d = rcptRecentAddrEvent;
        this.f175354e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        RcptRecentAddrEvent rcptRecentAddrEvent = this.f175353d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "JSOAUTH errCode[%s], isAccept[%s]", Integer.valueOf(rcptRecentAddrEvent.f51992h.f213687a), Boolean.valueOf(rcptRecentAddrEvent.f51992h.f213688b));
        np npVar = rcptRecentAddrEvent.f51992h;
        int i16 = npVar.f213687a;
        if (i16 == -119) {
            return;
        }
        String str = this.f175354e;
        y0 y0Var = this.f175355f;
        if (i16 != 0) {
            y0Var.j5(y0Var.f175433e, str + "fail", null);
            return;
        }
        if (!npVar.f213688b) {
            y0Var.j5(y0Var.f175433e, str + "cancel", null);
            return;
        }
        HashMap map = new HashMap();
        String strSubstring = rcptRecentAddrEvent.f51992h.f213689c;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        map.put("nationalCode", strSubstring);
        map.put("nationalCodeFull", rcptRecentAddrEvent.f51992h.f213689c);
        map.put("userName", rcptRecentAddrEvent.f51992h.f213691e);
        map.put("telNumber", rcptRecentAddrEvent.f51992h.f213690d);
        map.put("addressPostalCode", rcptRecentAddrEvent.f51992h.f213692f);
        map.put("proviceFirstStageName", rcptRecentAddrEvent.f51992h.f213693g);
        map.put("addressCitySecondStageName", rcptRecentAddrEvent.f51992h.f213694h);
        map.put("addressCountiesThirdStageName", rcptRecentAddrEvent.f51992h.f213695i);
        np npVar2 = rcptRecentAddrEvent.f51992h;
        String str2 = npVar2.f213696j;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = npVar2.f213697k;
        String str4 = (TextUtils.isEmpty(str2) || str3.startsWith(str2)) ? str3 : String.format("%s%s", str2, str3);
        map.put("addressStreetFourthStageName", str2);
        map.put("addressDetailInfo", str4);
        map.put("addressDetailInfoNew", str3);
        y0Var.j5(y0Var.f175433e, str + "ok", map);
    }
}
