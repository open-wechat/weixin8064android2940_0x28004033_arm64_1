package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.px;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayer;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.SubPoi;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class py implements fh, AoiLayer.OnAoiLayerLoadListener {

    /* renamed from: b */
    public final ne f32277b;

    /* renamed from: c */
    public TencentMap.OnMapPoiClickListener f32278c;

    /* renamed from: a */
    public final List<pw> f32276a = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final Map<String, AoiLayer.OnAoiLayerLoadListener> f32279d = new HashMap();

    public py(ne neVar) {
        this.f32277b = neVar;
    }

    private ne b() {
        return this.f32277b;
    }

    private void c() {
        this.f32278c = null;
        this.f32276a.clear();
        this.f32279d.clear();
    }

    @Override // com.tencent.mapsdk.internal.fh
    public final void a(ga gaVar) {
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer.OnAoiLayerLoadListener
    public final void onAoiLayerLoaded(boolean z16, AoiLayer aoiLayer) {
        if (aoiLayer == null || this.f32277b == null) {
            return;
        }
        AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener = this.f32279d.get(aoiLayer.getId());
        if (onAoiLayerLoadListener != null) {
            onAoiLayerLoadListener.onAoiLayerLoaded(z16, aoiLayer);
        }
        if (z16) {
            this.f32277b.f30440e.g().f31115a++;
        }
    }

    private bn a() {
        return this.f32277b;
    }

    private AoiLayer a(String str, AoiLayerOptions aoiLayerOptions, AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener) {
        pw pwVar;
        Iterator<pw> it = this.f32276a.iterator();
        while (true) {
            if (!it.hasNext()) {
                pwVar = null;
                break;
            }
            pwVar = it.next();
            if (pwVar.getId() != null && pwVar.getId().equals(str)) {
                break;
            }
        }
        if (pwVar == null) {
            pwVar = new pw(this, str, aoiLayerOptions, this);
            this.f32276a.add(pwVar);
            if (onAoiLayerLoadListener != null) {
                this.f32279d.put(str, onAoiLayerLoadListener);
            }
        }
        pwVar.a(aoiLayerOptions);
        return pwVar;
    }

    private void a(pw pwVar) {
        this.f32276a.remove(pwVar);
    }

    private boolean a(TappedElement tappedElement) {
        SubPoi subPoiA;
        px.d dVar;
        List<px.d> list;
        if (this.f32278c != null && tappedElement != null && tappedElement.type == 4) {
            long j16 = tappedElement.itemId;
            Iterator<pw> it = this.f32276a.iterator();
            while (true) {
                subPoiA = null;
                dVar = null;
                dVar = null;
                dVar = null;
                px.d dVar2 = null;
                if (!it.hasNext()) {
                    break;
                }
                pw next = it.next();
                px pxVar = next.f32226b;
                if (pxVar != null && (dVar = pxVar.f32245a) != null && (list = dVar.f32263j) != null) {
                    Iterator<px.d> it5 = list.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        px.d next2 = it5.next();
                        if (((oc) next.f32225a.f32277b.f31951m.a(oc.class, next2.f32254a)) != null && r7.a() == j16) {
                            dVar2 = next2;
                            break;
                        }
                    }
                }
                if (dVar2 != null) {
                    subPoiA = pw.a(next.getId(), dVar2);
                    break;
                }
            }
            if (subPoiA != null) {
                this.f32278c.onClicked(subPoiA);
                return true;
            }
        }
        return false;
    }

    private void a(TencentMap.OnMapPoiClickListener onMapPoiClickListener) {
        this.f32278c = onMapPoiClickListener;
    }
}
