package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.AggregationOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass65;
import com.tencent.mapsdk.internal.tk.AnonymousClass66;
import com.tencent.mapsdk.internal.tk.AnonymousClass71;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatAggregationUnit;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class nm extends nh<nl> {
    public nm(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new nk(this, (nl) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<nl> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass65>) tkVar.new AnonymousClass65((AggregationOverlayInfo) ngVar.f32005d), (tk.AnonymousClass65) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<nl> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass66(ngVar.e_(), (AggregationOverlayInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<nl> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<nl> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized nk b(nl nlVar) {
        return (nk) super.b((nm) nlVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    private ng<nl> a(nl nlVar) {
        return new nk(this, nlVar);
    }

    public final VectorHeatAggregationUnit a(long j16, LatLng latLng) {
        tk tkVar = this.f32006a;
        if (tkVar == null) {
            return null;
        }
        return (VectorHeatAggregationUnit) tkVar.a(tkVar.new AnonymousClass71(j16, latLng), (tk.AnonymousClass71) null);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
        boolean zN = this.f32006a.n();
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            zN |= ((nl) ((nk) ((Map.Entry) it.next()).getValue()).f32005d).isAnimate();
        }
        if (zN) {
            this.f32006a.f33087j.f31963y = true;
        }
    }
}
