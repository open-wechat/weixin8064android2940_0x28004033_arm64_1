package s64;

import java.io.ByteArrayOutputStream;

/* loaded from: classes14.dex */
public final class e implements dm.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352282d;

    public e(r rVar) {
        this.f352282d = rVar;
    }

    @Override // dm.e
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.e
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }

    @Override // dm.e
    public int x(String str, dm.f fVar, dm.g gVar) {
        r rVar = this.f352282d;
        r.a(rVar);
        if (str == null || !rVar.f352324b.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new c(rVar, str, fVar, str, gVar));
        return 1;
    }

    @Override // dm.e
    public int y(String str, dm.g gVar) {
        r rVar = this.f352282d;
        r.a(rVar);
        if (str == null || !rVar.f352324b.containsKey(str)) {
            return 0;
        }
        ah0.v.N("MicroMsg.Cdn.ThreadName", new d(rVar, str, gVar, str));
        return 1;
    }
}
