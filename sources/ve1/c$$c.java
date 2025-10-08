package ve1;

import v55.v0;

/* loaded from: classes8.dex */
public final /* synthetic */ class c$$c implements v0 {
    @Override // v55.v0
    public final void a(Object obj) {
        n nVar = (n) obj;
        synchronized (nVar) {
            for (int i16 = 0; i16 < nVar.size(); i16++) {
                nVar.valueAt(i16).f381270a.b();
            }
        }
    }
}
