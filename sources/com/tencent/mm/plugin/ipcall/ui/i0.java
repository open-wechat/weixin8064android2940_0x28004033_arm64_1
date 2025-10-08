package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes3.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134380d;

    public i0(m0 m0Var) {
        this.f134380d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue = ((Boolean) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IPCALL_ADDRESS_ACCOUNT_SHOW_REDDOT_BOOLEAN, Boolean.FALSE)).booleanValue();
        m0 m0Var = this.f134380d;
        if (zBooleanValue) {
            m0Var.f134463j.setVisibility(0);
        } else {
            m0Var.f134463j.setVisibility(8);
        }
        String str = (String) n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_STRING, "");
        String str2 = (String) n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_ADDRESS_ACCOUNT_ACTIVITY_STRING, "");
        if (!x8.K0(str)) {
            m0Var.f134462i.setText(str);
            m0Var.f134461h.setVisibility(0);
        } else if (x8.K0(str2)) {
            m0Var.f134462i.setText("");
            m0Var.f134461h.setVisibility(8);
        } else {
            m0Var.f134462i.setText(str2);
            m0Var.f134461h.setVisibility(0);
        }
    }
}
