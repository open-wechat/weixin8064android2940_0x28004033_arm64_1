package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240471d;

    /* renamed from: e, reason: collision with root package name */
    public String f240472e;

    /* renamed from: f, reason: collision with root package name */
    public mz f240473f;

    /* renamed from: g, reason: collision with root package name */
    public int f240474g;

    /* renamed from: h, reason: collision with root package name */
    public long f240475h;

    /* renamed from: i, reason: collision with root package name */
    public String f240476i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240477m = new boolean[7];

    static {
        new gy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gy parseFrom(byte[] bArr) {
        return (gy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gy)) {
            return false;
        }
        gy gyVar = (gy) fVar;
        return oy0.f.a(this.f240471d, gyVar.f240471d) && oy0.f.a(this.f240472e, gyVar.f240472e) && oy0.f.a(this.f240473f, gyVar.f240473f) && oy0.f.a(Integer.valueOf(this.f240474g), Integer.valueOf(gyVar.f240474g)) && oy0.f.a(Long.valueOf(this.f240475h), Long.valueOf(gyVar.f240475h)) && oy0.f.a(this.f240476i, gyVar.f240476i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f240477m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240471d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240472e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            mz mzVar = this.f240473f;
            if (mzVar != null && zArr[3]) {
                aVar.i(3, mzVar.computeSize());
                this.f240473f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240474g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f240475h);
            }
            String str3 = this.f240476i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f240471d;
            if (str4 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f240472e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            mz mzVar2 = this.f240473f;
            if (mzVar2 != null && zArr[3]) {
                iH += gl5.a.i(3, mzVar2.computeSize());
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f240474g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f240475h);
            }
            String str6 = this.f240476i;
            return (str6 == null || !zArr[6]) ? iH : iH + gl5.a.j(6, str6);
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
        switch (iIntValue) {
            case 1:
                this.f240471d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240472e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mz mzVar3 = new mz();
                    if (bArr != null && bArr.length > 0) {
                        mzVar3.parseFrom(bArr);
                    }
                    this.f240473f = mzVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f240474g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240475h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240476i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
