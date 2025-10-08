package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.widget.ListView;

/* loaded from: classes10.dex */
public class t3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134537d;

    public t3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134537d = iPCallRechargeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        IPCallRechargeUI iPCallRechargeUI = this.f134537d;
        y3 y3Var = iPCallRechargeUI.f134192u;
        if (y3Var != null) {
            y3Var.f134608d = null;
            y3Var.notifyDataSetChanged();
        }
        ListView listView = iPCallRechargeUI.f134191t;
        if (listView != null) {
            listView.setVisibility(4);
        }
        ProgressDialog progressDialog = iPCallRechargeUI.f134194w;
        if (progressDialog != null) {
            progressDialog.show();
        }
        iPCallRechargeUI.K6("");
    }
}
