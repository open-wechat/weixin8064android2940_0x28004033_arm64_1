package xd;

import com.tencent.mm.weapp_core.WsBinding;

/* loaded from: classes8.dex */
public final class d implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f422529d;

    public d(g gVar) {
        this.f422529d = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public final void onDestroy() {
        ((WsBinding) ((oh5.n) this.f422529d.f422538a).getValue()).destroy();
    }
}
