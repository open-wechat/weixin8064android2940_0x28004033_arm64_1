package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Iterator;
import java.util.Map;
import tw4.t4;

/* loaded from: classes6.dex */
public class o0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f76656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f76657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f76658f;

    public o0(r0 r0Var, t8 t8Var, i1 i1Var) {
        this.f76658f = r0Var;
        this.f76656d = t8Var;
        this.f76657e = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        r0 r0Var = this.f76658f;
        if (itemId != 2) {
            Map map = r0Var.f76665h;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((String) entry.getValue()).equals(menuItem.getTitle())) {
                        ((b13.d) r0Var.f76672r).f(r0Var.f76670p, r0Var.f76671q, (String) entry.getKey(), false, false);
                        break;
                    }
                }
            }
        } else {
            m2.j("MicroMsg.JsApiOpenMapApp", "click tencent map: %s", Boolean.valueOf(r0Var.f76665h.containsKey("com.tencent.map")));
            boolean zContainsKey = r0Var.f76665h.containsKey("com.tencent.map");
            m2.j("MicroMsg.JsApiOpenMapApp", "install tencent map: %s.", Boolean.valueOf(zContainsKey));
            if (zContainsKey) {
                ((b13.d) r0Var.f76672r).f(r0Var.f76670p, r0Var.f76671q, "com.tencent.map", false, false);
            } else {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", "http://mapdownload.map.qq.com/?key=wx&referer=wx1&channel=00008");
                oq4.l.j(this.f76656d.p0(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
        this.f76657e.t();
        r0Var.f76673s = false;
    }
}
