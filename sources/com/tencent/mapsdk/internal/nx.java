package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.HeatmapInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass67;
import com.tencent.mapsdk.internal.tk.AnonymousClass69;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class nx extends nh<ny> {
    public nx(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new nw(this, (ny) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<ny> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass67>) tkVar.new AnonymousClass67((HeatmapInfo) ngVar.f32005d), (tk.AnonymousClass67) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<ny> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass69(ngVar.e_(), (HeatmapInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<ny> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<ny> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized nw b(ny nyVar) {
        return (nw) super.b((nx) nyVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    private ng<ny> a(ny nyVar) {
        return new nw(this, nyVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
        boolean zN = this.f32006a.n();
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            zN |= ((ny) ((nw) ((Map.Entry) it.next()).getValue()).f32005d).isAnimate();
        }
        if (zN) {
            this.f32006a.f33087j.f31963y = true;
        }
    }
}
