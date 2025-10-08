package com.tencent.mm.plugin.recharge.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f145936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f145937e;

    public e0(h0 h0Var, String str) {
        this.f145937e = h0Var;
        this.f145936d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        System.currentTimeMillis();
        PhoneRechargeUI phoneRechargeUI = this.f145937e.f145971a;
        int i16 = PhoneRechargeUI.R;
        phoneRechargeUI.getClass();
        String str = this.f145936d;
        m2.j("MicroMsg.PhoneRechargeUI", "handle phone number: %s", str);
        ih3.a aVarGa = hh3.e.ga();
        if (aVarGa == null || !str.equals(aVarGa.f270049a)) {
            List list = phoneRechargeUI.N;
            if (list == null || list.isEmpty()) {
                phoneRechargeUI.N = qo4.b.e(phoneRechargeUI.getContext());
            }
            List list2 = phoneRechargeUI.N;
            int[] iArr = ih3.a.f270047f;
            if (list2 != null && !list2.isEmpty()) {
                Iterator it = phoneRechargeUI.N.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVarGa = new ih3.a(str, "", 1);
                        aVarGa.f270053e = iArr;
                        m2.j("MicroMsg.PhoneRechargeUI", "not in address", null);
                        break;
                    }
                    String[] strArr = (String[]) it.next();
                    String strA = ih3.b.a(strArr[2]);
                    if (str.equals(strA)) {
                        ih3.a aVar = new ih3.a(strA, strArr[1], 1);
                        aVar.f270053e = iArr;
                        m2.j("MicroMsg.PhoneRechargeUI", "find in address number", null);
                        aVarGa = aVar;
                        break;
                    }
                }
            } else {
                List listFa = hh3.e.da().fa();
                if (!listFa.isEmpty()) {
                    Iterator it5 = listFa.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            aVarGa = new ih3.a(str, phoneRechargeUI.getString(R.string.kxv), 0);
                            aVarGa.f270053e = iArr;
                            m2.j("MicroMsg.PhoneRechargeUI", "not find in history", null);
                            break;
                        } else {
                            ih3.a aVar2 = (ih3.a) it5.next();
                            if (aVar2.f270049a.equals(str)) {
                                aVarGa = new ih3.a(str, aVar2.f270050b, aVar2.f270051c, 2);
                                aVarGa.f270053e = iArr;
                                m2.j("MicroMsg.PhoneRechargeUI", "find in history", null);
                                break;
                            }
                        }
                    }
                } else {
                    aVarGa = new ih3.a(str, "", 0);
                    aVarGa.f270053e = iArr;
                    m2.j("MicroMsg.PhoneRechargeUI", "empty history", null);
                }
            }
        } else {
            m2.j("MicroMsg.PhoneRechargeUI", "find bind mobile", null);
        }
        System.currentTimeMillis();
        x3.h(new d0(this, aVarGa));
    }
}
