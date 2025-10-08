package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238084d;

    /* renamed from: e, reason: collision with root package name */
    public String f238085e;

    /* renamed from: f, reason: collision with root package name */
    public String f238086f;

    /* renamed from: h, reason: collision with root package name */
    public int f238088h;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f238087g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238089i = new boolean[6];

    static {
        new a10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a10 parseFrom(byte[] bArr) {
        return (a10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) fVar;
        return oy0.f.a(this.f238084d, a10Var.f238084d) && oy0.f.a(this.f238085e, a10Var.f238085e) && oy0.f.a(this.f238086f, a10Var.f238086f) && oy0.f.a(this.f238087g, a10Var.f238087g) && oy0.f.a(Integer.valueOf(this.f238088h), Integer.valueOf(a10Var.f238088h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238087g;
        int iJ = 0;
        boolean[] zArr = this.f238089i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238084d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238085e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238086f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList);
            if (zArr[5]) {
                aVar.e(5, this.f238088h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238084d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f238085e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f238086f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            int iG = iJ + gl5.a.g(4, 1, linkedList);
            return zArr[5] ? iG + gl5.a.e(5, this.f238088h) : iG;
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
            this.f238084d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238085e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238086f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            linkedList.add(aVar3.k(iIntValue));
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238088h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
