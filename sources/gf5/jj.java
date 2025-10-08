package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241333d;

    /* renamed from: e, reason: collision with root package name */
    public long f241334e;

    /* renamed from: f, reason: collision with root package name */
    public long f241335f;

    /* renamed from: g, reason: collision with root package name */
    public String f241336g;

    /* renamed from: h, reason: collision with root package name */
    public String f241337h;

    /* renamed from: i, reason: collision with root package name */
    public long f241338i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f241339m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f241340n;

    /* renamed from: o, reason: collision with root package name */
    public int f241341o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f241342p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f241343q = new boolean[11];

    static {
        new jj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jj parseFrom(byte[] bArr) {
        return (jj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jj)) {
            return false;
        }
        jj jjVar = (jj) fVar;
        return oy0.f.a(this.f241333d, jjVar.f241333d) && oy0.f.a(Long.valueOf(this.f241334e), Long.valueOf(jjVar.f241334e)) && oy0.f.a(Long.valueOf(this.f241335f), Long.valueOf(jjVar.f241335f)) && oy0.f.a(this.f241336g, jjVar.f241336g) && oy0.f.a(this.f241337h, jjVar.f241337h) && oy0.f.a(Long.valueOf(this.f241338i), Long.valueOf(jjVar.f241338i)) && oy0.f.a(Boolean.valueOf(this.f241339m), Boolean.valueOf(jjVar.f241339m)) && oy0.f.a(Boolean.valueOf(this.f241340n), Boolean.valueOf(jjVar.f241340n)) && oy0.f.a(Integer.valueOf(this.f241341o), Integer.valueOf(jjVar.f241341o)) && oy0.f.a(this.f241342p, jjVar.f241342p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241342p;
        boolean[] zArr = this.f241343q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241333d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241334e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f241335f);
            }
            String str2 = this.f241336g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f241337h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            if (zArr[6]) {
                aVar.h(6, this.f241338i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f241339m);
            }
            if (zArr[8]) {
                aVar.a(8, this.f241340n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241341o);
            }
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f241333d;
            int iJ = (str4 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str4);
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f241334e);
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f241335f);
            }
            String str5 = this.f241336g;
            if (str5 != null && zArr[4]) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f241337h;
            if (str6 != null && zArr[5]) {
                iJ += gl5.a.j(5, str6);
            }
            if (zArr[6]) {
                iJ += gl5.a.h(6, this.f241338i);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f241339m);
            }
            if (zArr[8]) {
                iJ += gl5.a.a(8, this.f241340n);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f241341o);
            }
            return iJ + gl5.a.g(10, 8, linkedList);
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
        switch (iIntValue) {
            case 1:
                this.f241333d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241334e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241335f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241336g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241337h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241338i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241339m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241340n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241341o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ij ijVar = new ij();
                    if (bArr != null && bArr.length > 0) {
                        ijVar.parseFrom(bArr);
                    }
                    linkedList.add(ijVar);
                }
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
