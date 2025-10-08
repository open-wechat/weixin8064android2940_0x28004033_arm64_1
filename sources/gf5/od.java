package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class od extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243012d;

    /* renamed from: e, reason: collision with root package name */
    public int f243013e;

    /* renamed from: f, reason: collision with root package name */
    public String f243014f;

    /* renamed from: g, reason: collision with root package name */
    public long f243015g;

    /* renamed from: h, reason: collision with root package name */
    public String f243016h;

    /* renamed from: i, reason: collision with root package name */
    public String f243017i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f243018m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f243019n = new boolean[8];

    static {
        new od();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public od parseFrom(byte[] bArr) {
        return (od) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof od)) {
            return false;
        }
        od odVar = (od) fVar;
        return oy0.f.a(Integer.valueOf(this.f243012d), Integer.valueOf(odVar.f243012d)) && oy0.f.a(Integer.valueOf(this.f243013e), Integer.valueOf(odVar.f243013e)) && oy0.f.a(this.f243014f, odVar.f243014f) && oy0.f.a(Long.valueOf(this.f243015g), Long.valueOf(odVar.f243015g)) && oy0.f.a(this.f243016h, odVar.f243016h) && oy0.f.a(this.f243017i, odVar.f243017i) && oy0.f.a(this.f243018m, odVar.f243018m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new od();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243018m;
        boolean[] zArr = this.f243019n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243012d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243013e);
            }
            String str = this.f243014f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243015g);
            }
            String str2 = this.f243016h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f243017i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243012d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243013e);
            }
            String str4 = this.f243014f;
            if (str4 != null && zArr[3]) {
                iE += gl5.a.j(3, str4);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f243015g);
            }
            String str5 = this.f243016h;
            if (str5 != null && zArr[5]) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f243017i;
            if (str6 != null && zArr[6]) {
                iE += gl5.a.j(6, str6);
            }
            return iE + gl5.a.g(7, 8, linkedList);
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
                this.f243012d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243013e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243014f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243015g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243016h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243017i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    pd pdVar = new pd();
                    if (bArr != null && bArr.length > 0) {
                        pdVar.parseFrom(bArr);
                    }
                    linkedList.add(pdVar);
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
