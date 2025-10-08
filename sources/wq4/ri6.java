package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ri6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f409084d = new LinkedList();

    /* renamed from: e */
    public boolean f409085e;

    /* renamed from: f */
    public int f409086f;

    /* renamed from: g */
    public int f409087g;

    /* renamed from: h */
    public String f409088h;

    /* renamed from: i */
    public String f409089i;

    /* renamed from: m */
    public String f409090m;

    /* renamed from: n */
    public String f409091n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri6)) {
            return false;
        }
        ri6 ri6Var = (ri6) fVar;
        return oy0.f.a(this.f409084d, ri6Var.f409084d) && oy0.f.a(Boolean.valueOf(this.f409085e), Boolean.valueOf(ri6Var.f409085e)) && oy0.f.a(Integer.valueOf(this.f409086f), Integer.valueOf(ri6Var.f409086f)) && oy0.f.a(Integer.valueOf(this.f409087g), Integer.valueOf(ri6Var.f409087g)) && oy0.f.a(this.f409088h, ri6Var.f409088h) && oy0.f.a(this.f409089i, ri6Var.f409089i) && oy0.f.a(this.f409090m, ri6Var.f409090m) && oy0.f.a(this.f409091n, ri6Var.f409091n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409084d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.a(2, this.f409085e);
            aVar.e(3, this.f409086f);
            aVar.e(4, this.f409087g);
            String str = this.f409088h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f409089i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f409090m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f409091n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.a(2, this.f409085e) + gl5.a.e(3, this.f409086f) + gl5.a.e(4, this.f409087g);
            String str5 = this.f409088h;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            String str6 = this.f409089i;
            if (str6 != null) {
                iG += gl5.a.j(6, str6);
            }
            String str7 = this.f409090m;
            if (str7 != null) {
                iG += gl5.a.j(7, str7);
            }
            String str8 = this.f409091n;
            return str8 != null ? iG + gl5.a.j(8, str8) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        ri6 ri6Var = (ri6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    si6 si6Var = new si6();
                    if (bArr2 != null && bArr2.length > 0) {
                        si6Var.parseFrom(bArr2);
                    }
                    ri6Var.f409084d.add(si6Var);
                }
                return 0;
            case 2:
                ri6Var.f409085e = aVar3.c(iIntValue);
                return 0;
            case 3:
                ri6Var.f409086f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ri6Var.f409087g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ri6Var.f409088h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ri6Var.f409089i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ri6Var.f409090m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ri6Var.f409091n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
