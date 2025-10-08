package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Basic;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Detail;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class rz {

    /* renamed from: a, reason: collision with root package name */
    final Map<String, a> f32727a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final bi f32728b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final oc f32729a;

        /* renamed from: b, reason: collision with root package name */
        final Detail f32730b;

        public a(oc ocVar, Detail detail) {
            this.f32729a = ocVar;
            this.f32730b = detail;
        }
    }

    public rz(bi biVar) {
        this.f32728b = biVar;
    }

    private Map<String, a> b() {
        return this.f32727a;
    }

    private void c() {
        a();
    }

    public final void a(List<Detail> list) {
        int i16;
        if (this.f32728b == null || list.isEmpty()) {
            return;
        }
        for (Detail detail : list) {
            String str = detail.basic.icon_normal;
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf != -1 && (i16 = iLastIndexOf + 1) <= str.length()) {
                String strSubstring = str.substring(i16);
                LogUtil.a(kx.f31651n, "type:" + detail.basic.type + ", coord:" + detail.basic.coord_lat + ", " + detail.basic.coord_lon + ", minScale:" + detail.basic.min_scale + ", maxScale:" + detail.basic.max_scale);
                a aVar = this.f32727a.get(detail.basic.eventid);
                if (aVar == null) {
                    Basic basic = detail.basic;
                    oe oeVar = new oe(basic.coord_lat, basic.coord_lon, strSubstring);
                    Basic basic2 = detail.basic;
                    oeVar.anchor(basic2.anchor_x, basic2.anchor_y);
                    oeVar.minScaleLevel(detail.basic.min_scale);
                    oeVar.maxScaleLevel(detail.basic.max_scale);
                    oeVar.avoidAnnotation(true);
                    oeVar.avoidOtherMarker(true);
                    oeVar.displayLevel(2);
                    this.f32727a.put(detail.basic.eventid, new a((oc) this.f32728b.a((bi) oeVar), detail));
                } else {
                    oe oeVar2 = (oe) aVar.f32729a.f32005d;
                    Basic basic3 = detail.basic;
                    oeVar2.position(basic3.coord_lat, basic3.coord_lon);
                    oeVar2.iconName(strSubstring);
                    oeVar2.avoidAnnotation(true);
                    oeVar2.avoidOtherMarker(true);
                    Basic basic4 = detail.basic;
                    oeVar2.anchor(basic4.anchor_x, basic4.anchor_y);
                    oeVar2.minScaleLevel(detail.basic.min_scale);
                    oeVar2.maxScaleLevel(detail.basic.max_scale);
                    oeVar2.displayLevel(2);
                    aVar.f32729a.a((oc) oeVar2);
                }
            }
        }
    }

    public final void b(List<Detail> list) {
        if (list.isEmpty()) {
            return;
        }
        for (Detail detail : list) {
            a aVar = this.f32727a.get(detail.basic.eventid);
            if (aVar != null) {
                aVar.f32729a.remove();
                this.f32727a.remove(detail.basic.eventid);
            }
        }
    }

    public final void a() {
        Iterator<String> it = this.f32727a.keySet().iterator();
        while (it.hasNext()) {
            a aVar = this.f32727a.get(it.next());
            if (aVar != null) {
                aVar.f32729a.remove();
            }
        }
        this.f32727a.clear();
    }
}
