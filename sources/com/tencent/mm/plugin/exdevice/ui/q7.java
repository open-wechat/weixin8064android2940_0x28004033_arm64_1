package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.c06;
import wq4.n70;

/* loaded from: classes7.dex */
public final class q7 extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ SportHistoryUI f94089a;

    public q7(SportHistoryUI sportHistoryUI) {
        this.f94089a = sportHistoryUI;
    }

    @Override // s65.m0
    public boolean d() {
        return false;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        String str;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                f7 f7Var = obj instanceof f7 ? (f7) obj : null;
                if (f7Var != null) {
                    SportHistoryUI sportHistoryUI = this.f94089a;
                    n70 n70Var = f7Var.f93914e;
                    Iterator it5 = SportHistoryUI.L6(sportHistoryUI, n70Var).iterator();
                    while (it5.hasNext()) {
                        for (c06 sportRecord : (LinkedList) it5.next()) {
                            AppCompatActivity context = sportHistoryUI.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            dw1.e0 e0Var = (dw1.e0) d05.z.f207384a.a(context).a(dw1.e0.class);
                            String userName = sportHistoryUI.f93846h;
                            int i16 = n70Var.f405444d;
                            e0Var.getClass();
                            kotlin.jvm.internal.o.g(userName, "userName");
                            kotlin.jvm.internal.o.g(sportRecord, "sportRecord");
                            AppCompatActivity activity = e0Var.getActivity();
                            kotlin.jvm.internal.o.g(activity, "activity");
                            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(pz4.r0.class);
                            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                            pz4.r0 r0Var = (pz4.r0) c1VarA;
                            String str2 = sportRecord.f396037e;
                            String str3 = str2 == null || str2.length() == 0 ? i16 + "appId:" + sportRecord.f396036d : i16 + "appName:" + sportRecord.f396037e;
                            if (!r0Var.C3().contains(str3)) {
                                int i17 = sportRecord.f396044o;
                                ew1.c cVar = ew1.c.f224352a;
                                if (i17 != 0) {
                                    str = str3;
                                    if (i17 == 1) {
                                        try {
                                            int i18 = !x8.K0(new JSONObject(sportRecord.f396042m).optString("finder_username")) ? 1 : 2;
                                            String appName = sportRecord.f396037e;
                                            kotlin.jvm.internal.o.f(appName, "appName");
                                            cVar.a(3, 2, appName, i18, 2, userName);
                                        } catch (JSONException e16) {
                                            com.tencent.mm.sdk.platformtools.m2.n("SportScrollReportUIC", e16, "SportScrollReportUIC", new Object[0]);
                                        }
                                    }
                                } else if (kotlin.jvm.internal.o.b("21f9d636b41b25be", sportRecord.f396036d)) {
                                    str = str3;
                                    cVar.a(3, 1, e0Var.getString(R.string.jjh), 2, 2, userName);
                                } else {
                                    str = str3;
                                    ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).ga(sportRecord.f396036d, new dw1.b0(i16, 3, userName, sportRecord));
                                }
                                r0Var.C3().add(str);
                            }
                        }
                    }
                }
            }
        }
    }
}
