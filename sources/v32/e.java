package v32;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes2.dex */
public final class e implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f378005d;

    public e(i iVar) {
        this.f378005d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        i iVar = this.f378005d;
        iVar.getClass();
        v.V(new c(iVar));
        return true;
    }
}
