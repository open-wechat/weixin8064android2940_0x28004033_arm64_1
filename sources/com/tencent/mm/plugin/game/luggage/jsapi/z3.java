package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ a4 f131367d;

    public z3(a4 a4Var) {
        this.f131367d = a4Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        boolean z16 = bundle.getBoolean(oa.b.SUCCESS);
        a4 a4Var = this.f131367d;
        if (z16) {
            try {
                a4Var.f131179e.e(new JSONObject(bundle.getString("ret")));
            } catch (JSONException unused) {
            }
        } else {
            a4Var.f131179e.c(bundle.getString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG), null);
        }
        com.tencent.mm.ipcinvoker.d0.h(this);
    }
}
