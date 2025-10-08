package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class fb implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Set f79734d;

    public fb(gb gbVar, Set set) {
        this.f79734d = set;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (obj instanceof JSONObject) {
            String strOptString = ((JSONObject) obj).optString("plugin_id");
            if (!TextUtils.isEmpty(strOptString)) {
                this.f79734d.add(strOptString);
            }
        }
        return oh5.f0.f319900a;
    }
}
