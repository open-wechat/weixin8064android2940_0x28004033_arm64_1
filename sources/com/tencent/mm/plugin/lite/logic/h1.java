package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.en4;
import wq4.kf;
import wq4.nf5;

/* loaded from: classes12.dex */
public class h1 implements l40.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f135338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f135339b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f135340c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f135342e;

    public h1(z0 z0Var, Map map, List list, String str, LiteAppReporter liteAppReporter) {
        this.f135342e = z0Var;
        this.f135338a = map;
        this.f135339b = list;
        this.f135340c = str;
        this.f135341d = liteAppReporter;
    }

    @Override // l40.e
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp batch check fail, errorType: %d, errorCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        LiteAppReporter liteAppReporter = this.f135341d;
        if (liteAppReporter != null) {
            liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE_FAILED, this.f135340c, i17);
        }
        z0.b(this.f135342e, this.f135339b, new ArrayList(), new ArrayList(), this.f135339b, this.f135340c, this.f135341d);
        Iterator it = this.f135339b.iterator();
        while (it.hasNext()) {
            z0.d(this.f135342e, (String) it.next(), i16, i17, str, null);
        }
    }

    @Override // l40.e
    public void b(kf kfVar, kf kfVar2) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Map map = this.f135338a;
        z0 z0Var = this.f135342e;
        if (kfVar != null && (linkedList3 = kfVar.f403077d) != null) {
            Iterator it = linkedList3.iterator();
            while (it.hasNext()) {
                en4 en4Var = (en4) it.next();
                if (en4Var.f398329e != 0) {
                    arrayList3.add(en4Var.f398328d);
                    z0.d(this.f135342e, en4Var.f398328d, 0, en4Var.f398329e, "pay batch check single fail", null);
                } else {
                    nf5 nf5Var = en4Var.f398330f;
                    if (nf5Var == null || (linkedList4 = nf5Var.f405631d) == null || linkedList4.isEmpty()) {
                        arrayList2.add(en4Var.f398328d);
                    } else {
                        arrayList.add(en4Var.f398328d);
                    }
                    c2 c2Var = (c2) ((ConcurrentHashMap) z0Var.f135458e).get(en4Var.f398328d);
                    if (c2Var == null) {
                        c2 c2Var2 = new c2(z0Var);
                        c2Var2.f135299d = 6;
                        c2Var2.f135297b = System.currentTimeMillis();
                        ((ConcurrentHashMap) z0Var.f135458e).put(en4Var.f398328d, c2Var2);
                    } else {
                        c2Var.f135299d = 6;
                    }
                    String str = en4Var.f398328d;
                    z0.c(z0Var, str, (WxaLiteAppInfo) map.get(str), en4Var.f398330f, null);
                }
            }
        }
        if (kfVar2 != null && (linkedList = kfVar2.f403077d) != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                en4 en4Var2 = (en4) it5.next();
                if (en4Var2.f398329e != 0) {
                    arrayList3.add(en4Var2.f398328d);
                    z0.d(this.f135342e, en4Var2.f398328d, 0, en4Var2.f398329e, "pay batch check single fail", null);
                } else {
                    nf5 nf5Var2 = en4Var2.f398330f;
                    if (nf5Var2 == null || (linkedList2 = nf5Var2.f405631d) == null || linkedList2.isEmpty()) {
                        arrayList2.add(en4Var2.f398328d);
                    } else {
                        arrayList.add(en4Var2.f398328d);
                    }
                    c2 c2Var3 = (c2) ((ConcurrentHashMap) z0Var.f135458e).get(en4Var2.f398328d);
                    if (c2Var3 == null) {
                        c2 c2Var4 = new c2(z0Var);
                        c2Var4.f135299d = 5;
                        c2Var4.f135297b = System.currentTimeMillis();
                        ((ConcurrentHashMap) z0Var.f135458e).put(en4Var2.f398328d, c2Var4);
                    } else {
                        c2Var3.f135299d = 5;
                    }
                    String str2 = en4Var2.f398328d;
                    z0.c(z0Var, str2, (WxaLiteAppInfo) map.get(str2), en4Var2.f398330f, null);
                }
            }
        }
        z0.b(this.f135342e, this.f135339b, arrayList, arrayList2, arrayList3, this.f135340c, this.f135341d);
    }
}
