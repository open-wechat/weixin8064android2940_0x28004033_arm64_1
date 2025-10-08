package ob2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class b implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f317654d;

    public b(c cVar) {
        this.f317654d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c cVar = this.f317654d;
        cVar.getClass();
        v.V(new a(cVar));
        return true;
    }
}
