package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hq3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400965d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f400966e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public oh5 f400967f;

    /* renamed from: g, reason: collision with root package name */
    public int f400968g;

    /* renamed from: h, reason: collision with root package name */
    public String f400969h;

    /* renamed from: i, reason: collision with root package name */
    public an3 f400970i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hq3)) {
            return false;
        }
        hq3 hq3Var = (hq3) fVar;
        return oy0.f.a(this.BaseRequest, hq3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f400965d), Integer.valueOf(hq3Var.f400965d)) && oy0.f.a(this.f400966e, hq3Var.f400966e) && oy0.f.a(this.f400967f, hq3Var.f400967f) && oy0.f.a(Integer.valueOf(this.f400968g), Integer.valueOf(hq3Var.f400968g)) && oy0.f.a(this.f400969h, hq3Var.f400969h) && oy0.f.a(this.f400970i, hq3Var.f400970i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f400965d);
            aVar.g(3, 8, this.f400966e);
            oh5 oh5Var = this.f400967f;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f400967f.writeFields(aVar);
            }
            aVar.e(5, this.f400968g);
            String str = this.f400969h;
            if (str != null) {
                aVar.j(6, str);
            }
            an3 an3Var = this.f400970i;
            if (an3Var != null) {
                aVar.i(7, an3Var.computeSize());
                this.f400970i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400965d) + gl5.a.g(3, 8, this.f400966e);
            oh5 oh5Var2 = this.f400967f;
            if (oh5Var2 != null) {
                i17 += gl5.a.i(4, oh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f400968g);
            String str2 = this.f400969h;
            if (str2 != null) {
                iE += gl5.a.j(6, str2);
            }
            an3 an3Var2 = this.f400970i;
            return an3Var2 != null ? iE + gl5.a.i(7, an3Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400966e.clear();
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
        hq3 hq3Var = (hq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    hq3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                hq3Var.f400965d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    r94 r94Var = new r94();
                    if (bArr3 != null && bArr3.length > 0) {
                        r94Var.parseFrom(bArr3);
                    }
                    hq3Var.f400966e.add(r94Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var3 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var3.b(bArr4);
                    }
                    hq3Var.f400967f = oh5Var3;
                }
                return 0;
            case 5:
                hq3Var.f400968g = aVar3.g(iIntValue);
                return 0;
            case 6:
                hq3Var.f400969h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    an3 an3Var3 = new an3();
                    if (bArr5 != null && bArr5.length > 0) {
                        an3Var3.parseFrom(bArr5);
                    }
                    hq3Var.f400970i = an3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
