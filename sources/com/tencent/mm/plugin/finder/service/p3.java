package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiContainerUI;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import pp2.f5;
import pp2.l8;
import pp2.m8;
import pp2.o8;
import wq4.kw5;

/* loaded from: classes3.dex */
public final class p3 {

    /* renamed from: a */
    public static final p3 f118731a = new p3();

    public void a(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        intent.setClass(context, FinderPoiContainerUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/service/FinderPoiService", "openPoiHalfScreenDrawer", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/service/FinderPoiService", "openPoiHalfScreenDrawer", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void b(Context context, kw5 location, l8 fromType, int i16, String str, o8 callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(fromType, "fromType");
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("poiRedirectRequest: poiClassifyId = ");
        sb6.append(location.getString(5));
        sb6.append(", Longitude = ");
        boolean z16 = false;
        sb6.append(location.getFloat(0));
        sb6.append(", Latitude = ");
        sb6.append(location.getFloat(1));
        sb6.append(", fromType = ");
        sb6.append(fromType);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiService", sb6.toString(), null);
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.E3).getValue()).p()).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiService", "isGoToNewPage = " + zBooleanValue, null);
        if (!zBooleanValue) {
            callback.a(m8.f329513d);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_location", location.toByteArray());
        intent.putExtra("key_from_type", fromType);
        intent.putExtra("key_sns_feed_id", str);
        intent.putExtra("key_entrance_type", 0);
        if (fromType == l8.f329501e) {
            intent.putExtra("key_finder_teen_mode_scene", 3);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(4, 11, 81, intent);
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        if (qy1.d.g().c(repairerConfigLocationPoiDrawer) == 1 || v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1) {
            String string = location.getString(5);
            if (string != null && wk5.i0.w(string, "foursquare_", false)) {
                z16 = true;
            }
            if (!z16 && ((Number) a20Var.g0().p()).intValue() != 0) {
                if (i16 == 14) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sg(context, intent, location, 14);
                    return;
                } else {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sg(context, intent, location, 7);
                    return;
                }
            }
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).tg(context, intent);
    }

    public void c(View view, boolean z16, boolean z17, String viewId, Map map) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        int i16 = z16 ? 8 : 0;
        if (z17) {
            i16 |= 32;
        }
        if (z16 && view == null) {
            if (map != null) {
                map.put("view_id", viewId);
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", view, map, 27051);
        } else {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view, viewId);
            aVar.Xd(view, map);
            aVar.ae(view, i16, 27051);
        }
    }
}
