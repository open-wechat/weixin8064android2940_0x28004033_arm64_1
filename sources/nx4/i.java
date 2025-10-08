package nx4;

import wk5.n0;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f315283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f315283d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f315283d.f315284a.f315264l.getStringExtra("KMultiRecordPreviewViewModel");
        if (stringExtra == null || n0.K(stringExtra)) {
            return null;
        }
        ky4.b bVar = new ky4.b();
        kotlin.jvm.internal.o.d(stringExtra);
        bVar.fromXml(stringExtra);
        return bVar;
    }
}
