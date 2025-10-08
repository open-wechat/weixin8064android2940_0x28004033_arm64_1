package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240419d;

    /* renamed from: e, reason: collision with root package name */
    public qp f240420e;

    /* renamed from: f, reason: collision with root package name */
    public ab f240421f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240422g = new boolean[4];

    static {
        new gp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gp parseFrom(byte[] bArr) {
        return (gp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gp)) {
            return false;
        }
        gp gpVar = (gp) fVar;
        return oy0.f.a(Integer.valueOf(this.f240419d), Integer.valueOf(gpVar.f240419d)) && oy0.f.a(this.f240420e, gpVar.f240420e) && oy0.f.a(this.f240421f, gpVar.f240421f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240422g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240419d);
            }
            qp qpVar = this.f240420e;
            if (qpVar != null && zArr[2]) {
                aVar.i(2, qpVar.computeSize());
                this.f240420e.writeFields(aVar);
            }
            ab abVar = this.f240421f;
            if (abVar != null && zArr[3]) {
                aVar.i(3, abVar.computeSize());
                this.f240421f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240419d) : 0;
            qp qpVar2 = this.f240420e;
            if (qpVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, qpVar2.computeSize());
            }
            ab abVar2 = this.f240421f;
            return (abVar2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, abVar2.computeSize());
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
            this.f240419d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qp qpVar3 = new qp();
                if (bArr != null && bArr.length > 0) {
                    qpVar3.parseFrom(bArr);
                }
                this.f240420e = qpVar3;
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
            ab abVar3 = new ab();
            if (bArr2 != null && bArr2.length > 0) {
                abVar3.parseFrom(bArr2);
            }
            this.f240421f = abVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
