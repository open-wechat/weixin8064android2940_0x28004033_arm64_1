package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244750d;

    /* renamed from: e, reason: collision with root package name */
    public pr f244751e;

    /* renamed from: f, reason: collision with root package name */
    public int f244752f;

    /* renamed from: g, reason: collision with root package name */
    public long f244753g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244754h = new boolean[5];

    static {
        new tp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tp parseFrom(byte[] bArr) {
        return (tp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) fVar;
        return oy0.f.a(Integer.valueOf(this.f244750d), Integer.valueOf(tpVar.f244750d)) && oy0.f.a(this.f244751e, tpVar.f244751e) && oy0.f.a(Integer.valueOf(this.f244752f), Integer.valueOf(tpVar.f244752f)) && oy0.f.a(Long.valueOf(this.f244753g), Long.valueOf(tpVar.f244753g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244754h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244750d);
            }
            pr prVar = this.f244751e;
            if (prVar != null && zArr[2]) {
                aVar.i(2, prVar.computeSize());
                this.f244751e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244752f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f244753g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244750d) : 0;
            pr prVar2 = this.f244751e;
            if (prVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, prVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244752f);
            }
            return zArr[4] ? iE + gl5.a.h(4, this.f244753g) : iE;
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
            this.f244750d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f244752f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244753g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            pr prVar3 = new pr();
            if (bArr != null && bArr.length > 0) {
                prVar3.parseFrom(bArr);
            }
            this.f244751e = prVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
