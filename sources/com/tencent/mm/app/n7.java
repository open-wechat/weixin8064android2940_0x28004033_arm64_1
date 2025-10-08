package com.tencent.mm.app;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.autogen.events.OtherLogoutEvent;
import com.tencent.mm.plugin.report.service.IKVReportNotify;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.AccountDeletedAlphaAlertUI;
import com.tencent.mm.ui.tools.NewTaskUI;
import dl.ij;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class n7 implements com.tencent.mm.modelbase.u0, IKVReportNotify, com.tencent.mm.modelbase.a3, nt0.q {

    /* renamed from: g */
    public static boolean f50964g;

    /* renamed from: h */
    public static boolean f50965h;

    /* renamed from: i */
    public static int f50966i;

    /* renamed from: n */
    public static ql.z f50968n;

    /* renamed from: o */
    public static int f50969o;

    /* renamed from: p */
    public static long f50970p;

    /* renamed from: d */
    public com.tencent.mm.storage.j7 f50971d;

    /* renamed from: e */
    public nt0.l7 f50972e;

    /* renamed from: f */
    public static final n7 f50963f = new n7();

    /* renamed from: m */
    public static final StringBuilder f50967m = new StringBuilder();

    public static void a(String str) {
        try {
            int iL = (int) com.tencent.mm.vfs.w6.l(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "checkApkExternal, fileSize = %s", Integer.valueOf(iL));
            if (iL < 8) {
                return;
            }
            yj.a aVarA = yj.a.a(com.tencent.mm.vfs.w6.O(str, iL - 8, 8));
            if (aVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "checkApkExternal, header null", null);
                return;
            }
            int i16 = aVarA.f437123a;
            if ((i16 + 8) - 8 < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "checkApkExternal header wrong", null);
            } else {
                new yj.c().parseFrom(com.tencent.mm.vfs.w6.O(str, (iL - ((i16 + 8) - 8)) - 8, (i16 + 8) - 8));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "checkApkExternal, check ok", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WorkerProfile", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "Exception in checkApkExternal, %s", e16.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(int r13) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.n7.b(int):void");
    }

    @Override // com.tencent.mm.plugin.report.service.IKVReportNotify
    public void onReportKVDataReady(byte[] bArr, byte[] bArr2, int i16) {
        bo.e.b("WorkerProfile", new m7(this, i16, bArr2));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "onSceneEnd dkwt type:%d [%d,%d,%s]", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 3 && i17 == -1) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "getStack([ %s ]), ThreadID: %s", new com.tencent.mm.sdk.platformtools.c4(), Long.valueOf(Thread.currentThread().getId()));
        }
        if (i16 == 4 && i17 == -3002) {
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "summerdiz -3002 but errMsg is null", null);
                return;
            }
            String strSubstring = str.startsWith("autoauth_errmsg_") ? str.substring(16) : str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "summerdiz MM_ERR_IDCDISASTER -3002 errStr:%s", strSubstring);
            BroadcastEvent broadcastEvent = new BroadcastEvent();
            dl.e1 e1Var = broadcastEvent.f51360g;
            e1Var.f212672a = 4;
            e1Var.f212673b = strSubstring;
            broadcastEvent.e();
            return;
        }
        if (rg0.j1.a() && i16 == 4 && ((i17 == -6 || i17 == -310 || i17 == -311) && str != null && str.startsWith("autoauth_errmsg_"))) {
            if (NewTaskUI.f196890m != null) {
                return;
            }
            Intent intent = new Intent();
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, NewTaskUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/WorkerProfile", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/WorkerProfile", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (n1Var.getType() != 701 && n1Var.getType() != 702 && n1Var.getType() != 126 && n1Var.getType() != 252 && n1Var.getType() != 763 && n1Var.getType() != 138) {
            if (i16 == 4 && i17 == -213) {
                rg0.j1.i().f345517e.getClass();
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("system_config_prefs");
                r4VarH.x("default_uin_timely", 0);
                r4VarH.C("has_uin_timely", true);
                OtherLogoutEvent otherLogoutEvent = new OtherLogoutEvent();
                otherLogoutEvent.f51951g.getClass();
                otherLogoutEvent.e();
            }
            if (i16 == 4) {
                if (i17 == -100 || i17 == -2023) {
                    rg0.j1.i().f345517e.getClass();
                    com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("system_config_prefs");
                    r4VarH2.x("default_uin_timely", 0);
                    r4VarH2.C("has_uin_timely", true);
                    OtherLogoutEvent otherLogoutEvent2 = new OtherLogoutEvent();
                    otherLogoutEvent2.f51951g.getClass();
                    otherLogoutEvent2.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 4 || i17 != -213) {
            if (i16 == 4) {
                if (i17 == -100 || i17 == -2023) {
                    rg0.j1.i().f345517e.getClass();
                    com.tencent.mm.sdk.platformtools.r4 r4VarH3 = com.tencent.mm.sdk.platformtools.r4.H("system_config_prefs");
                    r4VarH3.x("default_uin_timely", 0);
                    r4VarH3.C("has_uin_timely", true);
                    LogoutEvent logoutEvent = new LogoutEvent();
                    ij ijVar = logoutEvent.f51831g;
                    ijVar.getClass();
                    ijVar.f213154a = 1;
                    logoutEvent.e();
                    return;
                }
                return;
            }
            return;
        }
        rg0.j1.i().f345517e.getClass();
        com.tencent.mm.sdk.platformtools.r4 r4VarH4 = com.tencent.mm.sdk.platformtools.r4.H("system_config_prefs");
        r4VarH4.x("default_uin_timely", 0);
        r4VarH4.C("has_uin_timely", true);
        LogoutEvent logoutEvent2 = new LogoutEvent();
        ij ijVar2 = logoutEvent2.f51831g;
        ijVar2.getClass();
        ijVar2.f213154a = 3;
        logoutEvent2.e();
        if (AccountDeletedAlphaAlertUI.f196737e != null) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, AccountDeletedAlphaAlertUI.class).addFlags(268435456);
        intent2.putExtra("errmsg", str);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/app/WorkerProfile", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/app/WorkerProfile", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
