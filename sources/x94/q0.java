package x94;

import java.io.ByteArrayOutputStream;
import wq4.na6;

/* loaded from: classes10.dex */
public class q0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f421737d;

    public q0(r0 r0Var, l0 l0Var) {
        this.f421737d = r0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (fVar == null || fVar.field_toltalLength <= 0) {
            return 0;
        }
        r0 r0Var = this.f421737d;
        if (!r0Var.f421741c.containsKey(str)) {
            return 0;
        }
        na6 na6Var = (na6) r0Var.f421741c.get(str);
        long j16 = fVar.field_finishedLength;
        na6Var.f405544e = j16;
        na6Var.f405545f = r0Var.a(j16, fVar.field_toltalLength);
        na6Var.f405546g = fVar.field_toltalLength;
        r0Var.f421741c.put(str, na6Var);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
