package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskInfo;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskWxaAppInfo;

/* loaded from: classes6.dex */
public final class g0 {
    public g0(kotlin.jvm.internal.i iVar) {
    }

    public final l0 a(Context context, MMAuthScopeRiskInfo info) {
        MMAuthScopeRiskWxaAppInfo mMAuthScopeRiskWxaAppInfo;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        int i16 = info.f74988e;
        if (i16 != 0) {
            i0 i0Var = i16 == 1 ? new i0(context) : null;
            if (i0Var != null) {
                return i0Var;
            }
        }
        int i17 = info.f74987d;
        if (i17 == 1) {
            return new j0(context, "");
        }
        if (i17 == 2) {
            return new j0(context, info.f74992i);
        }
        h0 h0Var = h0.f75102b;
        return (i17 == 3 && (mMAuthScopeRiskWxaAppInfo = info.f74993m) != null) ? new k0(context, mMAuthScopeRiskWxaAppInfo.f74994d, mMAuthScopeRiskWxaAppInfo.f74998h, mMAuthScopeRiskWxaAppInfo.f74995e, mMAuthScopeRiskWxaAppInfo.f74997g, mMAuthScopeRiskWxaAppInfo.f74996f) : h0Var;
    }
}
