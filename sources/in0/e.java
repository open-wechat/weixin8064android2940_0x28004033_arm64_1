package in0;

import v63.o;

/* loaded from: classes13.dex */
public final class e implements o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f271222d;

    public e(f fVar) {
        this.f271222d = fVar;
    }

    @Override // v63.o
    public final boolean a(byte[] bArr) {
        f fVar = this.f271222d;
        if (bArr != null) {
            pm0.c cVar = fVar.f271217c;
            if (cVar != null) {
                pm0.c.l(cVar, bArr, false, 2, null);
            }
            fVar.f271215a.requestRender();
        } else {
            fVar.getClass();
        }
        return false;
    }
}
