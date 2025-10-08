package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class v80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245306d;

    /* renamed from: e, reason: collision with root package name */
    public String f245307e;

    /* renamed from: f, reason: collision with root package name */
    public String f245308f;

    /* renamed from: g, reason: collision with root package name */
    public String f245309g;

    /* renamed from: h, reason: collision with root package name */
    public String f245310h;

    /* renamed from: n, reason: collision with root package name */
    public String f245313n;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f245311i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f245312m = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f245314o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f245315p = new boolean[10];

    static {
        new v80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v80 parseFrom(byte[] bArr) {
        return (v80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v80)) {
            return false;
        }
        v80 v80Var = (v80) fVar;
        return oy0.f.a(this.f245306d, v80Var.f245306d) && oy0.f.a(this.f245307e, v80Var.f245307e) && oy0.f.a(this.f245308f, v80Var.f245308f) && oy0.f.a(this.f245309g, v80Var.f245309g) && oy0.f.a(this.f245310h, v80Var.f245310h) && oy0.f.a(this.f245311i, v80Var.f245311i) && oy0.f.a(this.f245312m, v80Var.f245312m) && oy0.f.a(this.f245313n, v80Var.f245313n) && oy0.f.a(this.f245314o, v80Var.f245314o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245314o;
        LinkedList linkedList2 = this.f245312m;
        LinkedList linkedList3 = this.f245311i;
        boolean[] zArr = this.f245315p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245306d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245307e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245308f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f245309g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f245310h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            aVar.g(6, 8, linkedList3);
            aVar.g(7, 8, linkedList2);
            String str6 = this.f245313n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            aVar.g(9, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f245306d;
            int iJ = (str7 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str7);
            String str8 = this.f245307e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f245308f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f245309g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f245310h;
            if (str11 != null && zArr[5]) {
                iJ += gl5.a.j(5, str11);
            }
            int iG = iJ + gl5.a.g(6, 8, linkedList3) + gl5.a.g(7, 8, linkedList2);
            String str12 = this.f245313n;
            if (str12 != null && zArr[8]) {
                iG += gl5.a.j(8, str12);
            }
            return iG + gl5.a.g(9, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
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
                this.f245306d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245307e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245308f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245309g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245310h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t90 t90Var = new t90();
                    if (bArr != null && bArr.length > 0) {
                        t90Var.parseFrom(bArr);
                    }
                    linkedList3.add(t90Var);
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    t90 t90Var2 = new t90();
                    if (bArr2 != null && bArr2.length > 0) {
                        t90Var2.parseFrom(bArr2);
                    }
                    linkedList2.add(t90Var2);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f245313n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    s90 s90Var = new s90();
                    if (bArr3 != null && bArr3.length > 0) {
                        s90Var.parseFrom(bArr3);
                    }
                    linkedList.add(s90Var);
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
