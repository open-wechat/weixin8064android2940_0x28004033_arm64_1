package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f73552a;

    /* renamed from: b, reason: collision with root package name */
    public final int f73553b;

    public z(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f73552a = appId;
        this.f73553b = i16;
    }

    public final boolean a() {
        String strI;
        com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
        int i16 = this.f73553b;
        String str = this.f73552a;
        com.tencent.luggage.sdk.processes.s sVarC = s0VarA.c(str, i16);
        if (sVarC != null && (strI = ((com.tencent.mm.plugin.appbrand.task.j) s0VarA.f(sVarC)).i()) != null) {
            IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.f.b(strI, new IPCString(str), x.f73546a);
            Boolean boolValueOf = iPCBoolean != null ? Boolean.valueOf(iPCBoolean.f64400d) : null;
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(this.f73552a, zVar.f73552a) && this.f73553b == zVar.f73553b;
    }

    public int hashCode() {
        return (this.f73552a.hashCode() * 31) + Integer.hashCode(this.f73553b);
    }

    public String toString() {
        return "WeApp(appId=" + this.f73552a + ", versionType=" + this.f73553b + ')';
    }
}
