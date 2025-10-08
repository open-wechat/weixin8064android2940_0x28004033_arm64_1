package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242296d;

    /* renamed from: e, reason: collision with root package name */
    public qc f242297e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f242298f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242299g = new boolean[4];

    static {
        new mc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mc parseFrom(byte[] bArr) {
        return (mc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc)) {
            return false;
        }
        mc mcVar = (mc) fVar;
        return oy0.f.a(Integer.valueOf(this.f242296d), Integer.valueOf(mcVar.f242296d)) && oy0.f.a(this.f242297e, mcVar.f242297e) && oy0.f.a(this.f242298f, mcVar.f242298f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242298f;
        boolean[] zArr = this.f242299g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242296d);
            }
            qc qcVar = this.f242297e;
            if (qcVar != null && zArr[2]) {
                aVar.i(2, qcVar.computeSize());
                this.f242297e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242296d) : 0;
            qc qcVar2 = this.f242297e;
            if (qcVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, qcVar2.computeSize());
            }
            return iE + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
            this.f242296d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qc qcVar3 = new qc();
                if (bArr != null && bArr.length > 0) {
                    qcVar3.parseFrom(bArr);
                }
                this.f242297e = qcVar3;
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
            oc ocVar = new oc();
            if (bArr2 != null && bArr2.length > 0) {
                ocVar.parseFrom(bArr2);
            }
            linkedList.add(ocVar);
        }
        zArr[3] = true;
        return 0;
    }
}
