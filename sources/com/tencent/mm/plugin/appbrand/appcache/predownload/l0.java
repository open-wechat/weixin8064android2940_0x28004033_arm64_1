package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.service.j5;
import com.tencent.mm.plugin.appbrand.service.k5;
import com.tencent.mm.plugin.appbrand.service.l5;

/* loaded from: classes4.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f71469d;

    public l0(k5 k5Var) {
        this.f71469d = k5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        l5 l5Var;
        IPCInteger iPCInteger = (IPCInteger) obj;
        int i16 = 0;
        int i17 = iPCInteger != null ? iPCInteger.f64404d : 0;
        j5 j5Var = this.f71469d.f83532f;
        if (j5Var != null) {
            l5[] l5VarArrValues = l5.values();
            int length = l5VarArrValues.length;
            while (true) {
                if (i16 >= length) {
                    l5Var = l5.Unknown;
                    break;
                }
                l5Var = l5VarArrValues[i16];
                if (l5Var.ordinal() == i17) {
                    break;
                } else {
                    i16++;
                }
            }
            j5Var.a(l5Var);
        }
    }
}
