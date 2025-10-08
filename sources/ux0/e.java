package ux0;

/* loaded from: classes5.dex */
public class e implements ms4.e {

    /* renamed from: d, reason: collision with root package name */
    public final tx0.a[] f376691d = {null};

    @Override // ms4.e
    public ms4.f get() {
        tx0.a[] aVarArr = this.f376691d;
        tx0.a aVar = aVarArr[0];
        if (aVar != null) {
            return aVar;
        }
        synchronized (aVarArr) {
            tx0.a[] aVarArr2 = this.f376691d;
            tx0.a aVar2 = aVarArr2[0];
            if (aVar2 != null) {
                return aVar2;
            }
            tx0.a aVar3 = new tx0.a();
            aVarArr2[0] = aVar3;
            return aVar3;
        }
    }
}
