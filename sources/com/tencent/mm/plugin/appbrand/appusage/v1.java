package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.Collections;
import java.util.List;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public final class v1 extends bv4.w implements a6, ht4.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ht4.q0 f72188d = x1.f72235a;

    /* renamed from: e, reason: collision with root package name */
    public final String f72189e = "MicroMsg.AppBrandLocalUsageStorageNewImpl";

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List ad(long j16, int i16) {
        return h9.Na().f72027f.a(j16, i16);
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        add(o0Var, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public int getCount() {
        return h9.Na().x0();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List m0(int i16) {
        if (i16 > 0) {
            return f3.S0(h9.Na().g1(null, i16, 0, Integer.MAX_VALUE));
        }
        List listEmptyList = Collections.emptyList();
        kotlin.jvm.internal.o.f(listEmptyList, "emptyList(...)");
        return listEmptyList;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public boolean p0(String str, int i16) {
        n6.a(str, null, i16, null);
        boolean z16 = true;
        if (!h9.Na().e1(str, i16, 1)) {
            try {
                if (h9.Na().O0(str, i16)) {
                    z16 = false;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(this.f72189e, e16, "removeUsage", new Object[0]);
                return false;
            }
        }
        return z16;
    }

    @Override // ht4.j0
    public void remove(ht4.o0 o0Var) {
        h9.Na().remove(o0Var);
        h9.Pa().remove(o0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List y9(int i16, int i17) {
        if (i16 > 0) {
            return f3.S0(h9.Na().g1(null, i16, 0, i17));
        }
        List listEmptyList = Collections.emptyList();
        kotlin.jvm.internal.o.f(listEmptyList, "emptyList(...)");
        return listEmptyList;
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var, Looper looper) {
        h9.Na().add(o0Var, looper);
        h9.Pa().add(o0Var, looper);
    }
}
