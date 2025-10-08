package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ig f246471d;

    /* renamed from: e, reason: collision with root package name */
    public long f246472e;

    /* renamed from: f, reason: collision with root package name */
    public long f246473f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246474g = new boolean[4];

    static {
        new yv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yv parseFrom(byte[] bArr) {
        return (yv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yv)) {
            return false;
        }
        yv yvVar = (yv) fVar;
        return oy0.f.a(this.f246471d, yvVar.f246471d) && oy0.f.a(Long.valueOf(this.f246472e), Long.valueOf(yvVar.f246472e)) && oy0.f.a(Long.valueOf(this.f246473f), Long.valueOf(yvVar.f246473f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246474g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ig igVar = this.f246471d;
            if (igVar != null && zArr[1]) {
                aVar.i(1, igVar.computeSize());
                this.f246471d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246472e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f246473f);
            }
            return 0;
        }
        if (i16 == 1) {
            ig igVar2 = this.f246471d;
            if (igVar2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, igVar2.computeSize());
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f246472e);
            }
            return zArr[3] ? iH + gl5.a.h(3, this.f246473f) : iH;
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
                this.f246472e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f246473f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ig igVar3 = new ig();
            if (bArr != null && bArr.length > 0) {
                igVar3.parseFrom(bArr);
            }
            this.f246471d = igVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
