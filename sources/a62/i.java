package a62;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class i implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f1412d;

    public i(j jVar) {
        this.f1412d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        v.V(new h(this.f1412d));
        return true;
    }
}
