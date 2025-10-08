package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243221d;

    /* renamed from: f, reason: collision with root package name */
    public String f243223f;

    /* renamed from: g, reason: collision with root package name */
    public int f243224g;

    /* renamed from: h, reason: collision with root package name */
    public String f243225h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243222e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243226i = new boolean[6];

    static {
        new p3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p3 parseFrom(byte[] bArr) {
        return (p3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) fVar;
        return oy0.f.a(this.f243221d, p3Var.f243221d) && oy0.f.a(this.f243222e, p3Var.f243222e) && oy0.f.a(this.f243223f, p3Var.f243223f) && oy0.f.a(Integer.valueOf(this.f243224g), Integer.valueOf(p3Var.f243224g)) && oy0.f.a(this.f243225h, p3Var.f243225h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243222e;
        int iJ = 0;
        boolean[] zArr = this.f243226i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243221d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f243223f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243224g);
            }
            String str3 = this.f243225h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243221d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            String str5 = this.f243223f;
            if (str5 != null && zArr[3]) {
                iG += gl5.a.j(3, str5);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f243224g);
            }
            String str6 = this.f243225h;
            return (str6 == null || !zArr[5]) ? iG : iG + gl5.a.j(5, str6);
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
            this.f243221d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f243223f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f243224g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f243225h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            o3 o3Var = new o3();
            if (bArr != null && bArr.length > 0) {
                o3Var.parseFrom(bArr);
            }
            linkedList.add(o3Var);
        }
        zArr[2] = true;
        return 0;
    }
}
