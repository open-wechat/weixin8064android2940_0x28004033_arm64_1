package ld1;

/* loaded from: classes8.dex */
public class e extends d {
    @Override // ld1.d, ld1.b
    public a b(od1.a aVar) {
        return d.i(aVar) == 13 ? a.MATCHED : a.NOT_MATCHED;
    }

    @Override // ld1.d, ld1.b
    public b c() {
        return new e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ld1.d, ld1.b
    public od1.b d(od1.b bVar) throws Throwable {
        super.d(bVar);
        ((od1.f) bVar).b("Sec-WebSocket-Version", "13");
        return bVar;
    }
}
