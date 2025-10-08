package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239034d;

    /* renamed from: e, reason: collision with root package name */
    public int f239035e;

    /* renamed from: f, reason: collision with root package name */
    public int f239036f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f239037g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239038h = new boolean[5];

    static {
        new cp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cp parseFrom(byte[] bArr) {
        return (cp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cp)) {
            return false;
        }
        cp cpVar = (cp) fVar;
        return oy0.f.a(Integer.valueOf(this.f239034d), Integer.valueOf(cpVar.f239034d)) && oy0.f.a(Integer.valueOf(this.f239035e), Integer.valueOf(cpVar.f239035e)) && oy0.f.a(Integer.valueOf(this.f239036f), Integer.valueOf(cpVar.f239036f)) && oy0.f.a(this.f239037g, cpVar.f239037g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239037g;
        boolean[] zArr = this.f239038h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239034d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239035e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239036f);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239034d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239035e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239036f);
            }
            return iE + gl5.a.g(4, 8, linkedList);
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
            this.f239034d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239035e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239036f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f9 f9Var = new f9();
            if (bArr != null && bArr.length > 0) {
                f9Var.parseFrom(bArr);
            }
            linkedList.add(f9Var);
        }
        zArr[4] = true;
        return 0;
    }
}
