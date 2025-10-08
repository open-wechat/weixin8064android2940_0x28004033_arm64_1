package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public wq4.jd f238478d;

    /* renamed from: e, reason: collision with root package name */
    public String f238479e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238480f = new boolean[3];

    static {
        new b40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) fVar;
        return oy0.f.a(this.f238478d, b40Var.f238478d) && oy0.f.a(this.f238479e, b40Var.f238479e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238480f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.f238478d;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.f238478d.writeFields(aVar);
            }
            String str = this.f238479e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.f238478d;
            if (jdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str2 = this.f238479e;
            return (str2 == null || !zArr[2]) ? i17 : i17 + gl5.a.j(2, str2);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.f238479e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            wq4.jd jdVar3 = new wq4.jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            this.f238478d = jdVar3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b40) super.parseFrom(bArr);
    }
}
