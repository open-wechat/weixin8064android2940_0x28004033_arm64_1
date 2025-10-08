package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class u0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134542a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(IPCallContactUI iPCallContactUI, Looper looper) {
        super(looper);
        this.f134542a = iPCallContactUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        IPCallContactUI iPCallContactUI = this.f134542a;
        if (i16 != 1) {
            if (i16 == 2) {
                if (iPCallContactUI.f134082h.getCount() == 0) {
                    iPCallContactUI.f134087p.setVisibility(0);
                } else {
                    iPCallContactUI.f134087p.setVisibility(8);
                }
                if (iPCallContactUI.f134082h.getCount() == 0 || !iPCallContactUI.f134094w) {
                    return;
                }
                iPCallContactUI.f134082h.notifyDataSetChanged();
                return;
            }
            return;
        }
        ProgressDialog progressDialog = iPCallContactUI.f134080f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        iPCallContactUI.f134083i.setVisibility(0);
        w wVar = iPCallContactUI.f134082h;
        HashMap map = bz2.b.f18723b;
        wVar.getClass();
        w.f134570x = map;
        iPCallContactUI.f134082h.q();
        iPCallContactUI.f134082h.notifyDataSetChanged();
        iPCallContactUI.f134081g.invalidateViews();
        iPCallContactUI.f134085n.setAddressCount(iPCallContactUI.f134082h.getCount());
        if (com.tencent.mm.plugin.ipcall.c.f133966e == null) {
            com.tencent.mm.plugin.ipcall.c.f133966e = new com.tencent.mm.plugin.ipcall.c();
        }
        com.tencent.mm.plugin.ipcall.c.f133966e.a();
    }
}
