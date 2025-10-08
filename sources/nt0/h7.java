package nt0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h7 {
    public static void a(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null) {
            d3Var = new com.tencent.mm.storage.d3();
        }
        if (((int) d3Var.f61774x2) == 0 || !d3Var.u2()) {
            d3Var.c2("filehelper");
            d3Var.Q2();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HardCodeHelper", "filehelper setContact!", null);
            d3Var.W2(3);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().l0(d3Var);
        }
    }

    public static void c(com.tencent.mm.storage.d3 d3Var) {
        String strH1 = d3Var.h1();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (strH1.equals("qqsync")) {
            d3Var.U1(context.getString(R.string.fve));
            d3Var.W1(context.getString(R.string.fvf));
            d3Var.X1(context.getString(R.string.fvg));
        }
        if (strH1.equals("floatbottle")) {
            d3Var.U1(context.getString(R.string.ftv));
            d3Var.W1(context.getString(R.string.ftw));
            d3Var.X1(context.getString(R.string.ftx));
        }
        if (strH1.equals("shakeapp")) {
            d3Var.U1(context.getString(R.string.fvl));
            d3Var.W1(context.getString(R.string.fvm));
            d3Var.X1(context.getString(R.string.fvn));
        }
        if (strH1.equals("lbsapp")) {
            d3Var.U1(context.getString(R.string.fui));
            d3Var.W1(context.getString(R.string.fuj));
            d3Var.X1(context.getString(R.string.fuk));
        }
        if (strH1.equals("medianote")) {
            d3Var.U1(context.getString(R.string.fur));
            d3Var.W1(context.getString(R.string.fus));
            d3Var.X1(context.getString(R.string.fut));
        }
        if (strH1.equals("newsapp")) {
            d3Var.U1(context.getString(R.string.fvh));
            d3Var.W1(context.getString(R.string.fvi));
            d3Var.X1(context.getString(R.string.fvj));
        }
        if (strH1.equals("facebookapp")) {
            d3Var.U1(context.getString(R.string.fu7));
            d3Var.W1(context.getString(R.string.fu8));
            d3Var.X1(context.getString(R.string.fu9));
        }
        if (strH1.equals("qqfriend")) {
            d3Var.U1(context.getString(R.string.fv9));
            d3Var.W1(context.getString(R.string.fv_));
            d3Var.X1(context.getString(R.string.fva));
        }
        if (strH1.equals("masssendapp")) {
            d3Var.U1(context.getString(R.string.fuo));
            d3Var.W1(context.getString(R.string.fup));
            d3Var.X1(context.getString(R.string.fuq));
        }
        if (strH1.equals("feedsapp")) {
            d3Var.U1(context.getString(R.string.fu_));
            d3Var.W1(context.getString(R.string.fua));
            d3Var.X1(context.getString(R.string.fub));
        }
        if (strH1.equals("fmessage")) {
            d3Var.U1(context.getString(R.string.fuc));
            d3Var.W1(context.getString(R.string.fud));
            d3Var.X1(context.getString(R.string.fue));
        }
        if (strH1.equals("voipapp")) {
            d3Var.U1(context.getString(R.string.fvr));
            d3Var.W1(context.getString(R.string.fvs));
            d3Var.X1(context.getString(R.string.fvt));
        }
        if (strH1.equals("officialaccounts")) {
            d3Var.U1(context.getString(R.string.fuz));
            d3Var.W1(context.getString(R.string.fv0));
            d3Var.X1(context.getString(R.string.fv1));
        }
        if (strH1.equals("service_officialaccounts")) {
            d3Var.U1(context.getString(R.string.msy));
            d3Var.W1(context.getString(R.string.msz));
            d3Var.X1(context.getString(R.string.mt0));
        }
        if (strH1.equals("findersayhisessionholder")) {
            d3Var.U1(context.getString(R.string.fv2));
            d3Var.W1(context.getString(R.string.fv3));
            d3Var.X1(context.getString(R.string.fv4));
        }
        if (strH1.equals("helper_entry")) {
            d3Var.U1(context.getString(R.string.fuf));
            d3Var.W1(context.getString(R.string.fug));
            d3Var.X1(context.getString(R.string.fuh));
        }
        if (strH1.equals("cardpackage")) {
            d3Var.U1(context.getString(R.string.fty));
            d3Var.W1(context.getString(R.string.ftz));
            d3Var.X1(context.getString(R.string.fu0));
        }
        if (strH1.equals("voicevoipapp")) {
            d3Var.U1(context.getString(R.string.fvu));
            d3Var.W1(context.getString(R.string.fvv));
            d3Var.X1(context.getString(R.string.fvw));
        }
        if (strH1.equals("voiceinputapp")) {
            d3Var.U1(context.getString(R.string.fvo));
            d3Var.W1(context.getString(R.string.fvp));
            d3Var.X1(context.getString(R.string.fvq));
        }
        if (strH1.equals("qqmail")) {
            d3Var.U1(context.getString(R.string.fvb));
            d3Var.W1(context.getString(R.string.fvc));
            d3Var.X1(context.getString(R.string.fvd));
        }
        if (strH1.equals("gh_051d9102de63")) {
            d3Var.U1(context.getString(R.string.nvx));
            d3Var.W1(context.getString(R.string.nvy));
            d3Var.X1(context.getString(R.string.nvz));
        }
        if (strH1.equals("linkedinplugin")) {
            d3Var.U1(context.getString(R.string.ful));
            d3Var.W1(context.getString(R.string.fum));
            d3Var.X1(context.getString(R.string.fun));
        }
        if (strH1.equals("notifymessage")) {
            d3Var.U1(context.getString(R.string.fuw));
            d3Var.W1(context.getString(R.string.fux));
            d3Var.X1(context.getString(R.string.fuy));
        }
        if (strH1.equals("appbrandcustomerservicemsg")) {
            d3Var.U1(context.getString(R.string.ftp));
            d3Var.W1(context.getString(R.string.ftq));
            d3Var.X1(context.getString(R.string.ftr));
        }
        if (strH1.equals("conversationboxservice")) {
            d3Var.U1(context.getString(R.string.fu1));
            d3Var.W1(context.getString(R.string.fu2));
            d3Var.X1(context.getString(R.string.fu3));
        }
        if (strH1.equals("downloaderapp")) {
            d3Var.U1(context.getString(R.string.fu4));
            d3Var.W1(context.getString(R.string.fu5));
            d3Var.X1(context.getString(R.string.fu6));
        }
        if (strH1.equals("appbrand_notify_message")) {
            d3Var.U1(context.getString(R.string.fts));
            d3Var.W1(context.getString(R.string.ftt));
            d3Var.X1(context.getString(R.string.ftu));
        }
        if (strH1.equals("opencustomerservicemsg")) {
            d3Var.U1(context.getString(R.string.fv5));
            d3Var.W1(context.getString(R.string.fv6));
            d3Var.X1(context.getString(R.string.fv7));
        }
    }

    public final int b(boolean z16, String str, boolean z17) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            d3VarN = new com.tencent.mm.storage.d3();
        }
        if (((int) d3VarN.f61774x2) != 0) {
            if (!z16) {
                return 3;
            }
            d3VarN.V2();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(str, d3VarN);
            return 2;
        }
        d3VarN.c2(str);
        d3VarN.Q2();
        c(d3VarN);
        d3VarN.W2(z17 ? 4 : 3);
        d3VarN.V2();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(d3VarN);
        return 1;
    }
}
