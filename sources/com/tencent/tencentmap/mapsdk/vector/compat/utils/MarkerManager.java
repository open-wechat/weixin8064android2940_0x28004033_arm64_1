package com.tencent.tencentmap.mapsdk.vector.compat.utils;

import android.view.View;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class MarkerManager implements TencentMap.OnInfoWindowClickListener, TencentMap.OnMarkerClickListener, TencentMap.InfoWindowAdapter {

    /* renamed from: a */
    public final TencentMap f201985a;

    /* renamed from: b */
    public final Map<String, Collection> f201986b = new HashMap();

    /* renamed from: c */
    public final Map<Marker, Collection> f201987c = new HashMap();

    public class Collection {

        /* renamed from: a */
        public final Set<Marker> f201988a = new HashSet();

        /* renamed from: b */
        public TencentMap.OnInfoWindowClickListener f201989b;

        /* renamed from: c */
        public TencentMap.OnMarkerClickListener f201990c;

        /* renamed from: d */
        public TencentMap.InfoWindowAdapter f201991d;

        public Collection() {
        }

        public java.util.Collection<Marker> getMarkers() {
            return Collections.unmodifiableCollection(this.f201988a);
        }

        public Marker a(MarkerOptions markerOptions) {
            Marker markerAddMarker = MarkerManager.this.f201985a.addMarker(markerOptions);
            this.f201988a.add(markerAddMarker);
            MarkerManager.this.f201987c.put(markerAddMarker, this);
            return markerAddMarker;
        }

        public boolean a(Marker marker) {
            if (!this.f201988a.remove(marker)) {
                return false;
            }
            MarkerManager.this.f201987c.remove(marker);
            marker.remove();
            return true;
        }

        public void a() {
            for (Marker marker : this.f201988a) {
                marker.remove();
                MarkerManager.this.f201987c.remove(marker);
            }
            this.f201988a.clear();
        }

        public void a(TencentMap.OnInfoWindowClickListener onInfoWindowClickListener) {
            this.f201989b = onInfoWindowClickListener;
        }

        public void a(TencentMap.OnMarkerClickListener onMarkerClickListener) {
            this.f201990c = onMarkerClickListener;
        }

        public void a(TencentMap.InfoWindowAdapter infoWindowAdapter) {
            this.f201991d = infoWindowAdapter;
        }
    }

    public MarkerManager(TencentMap tencentMap) {
        this.f201985a = tencentMap;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public View getInfoWindow(Marker marker) {
        Collection collection = this.f201987c.get(marker);
        if (collection == null || collection.f201991d == null) {
            return null;
        }
        return collection.f201991d.getInfoWindow(marker);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnInfoWindowClickListener
    public void onInfoWindowClick(Marker marker) {
        Collection collection = this.f201987c.get(marker);
        if (collection == null || collection.f201989b == null) {
            return;
        }
        collection.f201989b.onInfoWindowClick(marker);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public void onInfoWindowDettached(Marker marker, View view) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        Collection collection = this.f201987c.get(marker);
        if (collection == null || collection.f201990c == null) {
            return false;
        }
        return collection.f201990c.onMarkerClick(marker);
    }

    public Collection a() {
        return new Collection();
    }

    public boolean a(Marker marker) {
        Collection collection = this.f201987c.get(marker);
        return collection != null && collection.a(marker);
    }
}
