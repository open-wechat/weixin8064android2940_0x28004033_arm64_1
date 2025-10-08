package xd;

import com.tencent.mm.weapp_core.WsBinding;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f422519d;

    public b(g gVar) {
        this.f422519d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((WsBinding) ((oh5.n) this.f422519d.f422538a).getValue()).suspend();
    }
}
