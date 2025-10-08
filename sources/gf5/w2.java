package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245698d;

    /* renamed from: g, reason: collision with root package name */
    public String f245701g;

    /* renamed from: h, reason: collision with root package name */
    public String f245702h;

    /* renamed from: i, reason: collision with root package name */
    public u8 f245703i;

    /* renamed from: m, reason: collision with root package name */
    public u8 f245704m;

    /* renamed from: n, reason: collision with root package name */
    public u8 f245705n;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245699e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f245700f = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f245706o = new boolean[9];

    static {
        new w2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w2 parseFrom(byte[] bArr) {
        return (w2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) fVar;
        return oy0.f.a(this.f245698d, w2Var.f245698d) && oy0.f.a(this.f245699e, w2Var.f245699e) && oy0.f.a(this.f245700f, w2Var.f245700f) && oy0.f.a(this.f245701g, w2Var.f245701g) && oy0.f.a(this.f245702h, w2Var.f245702h) && oy0.f.a(this.f245703i, w2Var.f245703i) && oy0.f.a(this.f245704m, w2Var.f245704m) && oy0.f.a(this.f245705n, w2Var.f245705n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245700f;
        LinkedList linkedList2 = this.f245699e;
        int iJ = 0;
        boolean[] zArr = this.f245706o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245698d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            String str2 = this.f245701g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f245702h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            u8 u8Var = this.f245703i;
            if (u8Var != null && zArr[6]) {
                aVar.i(6, u8Var.computeSize());
                this.f245703i.writeFields(aVar);
            }
            u8 u8Var2 = this.f245704m;
            if (u8Var2 != null && zArr[7]) {
                aVar.i(7, u8Var2.computeSize());
                this.f245704m.writeFields(aVar);
            }
            u8 u8Var3 = this.f245705n;
            if (u8Var3 != null && zArr[8]) {
                aVar.i(8, u8Var3.computeSize());
                this.f245705n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f245698d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
            String str5 = this.f245701g;
            if (str5 != null && zArr[4]) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f245702h;
            if (str6 != null && zArr[5]) {
                iG += gl5.a.j(5, str6);
            }
            u8 u8Var4 = this.f245703i;
            if (u8Var4 != null && zArr[6]) {
                iG += gl5.a.i(6, u8Var4.computeSize());
            }
            u8 u8Var5 = this.f245704m;
            if (u8Var5 != null && zArr[7]) {
                iG += gl5.a.i(7, u8Var5.computeSize());
            }
            u8 u8Var6 = this.f245705n;
            return (u8Var6 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, u8Var6.computeSize());
        }
        if (i16 == 2) {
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
                this.f245698d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    z2 z2Var = new z2();
                    if (bArr != null && bArr.length > 0) {
                        z2Var.parseFrom(bArr);
                    }
                    linkedList2.add(z2Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    h3 h3Var = new h3();
                    if (bArr2 != null && bArr2.length > 0) {
                        h3Var.parseFrom(bArr2);
                    }
                    linkedList.add(h3Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f245701g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245702h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    u8 u8Var7 = new u8();
                    if (bArr3 != null && bArr3.length > 0) {
                        u8Var7.parseFrom(bArr3);
                    }
                    this.f245703i = u8Var7;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    u8 u8Var8 = new u8();
                    if (bArr4 != null && bArr4.length > 0) {
                        u8Var8.parseFrom(bArr4);
                    }
                    this.f245704m = u8Var8;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    u8 u8Var9 = new u8();
                    if (bArr5 != null && bArr5.length > 0) {
                        u8Var9.parseFrom(bArr5);
                    }
                    this.f245705n = u8Var9;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
