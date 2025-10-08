package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1100;
    public static final String NAME = "getWCCoinBalance";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        d0.d(z9.f182649a, new Bundle(), o.class, new v(c0Var, i16, this));
    }
}
