package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ev extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public vf f239724d;

    /* renamed from: e, reason: collision with root package name */
    public String f239725e;

    /* renamed from: f, reason: collision with root package name */
    public String f239726f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239727g = new boolean[4];

    static {
        new ev();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ev parseFrom(byte[] bArr) {
        return (ev) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ev)) {
            return false;
        }
        ev evVar = (ev) fVar;
        return oy0.f.a(this.f239724d, evVar.f239724d) && oy0.f.a(this.f239725e, evVar.f239725e) && oy0.f.a(this.f239726f, evVar.f239726f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ev();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239727g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            vf vfVar = this.f239724d;
            if (vfVar != null && zArr[1]) {
                aVar.i(1, vfVar.computeSize());
                this.f239724d.writeFields(aVar);
            }
            String str = this.f239725e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f239726f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            vf vfVar2 = this.f239724d;
            if (vfVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, vfVar2.computeSize());
            }
            String str3 = this.f239725e;
            if (str3 != null && zArr[2]) {
                iJ += gl5.a.j(2, str3);
            }
            String str4 = this.f239726f;
            return (str4 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str4);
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
            if (iIntValue == 2) {
                this.f239725e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f239726f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vf vfVar3 = new vf();
            if (bArr != null && bArr.length > 0) {
                vfVar3.parseFrom(bArr);
            }
            this.f239724d = vfVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
