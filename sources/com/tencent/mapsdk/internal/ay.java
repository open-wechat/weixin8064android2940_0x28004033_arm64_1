package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;

/* loaded from: classes11.dex */
public final class ay implements TileOverlay {

    /* renamed from: a */
    private final qz f30313a;

    public ay(qz qzVar) {
        this.f30313a = qzVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay
    public final void clearTileCache() {
        qz qzVar = this.f30313a;
        if (qzVar == null) {
            return;
        }
        qzVar.e();
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ay)) {
            return this.f30313a.equals(((ay) obj).f30313a);
        }
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay, com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public final String getId() {
        qz qzVar = this.f30313a;
        return qzVar == null ? "" : qzVar.y();
    }

    public final int hashCode() {
        qz qzVar = this.f30313a;
        if (qzVar == null) {
            return 0;
        }
        return qzVar.hashCode();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay
    public final void reload() {
        if (this.f30313a == null) {
            return;
        }
        this.f30313a.a(!(r0.f32567r.getTileProvider() instanceof ro));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay
    public final void remove() {
        qz qzVar = this.f30313a;
        if (qzVar == null) {
            return;
        }
        qzVar.remove();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay
    public final void setDiskCacheDir(String str) {
        qz qzVar = this.f30313a;
        if (qzVar == null || qzVar.f32567r == null || TextUtils.isEmpty(str)) {
            return;
        }
        qzVar.f32567r.diskCacheDir(str);
        qzVar.f32568s = qzVar.f();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileOverlay
    public final void setZindex(int i16) {
        qz qzVar = this.f30313a;
        if (qzVar == null) {
            return;
        }
        qzVar.a(i16);
    }
}
