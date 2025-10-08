package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffMG;
import com.tencent.mm.plugin.handoff.model.HandOffMP;

/* loaded from: classes6.dex */
public class v7 implements t31.b {

    /* renamed from: b, reason: collision with root package name */
    public final HandOff f85397b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k6 f85398c;

    public v7(k6 k6Var) {
        HandOff handOffMP;
        this.f85398c = k6Var;
        kotlin.jvm.internal.o.g(k6Var, "<this>");
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        String str = appBrandInitConfigWCA0.f72850f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = appBrandInitConfigWCA0.f72849e;
        String str4 = str3 == null ? "" : str3;
        String str5 = appBrandInitConfigWCA0.f72848d;
        String str6 = str5 == null ? "" : str5;
        String str7 = appBrandInitConfigWCA0.f28810x;
        String str8 = str7 == null ? "" : str7;
        String str9 = appBrandInitConfigWCA0.f72853i;
        String str10 = str9 == null ? "" : str9;
        if (appBrandInitConfigWCA0.f()) {
            bv4.m mVarC = bv4.n0.c(v20.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String key = HandOff.Companion.a(4, 1);
            kotlin.jvm.internal.o.g(key, "key");
            handOffMP = new HandOffMG(str2, str4, str6, str10, str8, 1, "", "", key);
        } else {
            bv4.m mVarC2 = bv4.n0.c(v20.e.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            String key2 = HandOff.Companion.a(3, 1);
            kotlin.jvm.internal.o.g(key2, "key");
            handOffMP = new HandOffMP(str2, str4, str6, str10, str8, 1, "", "", key2);
        }
        this.f85397b = handOffMP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t31.b
    public void a(String str, int i16) {
        k6 k6Var = this.f85398c;
        if (k6Var.a0() == null || k6Var.a0().U1) {
            return;
        }
        HandOff handOff = this.f85397b;
        handOff.setHandOffType(i16);
        ((v20.f) handOff).setPageOfAppEntry(str);
        ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOff);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t31.b
    public void b(String str) {
        k6 k6Var = this.f85398c;
        if (k6Var.x1()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "is pre render mode, not handoff", null);
        } else {
            if (k6Var.a0() == null || k6Var.a0().U1) {
                return;
            }
            HandOff handOff = this.f85397b;
            ((v20.f) handOff).setPageOfAppEntry(str);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(handOff);
        }
    }

    @Override // t31.b
    public void c() {
        k6 k6Var = this.f85398c;
        if (k6Var.x1()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "is pre render mode, not delete handoff", null);
        } else {
            if (k6Var.a0() == null || k6Var.a0().U1) {
                return;
            }
            ((mx2.i) bv4.n0.c(mx2.i.class)).O7(this.f85397b.getKey());
        }
    }
}
