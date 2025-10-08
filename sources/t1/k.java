package t1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f360151a;

    public k(di5.p pVar) {
        this.f360151a = pVar;
    }

    @Override // t1.i
    public final void dispose() {
        di5.p pVar = this.f360151a;
        synchronized (z.f360214b) {
            ((ArrayList) z.f360218f).remove(pVar);
        }
    }
}
