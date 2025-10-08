package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class tb implements v8 {

    /* renamed from: a */
    public final /* synthetic */ ub f80330a;

    public tb(ub ubVar) {
        this.f80330a = ubVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.v8
    public boolean invoke() {
        r8[] r8VarArr = {r8.ATTRS_NOT_FOUND, r8.VERSION_NOT_FOUND};
        ub ubVar = this.f80330a;
        boolean z16 = false;
        if (ym5.a.b(r8VarArr, ubVar.f80368d.C)) {
            return false;
        }
        r8 r8Var = r8.INVALID_FIELDS;
        rb rbVar = ubVar.f80368d;
        boolean z17 = r8Var == rbVar.C;
        if (!TextUtils.isEmpty(rbVar.f80249i)) {
            rb rbVar2 = ubVar.f80368d;
            String str = rbVar2.f80249i;
            return !com.tencent.mm.plugin.appbrand.config.p.l(str, z17, false, rbVar2.f80253p != null ? r1.field_syncTimeSecond : 0L);
        }
        rb rbVar3 = ubVar.f80368d;
        String str2 = rbVar3.f80250m;
        h21.b5 b5Var = rbVar3.f80253p;
        long j16 = b5Var != null ? b5Var.field_syncTimeSecond : 0L;
        if (com.tencent.mm.plugin.appbrand.app.h9.Pa() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAttrSyncHelper", "needUpdateAttrByAppId(%s), storage NULL", str2);
        } else {
            long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
            long jG = com.tencent.mm.plugin.appbrand.config.p.g(z17, false);
            com.tencent.mm.sdk.platformtools.m2.g();
            if (jI1 - j16 >= jG || j16 > jI1 + jG) {
                z16 = true;
            }
        }
        return !z16;
    }
}
