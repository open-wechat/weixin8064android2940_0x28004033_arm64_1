package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class n3 implements s70.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134472d;

    public n3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134472d = iPCallRechargeUI;
    }

    @Override // s70.e
    public void e3(ArrayList arrayList) {
        IPCallRechargeUI iPCallRechargeUI = this.f134472d;
        zy2.g gVar = iPCallRechargeUI.f134188q;
        gVar.getClass();
        boolean z16 = x8.f182599a;
        gVar.f448227f = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.q3 q3Var = iPCallRechargeUI.f134197z;
        if (arrayList == null || arrayList.size() <= 0) {
            ProgressDialog progressDialog = iPCallRechargeUI.f134194w;
            if (progressDialog != null && progressDialog.isShowing()) {
                iPCallRechargeUI.f134194w.dismiss();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "[onQueryFinish] result=null", null);
            iPCallRechargeUI.f134184m = 10236;
            if (q3Var != null) {
                q3Var.sendEmptyMessage(1002);
                return;
            }
            return;
        }
        iPCallRechargeUI.f134180f = new String[arrayList.size()];
        iPCallRechargeUI.f134181g = new String[arrayList.size()];
        com.tencent.mm.pluginsdk.model.d3 d3Var = (com.tencent.mm.pluginsdk.model.d3) arrayList.get(0);
        if (d3Var.f178994f != 10232) {
            ProgressDialog progressDialog2 = iPCallRechargeUI.f134194w;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                iPCallRechargeUI.f134194w.dismiss();
            }
            iPCallRechargeUI.f134184m = d3Var.f178994f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "OnGoogleQueryFinish Product Failed Status:" + iPCallRechargeUI.f134184m, null);
            if (q3Var != null) {
                q3Var.sendEmptyMessage(1002);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "OnGoogleQueryFinish Product OK size=" + arrayList.size(), null);
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            com.tencent.mm.pluginsdk.model.d3 d3Var2 = (com.tencent.mm.pluginsdk.model.d3) it.next();
            iPCallRechargeUI.f134180f[i16] = new BigDecimal(d3Var2.f178993e).divide(new BigDecimal(1000000)).toString();
            iPCallRechargeUI.f134181g[i16] = d3Var2.f178992d;
            i16++;
        }
        if (iPCallRechargeUI.f134183i > 0) {
            String[] strArr = iPCallRechargeUI.f134181g;
            if (strArr.length > 0) {
                String str = strArr[0];
                if (!x8.K0(str) && !str.equals(iPCallRechargeUI.f134182h)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "remote currency:" + iPCallRechargeUI.f134182h + ",google wallet currency:" + str, null);
                    iPCallRechargeUI.K6(str);
                    return;
                }
            }
        }
        ProgressDialog progressDialog3 = iPCallRechargeUI.f134194w;
        if (progressDialog3 != null && progressDialog3.isShowing()) {
            iPCallRechargeUI.f134194w.dismiss();
        }
        if (q3Var != null) {
            q3Var.sendEmptyMessage(1002);
        }
    }
}
