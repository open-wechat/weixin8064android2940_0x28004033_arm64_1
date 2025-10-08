package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.MarkerInfo;

/* loaded from: classes11.dex */
public final class od extends nh<oe> {
    public od(tk tkVar) {
        super(tkVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<oe> ngVar) {
        ngVar.a(this.f32006a.a((MarkerInfo) ngVar.f32005d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<oe> ngVar) {
        this.f32006a.a(ngVar.e_(), (MarkerInfo) ngVar.f32005d);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<oe> ngVar) {
        this.f32006a.b(ngVar.e_());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<oe> ngVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized oc a(int i16) {
        return (oc) super.a(i16);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new oc(this, (oe) niVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.tencent.mapsdk.internal.nh
    public synchronized oc b(oe oeVar) {
        return (oc) super.b((od) oeVar);
    }

    private oc a(oe oeVar) {
        return new oc(this, oeVar);
    }

    public final int a(long j16) {
        tk tkVar = this.f32006a;
        if (tkVar == null || j16 == 0) {
            return 0;
        }
        return tkVar.a(j16);
    }
}
