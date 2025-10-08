package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nq f242511d;

    /* renamed from: e, reason: collision with root package name */
    public lq f242512e;

    /* renamed from: f, reason: collision with root package name */
    public float f242513f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242514g = new boolean[4];

    static {
        new mq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mq parseFrom(byte[] bArr) {
        return (mq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mq)) {
            return false;
        }
        mq mqVar = (mq) fVar;
        return oy0.f.a(this.f242511d, mqVar.f242511d) && oy0.f.a(this.f242512e, mqVar.f242512e) && oy0.f.a(Float.valueOf(this.f242513f), Float.valueOf(mqVar.f242513f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242514g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nq nqVar = this.f242511d;
            if (nqVar != null && zArr[1]) {
                aVar.i(1, nqVar.computeSize());
                this.f242511d.writeFields(aVar);
            }
            lq lqVar = this.f242512e;
            if (lqVar != null && zArr[2]) {
                aVar.i(2, lqVar.computeSize());
                this.f242512e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.d(3, this.f242513f);
            }
            return 0;
        }
        if (i16 == 1) {
            nq nqVar2 = this.f242511d;
            if (nqVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, nqVar2.computeSize());
            }
            lq lqVar2 = this.f242512e;
            if (lqVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, lqVar2.computeSize());
            }
            return zArr[3] ? i17 + gl5.a.d(3, this.f242513f) : i17;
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                nq nqVar3 = new nq();
                if (bArr != null && bArr.length > 0) {
                    nqVar3.parseFrom(bArr);
                }
                this.f242511d = nqVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f242513f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            lq lqVar3 = new lq();
            if (bArr2 != null && bArr2.length > 0) {
                lqVar3.parseFrom(bArr2);
            }
            this.f242512e = lqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
