package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ec f241609d;

    /* renamed from: e, reason: collision with root package name */
    public ec f241610e;

    /* renamed from: f, reason: collision with root package name */
    public int f241611f;

    /* renamed from: g, reason: collision with root package name */
    public int f241612g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241613h = new boolean[5];

    static {
        new kc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kc parseFrom(byte[] bArr) {
        return (kc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kc)) {
            return false;
        }
        kc kcVar = (kc) fVar;
        return oy0.f.a(this.f241609d, kcVar.f241609d) && oy0.f.a(this.f241610e, kcVar.f241610e) && oy0.f.a(Integer.valueOf(this.f241611f), Integer.valueOf(kcVar.f241611f)) && oy0.f.a(Integer.valueOf(this.f241612g), Integer.valueOf(kcVar.f241612g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241613h;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ec ecVar = this.f241609d;
            if (ecVar != null && zArr[1]) {
                aVar.i(1, ecVar.computeSize());
                this.f241609d.writeFields(aVar);
            }
            ec ecVar2 = this.f241610e;
            if (ecVar2 != null && zArr[2]) {
                aVar.i(2, ecVar2.computeSize());
                this.f241610e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241611f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241612g);
            }
            return 0;
        }
        if (i16 == 1) {
            ec ecVar3 = this.f241609d;
            if (ecVar3 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, ecVar3.computeSize());
            }
            ec ecVar4 = this.f241610e;
            if (ecVar4 != null && zArr[2]) {
                iE += gl5.a.i(2, ecVar4.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241611f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f241612g) : iE;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ec ecVar5 = new ec();
                if (bArr != null && bArr.length > 0) {
                    ecVar5.parseFrom(bArr);
                }
                this.f241609d = ecVar5;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f241611f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f241612g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ec ecVar6 = new ec();
            if (bArr2 != null && bArr2.length > 0) {
                ecVar6.parseFrom(bArr2);
            }
            this.f241610e = ecVar6;
        }
        zArr[2] = true;
        return 0;
    }
}
