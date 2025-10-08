package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f239472d;

    /* renamed from: f, reason: collision with root package name */
    public String f239474f;

    /* renamed from: g, reason: collision with root package name */
    public String f239475g;

    /* renamed from: h, reason: collision with root package name */
    public int f239476h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239473e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239477i = new boolean[6];

    static {
        new e10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e10 parseFrom(byte[] bArr) {
        return (e10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e10)) {
            return false;
        }
        e10 e10Var = (e10) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239472d), Boolean.valueOf(e10Var.f239472d)) && oy0.f.a(this.f239473e, e10Var.f239473e) && oy0.f.a(this.f239474f, e10Var.f239474f) && oy0.f.a(this.f239475g, e10Var.f239475g) && oy0.f.a(Integer.valueOf(this.f239476h), Integer.valueOf(e10Var.f239476h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239473e;
        boolean[] zArr = this.f239477i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239472d);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f239474f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f239475g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239476h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = (zArr[1] ? 0 + gl5.a.a(1, this.f239472d) : 0) + gl5.a.g(2, 8, linkedList);
            String str3 = this.f239474f;
            if (str3 != null && zArr[3]) {
                iA += gl5.a.j(3, str3);
            }
            String str4 = this.f239475g;
            if (str4 != null && zArr[4]) {
                iA += gl5.a.j(4, str4);
            }
            return zArr[5] ? iA + gl5.a.e(5, this.f239476h) : iA;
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
            this.f239472d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f239474f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f239475g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f239476h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            e30 e30Var = new e30();
            if (bArr != null && bArr.length > 0) {
                e30Var.parseFrom(bArr);
            }
            linkedList.add(e30Var);
        }
        zArr[2] = true;
        return 0;
    }
}
