package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cy1.h;
import h65.j;
import iw1.c0;
import iw1.e0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wk5.n0;
import wq4.jo5;
import wq4.ko5;
import wq4.ks4;

/* loaded from: classes14.dex */
public final class b {
    public b(i iVar) {
    }

    public final String a(String session) {
        o.g(session, "session");
        if (session.length() <= 3) {
            return session;
        }
        if (n0.y(session, "_", false)) {
            return (String) n0.b0(session, new String[]{"_"}, false, 0, 6, null).get(0);
        }
        String strSubstring = session.substring(0, 3);
        o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean b() {
        if (!ex1.a.d()) {
            m2.j("HABBYGE-MALI.HellKSessionConfig", "HellSessionMonitor monitor, fetchHellhoundConfig: FALSE", null);
            return true;
        }
        d.a().getClass();
        ko5 ko5VarA = cy1.b.a();
        if ((ko5VarA == null ? true : ko5VarA.f403313d) || fx1.b.i() == 0) {
            m2.j("HABBYGE-MALI.HellKSessionConfig", "HellSessionMonitor monitor FALSE", null);
            return true;
        }
        if (ex1.a.e()) {
            return false;
        }
        m2.j("HABBYGE-MALI.HellKSessionConfig", "HellSessionMonitor monitor, close !!!", null);
        return true;
    }

    public final String c() {
        ks4 ks4VarE = cy1.c.e();
        String str = ks4VarE == null ? null : ks4VarE.f403407d;
        if (str == null) {
            return null;
        }
        return a(str);
    }

    public final String d(int i16) {
        d.a().getClass();
        ko5 ko5VarA = cy1.b.a();
        if (ko5VarA == null) {
            return e(i16);
        }
        if (ko5VarA.f403313d) {
            m2.e("HABBYGE-MALI.HellKSessionConfig", "getRealChatSid, configCloud.isDel", null);
            return "-1";
        }
        Iterator it = ko5VarA.f403316g.iterator();
        while (it.hasNext()) {
            jo5 jo5Var = (jo5) it.next();
            if (jo5Var != null) {
                m2.j("HABBYGE-MALI.HellKSessionConfig", "getRealChatSid, chatConfig.expect=" + jo5Var.f402588g, null);
                if (x8.O(jo5Var.f402588g, -1) == i16) {
                    String sid = jo5Var.f402585d;
                    o.f(sid, "sid");
                    return sid;
                }
            }
        }
        return e(i16);
    }

    public final String e(int i16) {
        String str = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 5 ? "-1" : "112" : "111" : "103" : "102" : "101";
        m2.j("HABBYGE-MALI.HellKSessionConfig", "getRealChatSidLocal: ".concat(str), null);
        return str;
    }

    public final String f(String str, String str2, List list) {
        String str3;
        String strH = fx1.b.h(str);
        String strH2 = fx1.b.h(str2);
        m2.j("HABBYGE-MALI.HellKSessionConfig", "getSessionIdLocal: " + strH + ", " + strH2, null);
        if ((o.b("ChattingUI", str2) || o.b("ChattingUIFragment", str2)) && (o.b("MainUI", strH) || TextUtils.isEmpty(strH))) {
            m2.j("HABBYGE-MALI.HellKSessionConfig", "getSidId: 999", null);
            return "999";
        }
        if (o.b("WebViewUI", strH2) && ((o.b("FindMoreFriendsUI", strH) || o.b("MainUI", strH) || o.b("AddressUIFragment", strH) || o.b("MvvmAddressUIFragment", strH)) && ky1.b.f294550c)) {
            return "148";
        }
        if (o.b("BaseScanUI", strH2)) {
            if (iy1.b.f275084b) {
                return "124";
            }
            if (ky1.b.f294548a) {
                return "109";
            }
        }
        if (list == null || list.isEmpty()) {
            for (h hVar : c.f94239b) {
                if (TextUtils.isEmpty(strH)) {
                    return null;
                }
                if (o.b(strH, hVar.f206829b)) {
                    Iterator it = hVar.f206830c.iterator();
                    while (it.hasNext()) {
                        if (o.b(strH2, (String) it.next())) {
                            String str4 = hVar.f206828a;
                            return o.b(str4, "109") ? ky1.b.f294548a ? "109" : "124" : (o.b(str4, "105") || o.b(str4, "131")) ? iy1.b.f275083a ? "131" : "105" : str4;
                        }
                    }
                }
            }
        } else {
            boolean z16 = false;
            int i16 = 0;
            for (h hVar2 : c.f94239b) {
                if (TextUtils.isEmpty(strH)) {
                    return null;
                }
                if (o.b(strH, hVar2.f206829b)) {
                    Iterator it5 = hVar2.f206830c.iterator();
                    while (true) {
                        boolean zHasNext = it5.hasNext();
                        str3 = hVar2.f206828a;
                        if (!zHasNext) {
                            break;
                        }
                        String str5 = (String) it5.next();
                        if (z16) {
                            if (i16 >= list.size()) {
                                return str3;
                            }
                            int i17 = i16 + 1;
                            if (!o.b(str5, list.get(i16))) {
                                z16 = false;
                                i16 = 0;
                                break;
                            }
                            i16 = i17;
                        } else {
                            if (!o.b(strH2, str5)) {
                                break;
                            }
                            z16 = true;
                            i16 = 0;
                        }
                    }
                    if (z16) {
                        return str3;
                    }
                }
            }
        }
        return null;
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (n0.y(str, ".", false)) {
            if (o.b(str, "com.tencent.mm.ui.conversation.MainUI")) {
                return "0";
            }
            return o.b(str, "com.tencent.mm.ui.contact.AddressUI.AddressUIFragment") ? true : o.b(str, "com.tencent.mm.ui.contact.address.MvvmAddressUIFragment") ? "1" : o.b(str, "com.tencent.mm.ui.FindMoreFriendsUI") ? "2" : o.b(str, "com.tencent.mm.ui.MoreTabUI") ? "3" : str;
        }
        if (o.b(str, "MainUI")) {
            return "0";
        }
        return o.b(str, "AddressUIFragment") ? true : o.b(str, "MvvmAddressUIFragment") ? "1" : o.b(str, "FindMoreFriendsUI") ? "2" : o.b(str, "MoreTabUI") ? "3" : str;
    }

    public final boolean h(String str) {
        return o.b("101", str) || o.b("102", str) || o.b("103", str) || o.b("111", str) || o.b("112", str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean i(String str) {
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    return false;
                }
                break;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                if (str.equals("1")) {
                    return false;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    return false;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    return false;
                }
                break;
        }
        return fx1.b.q(str);
    }

    public final boolean j() {
        if (c.f94241d == null) {
            c.f94241d = Boolean.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_hell_finder_report_open_fix_logic_config, true));
            m2.j("HABBYGE-MALI.HellKSessionConfig", "open fix 19943 game report logic = [" + c.f94241d + ']', null);
        }
        Boolean bool = c.f94241d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean k() {
        if (c.f94242e == null) {
            c.f94242e = Boolean.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_hell_finder_report_open_fix_share_and_finder_home, false));
            m2.j("HABBYGE-MALI.HellKSessionConfig", "open fix 19943 isOpenFixFinderHomeMultiTask = [" + c.f94242e + ']', null);
        }
        Boolean bool = c.f94242e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean l() {
        if (c.f94245h == null) {
            c.f94245h = Boolean.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_hell_finder_report_open_fix_other_page_enter_multi_task, false));
            m2.j("HABBYGE-MALI.HellKSessionConfig", "open fix 19943 isOpenFixFinderOtherPageMultiEnterTask = [" + c.f94245h + ']', null);
        }
        Boolean bool = c.f94245h;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final h65.b m(String str) {
        if (str == null || o.i(str.length(), 4) <= 0) {
            return null;
        }
        List listB0 = n0.b0(str, new String[]{"_"}, false, 0, 6, null);
        if (o.i(listB0.size(), 2) != 0) {
            return null;
        }
        return j.c(listB0.get(0), listB0.get(1));
    }
}
