package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class c implements ke1.t {

    /* renamed from: a */
    public final /* synthetic */ e f77829a;

    public c(e eVar) {
        this.f77829a = eVar;
    }

    @Override // ke1.t
    public void a(boolean z16, Object obj) throws Resources.NotFoundException {
        String str = (String) obj;
        e eVar = this.f77829a;
        if (eVar.f288792d == null) {
            return;
        }
        if (!z16) {
            eVar.d("fail cancel", null);
        }
        if (x8.K0(str)) {
            eVar.d("fail", null);
        } else {
            HashMap map = new HashMap(1);
            map.put("value", str);
            eVar.d("ok", map);
        }
        eVar.f288792d.d(true);
    }
}
