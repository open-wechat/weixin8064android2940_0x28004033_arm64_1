package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public mz f246799d;

    /* renamed from: e, reason: collision with root package name */
    public String f246800e;

    /* renamed from: f, reason: collision with root package name */
    public long f246801f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246802g = new boolean[4];

    static {
        new zz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zz parseFrom(byte[] bArr) {
        return (zz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zz)) {
            return false;
        }
        zz zzVar = (zz) fVar;
        return oy0.f.a(this.f246799d, zzVar.f246799d) && oy0.f.a(this.f246800e, zzVar.f246800e) && oy0.f.a(Long.valueOf(this.f246801f), Long.valueOf(zzVar.f246801f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246802g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            mz mzVar = this.f246799d;
            if (mzVar != null && zArr[1]) {
                aVar.i(1, mzVar.computeSize());
                this.f246799d.writeFields(aVar);
            }
            String str = this.f246800e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f246801f);
            }
            return 0;
        }
        if (i16 == 1) {
            mz mzVar2 = this.f246799d;
            if (mzVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, mzVar2.computeSize());
            }
            String str2 = this.f246800e;
            if (str2 != null && zArr[2]) {
                iJ += gl5.a.j(2, str2);
            }
            return zArr[3] ? iJ + gl5.a.h(3, this.f246801f) : iJ;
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
                this.f246800e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f246801f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            mz mzVar3 = new mz();
            if (bArr != null && bArr.length > 0) {
                mzVar3.parseFrom(bArr);
            }
            this.f246799d = mzVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
