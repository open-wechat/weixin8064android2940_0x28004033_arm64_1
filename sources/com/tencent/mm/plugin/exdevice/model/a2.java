package com.tencent.mm.plugin.exdevice.model;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public enum a2 {
    INSTANCE;


    /* renamed from: d */
    public ProgressDialog f93301d;

    /* renamed from: e */
    public boolean f93302e = false;

    /* renamed from: f */
    public boolean f93303f = false;

    /* renamed from: g */
    public WeakReference f93304g;

    a2() {
        long j16 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("exdevice_pref", 0).getLong(rg0.j1.b().h() + "", 0L);
        if (j16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "this user has update bound device, last time is %d", Long.valueOf(j16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "the user has not update bound device yet", null);
        }
    }

    public static void a(a2 a2Var, zv1.b bVar) {
        String str;
        a2Var.getClass();
        if (bVar == null || (str = bVar.field_connProto) == null) {
            return;
        }
        if (str.contains("1") || bVar.field_connProto.contains("3")) {
            l3.fa().b(bVar.field_mac);
        }
    }

    public boolean c(boolean z16) {
        if (this.f93302e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "Getting bound device now, just leave", null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("exdevice_pref", 0).getLong(rg0.j1.b().h() + "", 0L);
        if (z16 || jCurrentTimeMillis - j16 >= 86400000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "GetBoundHardDevices not now pp", null);
        return false;
    }

    public boolean d(boolean z16) {
        if (this.f93303f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "Getting bound iotDevice now, just leave", null);
            return false;
        }
        if (z16) {
            return true;
        }
        if (System.currentTimeMillis() - r4.H("exdevice_kv").getLong(rg0.j1.b().h() + "_iot", 0L) >= 86400000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "GetBoundHardIotDevices not now", null);
        return false;
    }

    public void e(Context context, z1 z1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "startGetBoundHardDevices", null);
        if (this.f93302e) {
            if (this.f93304g == null) {
                this.f93304g = new WeakReference(z1Var);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "getting bound device now, just leave", null);
            return;
        }
        h2 h2Var = new h2(1);
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            ProgressDialog progressDialog = this.f93301d;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f93301d.dismiss();
                this.f93301d = null;
            }
            boolean z16 = false;
            try {
                ArrayList arrayList = LauncherUI.f185233z;
                if (!LauncherUI.class.isInstance(context)) {
                    int i16 = ChattingUI.f186630p;
                    if (!ChattingUI.class.isInstance(context)) {
                        int i17 = BaseConversationUI.f194345e;
                        if (!BaseConversationUI.class.isInstance(context)) {
                            z16 = true;
                        }
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.GetBoundDeviceLogic", th6, "", new Object[0]);
            }
            if (z16) {
                this.f93301d = tw4.e1.Q(context, context.getString(R.string.yv), context.getString(R.string.i_b), true, true, new w1(this, h2Var, z1Var));
            }
        }
        this.f93304g = new WeakReference(z1Var);
        rg0.j1.n().f345592b.g(h2Var);
        this.f93302e = true;
    }

    public void h() {
        if (this.f93303f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "getting iot device now, just leave", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "startGetUserBindIotDevices", null);
        rg0.j1.n().f345592b.c(6693);
        rg0.j1.n().f345592b.g(new j2());
        this.f93303f = true;
    }

    public void i(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "update get bound hard device time : %d", Long.valueOf(j16));
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("exdevice_pref", 0).edit().putLong(rg0.j1.b().h() + "", j16).commit();
    }
}
