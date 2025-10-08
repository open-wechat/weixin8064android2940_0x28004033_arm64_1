package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.TrailOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass76;
import com.tencent.mapsdk.internal.tk.AnonymousClass77;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class oj extends nh<ok> {
    public oj(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new oi(this, (ok) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<ok> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass76>) tkVar.new AnonymousClass76((TrailOverlayInfo) ngVar.f32005d), (tk.AnonymousClass76) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<ok> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass77(ngVar.e_(), (TrailOverlayInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<ok> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<ok> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized oi b(ok okVar) {
        return (oi) super.b((oj) okVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    private ng<ok> a(ok okVar) {
        return new oi(this, okVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
        boolean zN = this.f32006a.n();
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            zN |= ((ok) ((oi) ((Map.Entry) it.next()).getValue()).f32005d).getIsAnimate();
        }
        if (zN) {
            this.f32006a.f33087j.f31963y = true;
        }
    }
}
