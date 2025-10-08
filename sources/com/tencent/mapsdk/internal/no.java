package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.ArcLineOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass72;
import com.tencent.mapsdk.internal.tk.AnonymousClass73;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class no extends nh<np> {
    public no(tk tkVar) {
        super(tkVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new nn(this, (np) niVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<np> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass72>) tkVar.new AnonymousClass72((ArcLineOverlayInfo) ngVar.f32005d), (tk.AnonymousClass72) 0L)).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<np> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass73(ngVar.e_(), (ArcLineOverlayInfo) ngVar.f32005d));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<np> ngVar) {
        this.f32006a.c(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<np> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized nn b(np npVar) {
        return (nn) super.b((no) npVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    private ng<np> a(np npVar) {
        return new nn(this, npVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
        boolean zN = this.f32006a.n();
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            zN |= ((np) ((nn) ((Map.Entry) it.next()).getValue()).f32005d).getIsAnimate();
        }
        if (zN) {
            this.f32006a.f33087j.f31963y = true;
        }
    }
}
