package com.tencent.mm.plugin.appbrand;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.ui.oj;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class w implements ib1.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.j f85669a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.j0 f85670b;

    /* renamed from: c */
    public final /* synthetic */ int f85671c;

    /* renamed from: d */
    public final /* synthetic */ x f85672d;

    public w(x xVar, com.tencent.mm.plugin.appbrand.jsapi.j jVar, com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, String str, String str2, int i16) {
        this.f85672d = xVar;
        this.f85669a = jVar;
        this.f85670b = j0Var;
        this.f85671c = i16;
    }

    @Override // ib1.k
    public void a(ib1.j jVar) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f85672d.f86859c;
        if (lVar == null || !lVar.isRunning()) {
            return;
        }
        int i16 = jVar.f269122a;
        com.tencent.mm.plugin.appbrand.jsapi.j jVar2 = this.f85669a;
        if (i16 == 0) {
            jVar2.a();
            return;
        }
        String str = jVar.f269123b;
        if (TextUtils.isEmpty(str)) {
            str = "fail:internal error";
        }
        jVar2.b(this.f85670b.q(str, jVar.f269124c, null));
    }

    @Override // ib1.k
    public void b(int i16) {
        Object obj;
        x xVar = this.f85672d;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f85670b;
        int i17 = this.f85671c;
        ib1.a aVar = (ib1.a) xVar;
        SparseArray sparseArray = aVar.f269077f.f342747a;
        synchronized (sparseArray) {
            obj = sparseArray.get(i17, null);
        }
        r61.g gVar = (r61.g) obj;
        if (gVar != null) {
            gVar.f342770f = i16;
        }
        if (4 == i16) {
            HashSet hashSet = tm4.f.f365895a;
            String apiName = j0Var.k();
            kotlin.jvm.internal.o.g(apiName, "apiName");
            if (tm4.f.f365895a.contains(apiName)) {
                String functionId = "AppBrand-".concat(apiName);
                kotlin.jvm.internal.o.g(functionId, "functionId");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24610, "4", functionId, "3", "", "", Integer.valueOf(oj.C() ? 1 : 0), Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) > 1.0f ? 1 : 0));
                i = 1;
            }
            if (i != 0) {
                synchronized (aVar.f269078g) {
                    aVar.f269078g.delete(i17);
                }
            }
        }
    }
}
