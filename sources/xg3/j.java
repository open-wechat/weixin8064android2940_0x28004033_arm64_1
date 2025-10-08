package xg3;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f423458d;

    /* renamed from: e, reason: collision with root package name */
    public String f423459e;

    /* renamed from: m, reason: collision with root package name */
    public String f423464m;

    /* renamed from: n, reason: collision with root package name */
    public String f423465n;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f423460f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f423461g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f423462h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f423463i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public int f423466o = 20;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Integer.valueOf(this.f423458d), Integer.valueOf(jVar.f423458d)) && oy0.f.a(this.f423459e, jVar.f423459e) && oy0.f.a(this.f423460f, jVar.f423460f) && oy0.f.a(this.f423461g, jVar.f423461g) && oy0.f.a(this.f423462h, jVar.f423462h) && oy0.f.a(this.f423463i, jVar.f423463i) && oy0.f.a(this.f423464m, jVar.f423464m) && oy0.f.a(this.f423465n, jVar.f423465n) && oy0.f.a(Integer.valueOf(this.f423466o), Integer.valueOf(jVar.f423466o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f423458d);
            String str = this.f423459e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.f423460f);
            aVar.g(4, 8, this.f423461g);
            aVar.g(5, 8, this.f423462h);
            aVar.g(6, 8, this.f423463i);
            String str2 = this.f423464m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f423465n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f423466o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f423458d) + 0;
            String str4 = this.f423459e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iG = iE + gl5.a.g(3, 8, this.f423460f) + gl5.a.g(4, 8, this.f423461g) + gl5.a.g(5, 8, this.f423462h) + gl5.a.g(6, 8, this.f423463i);
            String str5 = this.f423464m;
            if (str5 != null) {
                iG += gl5.a.j(7, str5);
            }
            String str6 = this.f423465n;
            if (str6 != null) {
                iG += gl5.a.j(8, str6);
            }
            return iG + gl5.a.e(9, this.f423466o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f423460f.clear();
            this.f423461g.clear();
            this.f423462h.clear();
            this.f423463i.clear();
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jVar.f423458d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jVar.f423459e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    u uVar = new u();
                    if (bArr2 != null && bArr2.length > 0) {
                        uVar.parseFrom(bArr2);
                    }
                    jVar.f423460f.add(uVar);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    u uVar2 = new u();
                    if (bArr3 != null && bArr3.length > 0) {
                        uVar2.parseFrom(bArr3);
                    }
                    jVar.f423461g.add(uVar2);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    u uVar3 = new u();
                    if (bArr4 != null && bArr4.length > 0) {
                        uVar3.parseFrom(bArr4);
                    }
                    jVar.f423462h.add(uVar3);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    v0 v0Var = new v0();
                    if (bArr5 != null && bArr5.length > 0) {
                        v0Var.parseFrom(bArr5);
                    }
                    jVar.f423463i.add(v0Var);
                }
                return 0;
            case 7:
                jVar.f423464m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jVar.f423465n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jVar.f423466o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
