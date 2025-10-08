package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.ScatterPlotInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass74;
import com.tencent.mapsdk.internal.tk.AnonymousClass75;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class og extends nh<oh> {
    public og(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new of(this, (oh) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<oh> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass74>) tkVar.new AnonymousClass74((ScatterPlotInfo) ngVar.f32005d), (tk.AnonymousClass74) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<oh> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass75(ngVar.e_(), (ScatterPlotInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<oh> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<oh> ngVar) {
    }

    @Override // com.tencent.mapsdk.internal.nh
    public synchronized of b(oh ohVar) {
        return (of) super.b((og) ohVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    private ng<oh> a(oh ohVar) {
        return new of(this, ohVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
        boolean zN = this.f32006a.n();
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            zN |= ((oh) ((of) ((Map.Entry) it.next()).getValue()).f32005d).isAnimate();
        }
        if (zN) {
            this.f32006a.f33087j.f31963y = true;
        }
    }
}
