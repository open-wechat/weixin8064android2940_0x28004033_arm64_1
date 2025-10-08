package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class te extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244667d;

    /* renamed from: e, reason: collision with root package name */
    public we f244668e;

    /* renamed from: f, reason: collision with root package name */
    public ve f244669f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244670g = new boolean[4];

    static {
        new te();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public te parseFrom(byte[] bArr) {
        return (te) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof te)) {
            return false;
        }
        te teVar = (te) fVar;
        return oy0.f.a(Integer.valueOf(this.f244667d), Integer.valueOf(teVar.f244667d)) && oy0.f.a(this.f244668e, teVar.f244668e) && oy0.f.a(this.f244669f, teVar.f244669f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new te();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244670g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244667d);
            }
            we weVar = this.f244668e;
            if (weVar != null && zArr[2]) {
                aVar.i(2, weVar.computeSize());
                this.f244668e.writeFields(aVar);
            }
            ve veVar = this.f244669f;
            if (veVar != null && zArr[3]) {
                aVar.i(3, veVar.computeSize());
                this.f244669f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244667d) : 0;
            we weVar2 = this.f244668e;
            if (weVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, weVar2.computeSize());
            }
            ve veVar2 = this.f244669f;
            return (veVar2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, veVar2.computeSize());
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
        if (iIntValue == 1) {
            this.f244667d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                we weVar3 = new we();
                if (bArr != null && bArr.length > 0) {
                    weVar3.parseFrom(bArr);
                }
                this.f244668e = weVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ve veVar3 = new ve();
            if (bArr2 != null && bArr2.length > 0) {
                veVar3.parseFrom(bArr2);
            }
            this.f244669f = veVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
