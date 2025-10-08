package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.IntersectionOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass82;
import com.tencent.mapsdk.internal.tk.AnonymousClass83;

/* loaded from: classes11.dex */
public final class nz extends nh<ob> {
    public nz(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new oa(this, (ob) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<ob> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass82>) tkVar.new AnonymousClass82((IntersectionOverlayInfo) ngVar.f32005d), (tk.AnonymousClass82) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<ob> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass83(ngVar.e_(), (IntersectionOverlayInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<ob> ngVar) {
        this.f32006a.b(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<ob> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized oa b(ob obVar) {
        return (oa) super.b((nz) obVar);
    }

    private oa a(ob obVar) {
        return new oa(this, obVar);
    }

    public final int a(long j16) {
        tk tkVar = this.f32006a;
        if (tkVar == null || j16 == 0) {
            return 0;
        }
        return tkVar.a(j16);
    }
}
