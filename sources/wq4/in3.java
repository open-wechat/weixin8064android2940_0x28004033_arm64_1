package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class in3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401744d;

    /* renamed from: e, reason: collision with root package name */
    public String f401745e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f401746f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public aw4 f401747g;

    /* renamed from: h, reason: collision with root package name */
    public tg5 f401748h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f401749i;

    /* renamed from: m, reason: collision with root package name */
    public tc f401750m;

    /* renamed from: n, reason: collision with root package name */
    public fl4 f401751n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f401752o;

    /* renamed from: p, reason: collision with root package name */
    public gn3 f401753p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof in3)) {
            return false;
        }
        in3 in3Var = (in3) fVar;
        return oy0.f.a(this.BaseResponse, in3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401744d), Integer.valueOf(in3Var.f401744d)) && oy0.f.a(this.f401745e, in3Var.f401745e) && oy0.f.a(this.f401746f, in3Var.f401746f) && oy0.f.a(this.f401747g, in3Var.f401747g) && oy0.f.a(this.f401748h, in3Var.f401748h) && oy0.f.a(Boolean.valueOf(this.f401749i), Boolean.valueOf(in3Var.f401749i)) && oy0.f.a(this.f401750m, in3Var.f401750m) && oy0.f.a(this.f401751n, in3Var.f401751n) && oy0.f.a(Boolean.valueOf(this.f401752o), Boolean.valueOf(in3Var.f401752o)) && oy0.f.a(this.f401753p, in3Var.f401753p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401746f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f401744d);
            String str = this.f401745e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            aw4 aw4Var = this.f401747g;
            if (aw4Var != null) {
                aVar.i(5, aw4Var.computeSize());
                this.f401747g.writeFields(aVar);
            }
            tg5 tg5Var = this.f401748h;
            if (tg5Var != null) {
                aVar.i(6, tg5Var.computeSize());
                this.f401748h.writeFields(aVar);
            }
            aVar.a(7, this.f401749i);
            tc tcVar = this.f401750m;
            if (tcVar != null) {
                aVar.i(8, tcVar.computeSize());
                this.f401750m.writeFields(aVar);
            }
            fl4 fl4Var = this.f401751n;
            if (fl4Var != null) {
                aVar.i(9, fl4Var.computeSize());
                this.f401751n.writeFields(aVar);
            }
            aVar.a(10, this.f401752o);
            gn3 gn3Var = this.f401753p;
            if (gn3Var != null) {
                aVar.i(11, gn3Var.computeSize());
                this.f401753p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401744d);
            String str2 = this.f401745e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            aw4 aw4Var2 = this.f401747g;
            if (aw4Var2 != null) {
                iG += gl5.a.i(5, aw4Var2.computeSize());
            }
            tg5 tg5Var2 = this.f401748h;
            if (tg5Var2 != null) {
                iG += gl5.a.i(6, tg5Var2.computeSize());
            }
            int iA = iG + gl5.a.a(7, this.f401749i);
            tc tcVar2 = this.f401750m;
            if (tcVar2 != null) {
                iA += gl5.a.i(8, tcVar2.computeSize());
            }
            fl4 fl4Var2 = this.f401751n;
            if (fl4Var2 != null) {
                iA += gl5.a.i(9, fl4Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(10, this.f401752o);
            gn3 gn3Var2 = this.f401753p;
            return gn3Var2 != null ? iA2 + gl5.a.i(11, gn3Var2.computeSize()) : iA2;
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
        in3 in3Var = (in3) objArr[1];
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
                    in3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                in3Var.f401744d = aVar3.g(iIntValue);
                return 0;
            case 3:
                in3Var.f401745e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    jn3 jn3Var = new jn3();
                    if (bArr3 != null && bArr3.length > 0) {
                        jn3Var.parseFrom(bArr3);
                    }
                    in3Var.f401746f.add(jn3Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    aw4 aw4Var3 = new aw4();
                    if (bArr4 != null && bArr4.length > 0) {
                        aw4Var3.parseFrom(bArr4);
                    }
                    in3Var.f401747g = aw4Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    tg5 tg5Var3 = new tg5();
                    if (bArr5 != null && bArr5.length > 0) {
                        tg5Var3.parseFrom(bArr5);
                    }
                    in3Var.f401748h = tg5Var3;
                }
                return 0;
            case 7:
                in3Var.f401749i = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    tc tcVar3 = new tc();
                    if (bArr6 != null && bArr6.length > 0) {
                        tcVar3.parseFrom(bArr6);
                    }
                    in3Var.f401750m = tcVar3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    fl4 fl4Var3 = new fl4();
                    if (bArr7 != null && bArr7.length > 0) {
                        fl4Var3.parseFrom(bArr7);
                    }
                    in3Var.f401751n = fl4Var3;
                }
                return 0;
            case 10:
                in3Var.f401752o = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    gn3 gn3Var3 = new gn3();
                    if (bArr8 != null && bArr8.length > 0) {
                        gn3Var3.parseFrom(bArr8);
                    }
                    in3Var.f401753p = gn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
