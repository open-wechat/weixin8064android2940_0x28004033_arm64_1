package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.GroundOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass80;
import com.tencent.mapsdk.internal.tk.AnonymousClass81;

/* loaded from: classes11.dex */
public final class nu extends nh<nv> {
    public nu(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new nt(this, (nv) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<nv> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass80>) tkVar.new AnonymousClass80((GroundOverlayInfo) ngVar.f32005d), (tk.AnonymousClass80) 0L)).longValue());
        ((nv) ngVar.f32005d).setBitmap(null);
        ((nv) ngVar.f32005d).setLatLngBounds(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<nv> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass81(ngVar.e_(), (GroundOverlayInfo) ngVar.f32005d));
        ((nv) ngVar.f32005d).setBitmap(null);
        ((nv) ngVar.f32005d).setLatLngBounds(null);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<nv> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<nv> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized nt b(nv nvVar) {
        return (nt) super.b((nu) nvVar);
    }

    private ng<nv> a(nv nvVar) {
        return new nt(this, nvVar);
    }
}
