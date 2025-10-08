package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.nh5;
import wq4.u7;
import wq4.v7;

/* loaded from: classes9.dex */
public class d1 implements f3 {

    /* renamed from: f */
    public volatile boolean f178631f = false;

    /* renamed from: d */
    public final CopyOnWriteArrayList f178629d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final List f178630e = new ArrayList();

    public d1() {
        f fVarFa = qd3.p.fa();
        fVarFa.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new g(fVarFa, 1, this));
    }

    @Override // com.tencent.mm.pluginsdk.model.app.f3
    public void a(int i16, int i17, String str, p3 p3Var) {
        if (p3Var.b() != 1) {
            return;
        }
        this.f178631f = false;
        ((s3) p3Var).f178839e.size();
        this.f178629d.removeAll(this.f178630e);
        ((ArrayList) this.f178630e).clear();
        e();
    }

    public void b(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSettingService", "add appId is null", null);
            return;
        }
        if (!this.f178629d.contains(str)) {
            this.f178629d.add(str);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.pluginsdk.model.app.d1$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f178633d.e();
            }
        });
    }

    public void c(List list) {
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSettingService", "addAll list is null", null);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str) && !this.f178629d.contains(str)) {
                this.f178629d.add(str);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.pluginsdk.model.app.d1$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f178632d.e();
            }
        });
    }

    public String d(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSettingService", "getOpenIdSync, appId is null", null);
            return null;
        }
        m mVarJ = w.j(str, false);
        if (mVarJ == null) {
            return null;
        }
        String str2 = mVarJ.field_openId;
        if (str2 != null && str2.length() != 0) {
            return mVarJ.field_openId;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        s3 s3Var = new s3(linkedList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u7();
        lVar.f66575b = new v7();
        lVar.f66576c = "/cgi-bin/micromsg-bin/appcenter";
        lVar.f66577d = 452;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        u7 u7Var = (u7) oVarA.f66620a.f66594a;
        byte[] bArrC = s3Var.c();
        if (bArrC != null) {
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrC);
            u7Var.f411384e = nh5Var;
        }
        u7Var.f411383d = 1;
        com.tencent.mm.modelbase.f fVarB = com.tencent.mm.modelbase.o3.b(oVarA, 20000L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppSettingService", "call getOpenIdSync cgi result, errType = %d, errCode = %d", Integer.valueOf(fVarB.f66520a), Integer.valueOf(fVarB.f66521b));
        if (fVarB.f66520a == 0 && fVarB.f66521b == 0) {
            s3Var.a(yy0.j1.d(((v7) fVarB.f66523d).f412311d));
            s3Var.onGYNetEnd(0, fVarB.f66520a, fVarB.f66521b, fVarB.f66522c, oVarA, new byte[0]);
            m mVarI = w.i(str, false, false);
            if (mVarI != null) {
                return mVarI.field_openId;
            }
        }
        return null;
    }

    public final void e() {
        if (!this.f178631f && this.f178629d.size() > 0) {
            this.f178629d.size();
            int size = this.f178629d.size();
            if (size > 20) {
                size = 20;
            }
            this.f178631f = true;
            ((ArrayList) this.f178630e).addAll(this.f178629d.subList(0, size));
            rg0.j1.n().f345592b.g(new q3(1, new s3(this.f178630e)));
        }
    }
}
