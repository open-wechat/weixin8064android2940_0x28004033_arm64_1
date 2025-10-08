package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class os4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406771d;

    /* renamed from: e, reason: collision with root package name */
    public String f406772e;

    /* renamed from: f, reason: collision with root package name */
    public String f406773f;

    /* renamed from: g, reason: collision with root package name */
    public String f406774g;

    /* renamed from: h, reason: collision with root package name */
    public int f406775h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f406776i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f406777m;

    /* renamed from: n, reason: collision with root package name */
    public String f406778n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof os4)) {
            return false;
        }
        os4 os4Var = (os4) fVar;
        return oy0.f.a(this.f406771d, os4Var.f406771d) && oy0.f.a(this.f406772e, os4Var.f406772e) && oy0.f.a(this.f406773f, os4Var.f406773f) && oy0.f.a(this.f406774g, os4Var.f406774g) && oy0.f.a(Integer.valueOf(this.f406775h), Integer.valueOf(os4Var.f406775h)) && oy0.f.a(this.f406776i, os4Var.f406776i) && oy0.f.a(this.f406777m, os4Var.f406777m) && oy0.f.a(this.f406778n, os4Var.f406778n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406776i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406771d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406772e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406773f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f406774g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f406775h);
            aVar.g(6, 8, linkedList);
            String str5 = this.f406777m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f406778n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f406771d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f406772e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f406773f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f406774g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iE = iJ + gl5.a.e(5, this.f406775h) + gl5.a.g(6, 8, linkedList);
            String str11 = this.f406777m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f406778n;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        os4 os4Var = (os4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                os4Var.f406771d = aVar3.k(iIntValue);
                return 0;
            case 2:
                os4Var.f406772e = aVar3.k(iIntValue);
                return 0;
            case 3:
                os4Var.f406773f = aVar3.k(iIntValue);
                return 0;
            case 4:
                os4Var.f406774g = aVar3.k(iIntValue);
                return 0;
            case 5:
                os4Var.f406775h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ar arVar = new ar();
                    if (bArr2 != null && bArr2.length > 0) {
                        arVar.parseFrom(bArr2);
                    }
                    os4Var.f406776i.add(arVar);
                }
                return 0;
            case 7:
                os4Var.f406777m = aVar3.k(iIntValue);
                return 0;
            case 8:
                os4Var.f406778n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
