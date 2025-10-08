package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class d6 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 120;
    private static final String NAME = "getImageInfo";

    /* renamed from: g */
    public static final Collection f76928g;

    static {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new y5(null));
        linkedList.add(new b6(null));
        f76928g = Collections.unmodifiableCollection(linkedList);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        t8Var.getAppId();
        String strOptString = jSONObject.optString("src");
        if (x8.K0(strOptString)) {
            t8Var.a(i16, o("fail:invalid data"));
        } else {
            ot4.d.c(new x5(this, t8Var, strOptString, new WeakReference(t8Var), i16), String.format(Locale.US, "AppBrandJsApiGetImageInfo[%s]", strOptString), 10);
        }
    }
}
