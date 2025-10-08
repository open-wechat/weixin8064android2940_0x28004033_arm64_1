package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ku extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241748d;

    /* renamed from: e, reason: collision with root package name */
    public ju f241749e;

    /* renamed from: f, reason: collision with root package name */
    public int f241750f;

    /* renamed from: g, reason: collision with root package name */
    public int f241751g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241752h = new boolean[5];

    static {
        new ku();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ku parseFrom(byte[] bArr) {
        return (ku) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ku)) {
            return false;
        }
        ku kuVar = (ku) fVar;
        return oy0.f.a(Integer.valueOf(this.f241748d), Integer.valueOf(kuVar.f241748d)) && oy0.f.a(this.f241749e, kuVar.f241749e) && oy0.f.a(Integer.valueOf(this.f241750f), Integer.valueOf(kuVar.f241750f)) && oy0.f.a(Integer.valueOf(this.f241751g), Integer.valueOf(kuVar.f241751g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ku();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241752h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241748d);
            }
            ju juVar = this.f241749e;
            if (juVar != null && zArr[2]) {
                aVar.i(2, juVar.computeSize());
                this.f241749e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241750f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241751g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241748d) : 0;
            ju juVar2 = this.f241749e;
            if (juVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, juVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241750f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f241751g) : iE;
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
            this.f241748d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f241750f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f241751g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ju juVar3 = new ju();
            if (bArr != null && bArr.length > 0) {
                juVar3.parseFrom(bArr);
            }
            this.f241749e = juVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
