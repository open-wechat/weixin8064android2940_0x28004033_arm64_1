package la4;

import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f297027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f297028e;

    public g(o oVar, TinkerSyncResponse tinkerSyncResponse) {
        this.f297028e = oVar;
        this.f297027d = tinkerSyncResponse;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f297028e.vb(this.f297027d);
    }
}
