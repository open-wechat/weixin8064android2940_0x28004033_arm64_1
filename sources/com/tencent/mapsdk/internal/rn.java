package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.rp;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;

/* loaded from: classes11.dex */
public final class rn implements rp.a, v.a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f32669a = "rastermap/handdraw";

    /* renamed from: c, reason: collision with root package name */
    private final tr f32671c;

    /* renamed from: e, reason: collision with root package name */
    private TileOverlayOptions f32673e;

    /* renamed from: b, reason: collision with root package name */
    private final Object f32670b = new Object();

    /* renamed from: d, reason: collision with root package name */
    private TileOverlay f32672d = null;

    /* renamed from: f, reason: collision with root package name */
    private boolean f32674f = false;

    public rn(tr trVar) {
        this.f32671c = trVar;
        if (trVar != null) {
            rm.a(trVar.I());
            rp rpVar = new rp(trVar.I(), this);
            new rp.b(rpVar, (byte) 0).execute(rpVar.f32679a);
            trVar.f33689as.f31961w.a(this);
        }
    }

    private void g() {
        TileOverlayOptions tileOverlayOptions = this.f32673e;
        if (tileOverlayOptions != null) {
            ro roVar = (ro) tileOverlayOptions.getTileProvider();
            ro.f32675a = rm.a();
            TileOverlayOptions tileOverlayOptions2 = roVar.f32677b;
            if (tileOverlayOptions2 != null) {
                tileOverlayOptions2.versionInfo(ro.a());
            }
        }
        synchronized (this.f32670b) {
            TileOverlay tileOverlay = this.f32672d;
            if (tileOverlay != null) {
                tileOverlay.clearTileCache();
                this.f32672d.reload();
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a(float f16, float f17) {
        if (this.f32674f) {
            int i16 = this.f32671c.f33689as.N()[0];
            if (f17 <= v.b.a(i16)) {
                this.f32674f = false;
                this.f32671c.f33689as.d(i16);
            }
            if (f16 > f17) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean b() {
        int i16 = this.f32671c.f33689as.N()[0];
        ne neVar = this.f32671c.f33689as;
        if (neVar.f31961w.f33825b.f33860m < i16 && this.f32674f) {
            this.f32674f = false;
            neVar.d(i16);
        }
        return false;
    }

    public final void c() {
        tr trVar;
        if (this.f32672d != null || (trVar = this.f32671c) == null || trVar.f33689as == null) {
            return;
        }
        if (this.f32673e == null) {
            TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
            this.f32673e = tileOverlayOptions;
            this.f32673e.tileProvider(new ro(tileOverlayOptions)).diskCacheDir(f32669a).reuseTile(true).zIndex(2).dataLevelRange(3, 19);
        }
        this.f32672d = this.f32671c.f33689as.K.b(this.f32673e);
        int i16 = this.f32671c.f33689as.N()[0];
        tr trVar2 = this.f32671c;
        if (trVar2.f33689as.f31961w.f33825b.f33860m >= i16) {
            this.f32674f = true;
        } else {
            ((ne) trVar2.d_).d(i16);
        }
    }

    public final void d() {
        synchronized (this.f32670b) {
            TileOverlay tileOverlay = this.f32672d;
            if (tileOverlay != null && this.f32671c != null) {
                tileOverlay.remove();
                this.f32672d = null;
                ne neVar = this.f32671c.f33689as;
                neVar.d(neVar.N()[0]);
                this.f32674f = false;
            }
        }
    }

    public final boolean e() {
        return this.f32672d != null;
    }

    @Override // com.tencent.mapsdk.internal.rp.a
    public final void f() {
        TileOverlayOptions tileOverlayOptions = this.f32673e;
        if (tileOverlayOptions != null) {
            ro roVar = (ro) tileOverlayOptions.getTileProvider();
            ro.f32675a = rm.a();
            TileOverlayOptions tileOverlayOptions2 = roVar.f32677b;
            if (tileOverlayOptions2 != null) {
                tileOverlayOptions2.versionInfo(ro.a());
            }
        }
        synchronized (this.f32670b) {
            TileOverlay tileOverlay = this.f32672d;
            if (tileOverlay != null) {
                tileOverlay.clearTileCache();
                this.f32672d.reload();
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a() {
        return this.f32674f;
    }
}
