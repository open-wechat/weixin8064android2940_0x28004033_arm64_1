package com.tencent.mm.plugin.lite.logic;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class i1 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f135346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.e f135347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f135348c;

    public i1(z0 z0Var, ArrayList arrayList, com.tencent.mm.plugin.lite.api.e eVar) {
        this.f135348c = z0Var;
        this.f135346a = arrayList;
        this.f135347b = eVar;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String str, String str2, int i18) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "batchCheck udr fail, appId: %s, errNo: %d, errCode: %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        y20.k kVar = y20.k.f428762d;
        z0 z0Var = this.f135348c;
        com.tencent.mm.plugin.lite.api.e eVar = this.f135347b;
        ArrayList arrayList = this.f135346a;
        if (i16 == 1) {
            z0.e(z0Var, arrayList, eVar, str);
            return;
        }
        if (eVar != null) {
            ((com.tencent.mm.plugin.lite.k0) eVar).a(arrayList);
        }
        ((ConcurrentHashMap) z0Var.f135468o).remove(arrayList);
    }

    @Override // wv4.i
    public void b(String str, String str2, int i16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "batchCheck udr checkSuccess, appId: %s", str);
        z0.e(this.f135348c, this.f135346a, this.f135347b, str);
    }

    @Override // wv4.i
    public void c(String str, String str2, int i16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "batchCheck udr success, appId: %s", str);
        z0.e(this.f135348c, this.f135346a, this.f135347b, str);
    }
}
