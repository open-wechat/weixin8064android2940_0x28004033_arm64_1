package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class uv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411988d;

    /* renamed from: e, reason: collision with root package name */
    public String f411989e;

    /* renamed from: f, reason: collision with root package name */
    public int f411990f;

    /* renamed from: g, reason: collision with root package name */
    public long f411991g;

    /* renamed from: h, reason: collision with root package name */
    public String f411992h;

    /* renamed from: i, reason: collision with root package name */
    public String f411993i;

    /* renamed from: m, reason: collision with root package name */
    public kv f411994m;

    /* renamed from: n, reason: collision with root package name */
    public kl4 f411995n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f411996o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f411997p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public String f411998q;

    /* renamed from: r, reason: collision with root package name */
    public String f411999r;

    /* renamed from: s, reason: collision with root package name */
    public String f412000s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uv)) {
            return false;
        }
        uv uvVar = (uv) fVar;
        return oy0.f.a(this.BaseResponse, uvVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411988d), Integer.valueOf(uvVar.f411988d)) && oy0.f.a(this.f411989e, uvVar.f411989e) && oy0.f.a(Integer.valueOf(this.f411990f), Integer.valueOf(uvVar.f411990f)) && oy0.f.a(Long.valueOf(this.f411991g), Long.valueOf(uvVar.f411991g)) && oy0.f.a(this.f411992h, uvVar.f411992h) && oy0.f.a(this.f411993i, uvVar.f411993i) && oy0.f.a(this.f411994m, uvVar.f411994m) && oy0.f.a(this.f411995n, uvVar.f411995n) && oy0.f.a(this.f411996o, uvVar.f411996o) && oy0.f.a(this.f411997p, uvVar.f411997p) && oy0.f.a(this.f411998q, uvVar.f411998q) && oy0.f.a(this.f411999r, uvVar.f411999r) && oy0.f.a(this.f412000s, uvVar.f412000s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411997p;
        LinkedList linkedList2 = this.f411996o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411988d);
            String str = this.f411989e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f411990f);
            aVar.h(5, this.f411991g);
            String str2 = this.f411992h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f411993i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            kv kvVar = this.f411994m;
            if (kvVar != null) {
                aVar.i(8, kvVar.computeSize());
                this.f411994m.writeFields(aVar);
            }
            kl4 kl4Var = this.f411995n;
            if (kl4Var != null) {
                aVar.i(9, kl4Var.computeSize());
                this.f411995n.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 8, linkedList);
            String str4 = this.f411998q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f411999r;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f412000s;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f411988d);
            String str7 = this.f411989e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iE = i17 + gl5.a.e(4, this.f411990f) + gl5.a.h(5, this.f411991g);
            String str8 = this.f411992h;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            String str9 = this.f411993i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            kv kvVar2 = this.f411994m;
            if (kvVar2 != null) {
                iE += gl5.a.i(8, kvVar2.computeSize());
            }
            kl4 kl4Var2 = this.f411995n;
            if (kl4Var2 != null) {
                iE += gl5.a.i(9, kl4Var2.computeSize());
            }
            int iG = iE + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 8, linkedList);
            String str10 = this.f411998q;
            if (str10 != null) {
                iG += gl5.a.j(12, str10);
            }
            String str11 = this.f411999r;
            if (str11 != null) {
                iG += gl5.a.j(13, str11);
            }
            String str12 = this.f412000s;
            return str12 != null ? iG + gl5.a.j(14, str12) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        uv uvVar = (uv) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    uvVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                uvVar.f411988d = aVar3.g(iIntValue);
                return 0;
            case 3:
                uvVar.f411989e = aVar3.k(iIntValue);
                return 0;
            case 4:
                uvVar.f411990f = aVar3.g(iIntValue);
                return 0;
            case 5:
                uvVar.f411991g = aVar3.i(iIntValue);
                return 0;
            case 6:
                uvVar.f411992h = aVar3.k(iIntValue);
                return 0;
            case 7:
                uvVar.f411993i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kv kvVar3 = new kv();
                    if (bArr3 != null && bArr3.length > 0) {
                        kvVar3.parseFrom(bArr3);
                    }
                    uvVar.f411994m = kvVar3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kl4 kl4Var3 = new kl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        kl4Var3.parseFrom(bArr4);
                    }
                    uvVar.f411995n = kl4Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ue6 ue6Var = new ue6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ue6Var.parseFrom(bArr5);
                    }
                    uvVar.f411996o.add(ue6Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    c86 c86Var = new c86();
                    if (bArr6 != null && bArr6.length > 0) {
                        c86Var.parseFrom(bArr6);
                    }
                    uvVar.f411997p.add(c86Var);
                }
                return 0;
            case 12:
                uvVar.f411998q = aVar3.k(iIntValue);
                return 0;
            case 13:
                uvVar.f411999r = aVar3.k(iIntValue);
                return 0;
            case 14:
                uvVar.f412000s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
