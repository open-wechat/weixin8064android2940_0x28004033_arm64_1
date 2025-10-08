package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class pk6 extends df5 {

    /* renamed from: d */
    public int f407425d;

    /* renamed from: e */
    public String f407426e;

    /* renamed from: f */
    public String f407427f;

    /* renamed from: g */
    public oh5 f407428g;

    /* renamed from: h */
    public oh5 f407429h;

    /* renamed from: i */
    public oh5 f407430i;

    /* renamed from: m */
    public nh5 f407431m;

    /* renamed from: n */
    public int f407432n;

    /* renamed from: o */
    public nh5 f407433o;

    /* renamed from: p */
    public nh5 f407434p;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 384;
        lVar.f66576c = "/cgi-bin/micromsg-bin/newverifypasswd";
        lVar.f66574a = this;
        lVar.f66575b = new qk6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pk6)) {
            return false;
        }
        pk6 pk6Var = (pk6) fVar;
        return oy0.f.a(this.BaseRequest, pk6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407425d), Integer.valueOf(pk6Var.f407425d)) && oy0.f.a(this.f407426e, pk6Var.f407426e) && oy0.f.a(this.f407427f, pk6Var.f407427f) && oy0.f.a(this.f407428g, pk6Var.f407428g) && oy0.f.a(this.f407429h, pk6Var.f407429h) && oy0.f.a(this.f407430i, pk6Var.f407430i) && oy0.f.a(this.f407431m, pk6Var.f407431m) && oy0.f.a(Integer.valueOf(this.f407432n), Integer.valueOf(pk6Var.f407432n)) && oy0.f.a(this.f407433o, pk6Var.f407433o) && oy0.f.a(this.f407434p, pk6Var.f407434p);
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
            aVar.e(2, this.f407425d);
            String str = this.f407426e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407427f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            oh5 oh5Var = this.f407428g;
            if (oh5Var != null) {
                aVar.i(5, oh5Var.computeSize());
                this.f407428g.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f407429h;
            if (oh5Var2 != null) {
                aVar.i(6, oh5Var2.computeSize());
                this.f407429h.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f407430i;
            if (oh5Var3 != null) {
                aVar.i(7, oh5Var3.computeSize());
                this.f407430i.writeFields(aVar);
            }
            nh5 nh5Var = this.f407431m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f407431m.writeFields(aVar);
            }
            aVar.e(9, this.f407432n);
            nh5 nh5Var2 = this.f407433o;
            if (nh5Var2 != null) {
                aVar.i(10, nh5Var2.computeSize());
                this.f407433o.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f407434p;
            if (nh5Var3 != null) {
                aVar.i(11, nh5Var3.computeSize());
                this.f407434p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407425d);
            String str3 = this.f407426e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f407427f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            oh5 oh5Var4 = this.f407428g;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(5, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f407429h;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(6, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f407430i;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(7, oh5Var6.computeSize());
            }
            nh5 nh5Var4 = this.f407431m;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(8, nh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(9, this.f407432n);
            nh5 nh5Var5 = this.f407433o;
            if (nh5Var5 != null) {
                iE += gl5.a.i(10, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f407434p;
            return nh5Var6 != null ? iE + gl5.a.i(11, nh5Var6.computeSize()) : iE;
        }
        if (i16 == 2) {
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
        pk6 pk6Var = (pk6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    pk6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                pk6Var.f407425d = aVar3.g(iIntValue);
                return 0;
            case 3:
                pk6Var.f407426e = aVar3.k(iIntValue);
                return 0;
            case 4:
                pk6Var.f407427f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var7 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var7.b(bArr2);
                    }
                    pk6Var.f407428g = oh5Var7;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var8 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var8.b(bArr3);
                    }
                    pk6Var.f407429h = oh5Var8;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var9 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var9.b(bArr4);
                    }
                    pk6Var.f407430i = oh5Var9;
                }
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var7 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var7.b(bArr5);
                    }
                    pk6Var.f407431m = nh5Var7;
                }
                return 0;
            case 9:
                pk6Var.f407432n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var8 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var8.b(bArr6);
                    }
                    pk6Var.f407433o = nh5Var8;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var9 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var9.b(bArr7);
                    }
                    pk6Var.f407434p = nh5Var9;
                }
                return 0;
            default:
                return -1;
        }
    }
}
