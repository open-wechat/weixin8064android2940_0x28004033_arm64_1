package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f4 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f239829e;

    /* renamed from: f, reason: collision with root package name */
    public int f239830f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239828d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239831g = new boolean[4];

    static {
        new f4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f4 parseFrom(byte[] bArr) {
        return (f4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) fVar;
        return oy0.f.a(this.f239828d, f4Var.f239828d) && oy0.f.a(this.f239829e, f4Var.f239829e) && oy0.f.a(Integer.valueOf(this.f239830f), Integer.valueOf(f4Var.f239830f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239828d;
        boolean[] zArr = this.f239831g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList);
            String str = this.f239829e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239830f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList) + 0;
            String str2 = this.f239829e;
            if (str2 != null && zArr[2]) {
                iG += gl5.a.j(2, str2);
            }
            return zArr[3] ? iG + gl5.a.e(3, this.f239830f) : iG;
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
            linkedList.add(aVar3.k(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239829e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239830f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
