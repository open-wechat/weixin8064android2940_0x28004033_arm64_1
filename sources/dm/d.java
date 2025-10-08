package dm;

import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public final class d implements j {

    /* renamed from: d, reason: collision with root package name */
    public j f214920d;

    public d(j jVar) {
        this.f214920d = jVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        j jVar = this.f214920d;
        if (jVar != null) {
            jVar.N(str, byteArrayOutputStream);
        }
    }

    @Override // dm.j
    public int N5(String str, int i16, f fVar, g gVar, boolean z16) {
        j jVar = this.f214920d;
        if (jVar != null) {
            return jVar.N5(str, i16, fVar, gVar, z16);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        j jVar = this.f214920d;
        byte[] bArrW = jVar != null ? jVar.w(str, bArr) : null;
        return bArrW == null ? new byte[0] : bArrW;
    }
}
