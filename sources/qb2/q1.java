package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tn f334806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f334807e;

    public q1(tn tnVar, g gVar) {
        this.f334806d = tnVar;
        this.f334807e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tn tnVar = this.f334806d;
        if (tnVar != null) {
            tn.b(tnVar, false, -1, sn.f108305g, null, null, 0, this.f334807e.f334374b, "combo err", null, 16, null);
        }
    }
}
