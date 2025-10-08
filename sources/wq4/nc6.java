package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class nc6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405584d;

    /* renamed from: e, reason: collision with root package name */
    public int f405585e;

    /* renamed from: f, reason: collision with root package name */
    public sq3 f405586f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f405587g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f405588h;

    /* renamed from: i, reason: collision with root package name */
    public String f405589i;

    /* renamed from: m, reason: collision with root package name */
    public ej5 f405590m;

    /* renamed from: n, reason: collision with root package name */
    public int f405591n;

    /* renamed from: o, reason: collision with root package name */
    public v9 f405592o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nc6)) {
            return false;
        }
        nc6 nc6Var = (nc6) fVar;
        return oy0.f.a(this.BaseRequest, nc6Var.BaseRequest) && oy0.f.a(this.f405584d, nc6Var.f405584d) && oy0.f.a(Integer.valueOf(this.f405585e), Integer.valueOf(nc6Var.f405585e)) && oy0.f.a(this.f405586f, nc6Var.f405586f) && oy0.f.a(this.f405587g, nc6Var.f405587g) && oy0.f.a(this.f405588h, nc6Var.f405588h) && oy0.f.a(this.f405589i, nc6Var.f405589i) && oy0.f.a(this.f405590m, nc6Var.f405590m) && oy0.f.a(Integer.valueOf(this.f405591n), Integer.valueOf(nc6Var.f405591n)) && oy0.f.a(this.f405592o, nc6Var.f405592o);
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
            String str = this.f405584d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f405585e);
            sq3 sq3Var = this.f405586f;
            if (sq3Var != null) {
                aVar.i(4, sq3Var.computeSize());
                this.f405586f.writeFields(aVar);
            }
            aVar.g(5, 8, this.f405587g);
            String str2 = this.f405588h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f405589i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            ej5 ej5Var = this.f405590m;
            if (ej5Var != null) {
                aVar.i(10, ej5Var.computeSize());
                this.f405590m.writeFields(aVar);
            }
            aVar.e(11, this.f405591n);
            v9 v9Var = this.f405592o;
            if (v9Var != null) {
                aVar.i(12, v9Var.computeSize());
                this.f405592o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f405584d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f405585e);
            sq3 sq3Var2 = this.f405586f;
            if (sq3Var2 != null) {
                iE += gl5.a.i(4, sq3Var2.computeSize());
            }
            int iG = iE + gl5.a.g(5, 8, this.f405587g);
            String str5 = this.f405588h;
            if (str5 != null) {
                iG += gl5.a.j(6, str5);
            }
            String str6 = this.f405589i;
            if (str6 != null) {
                iG += gl5.a.j(7, str6);
            }
            ej5 ej5Var2 = this.f405590m;
            if (ej5Var2 != null) {
                iG += gl5.a.i(10, ej5Var2.computeSize());
            }
            int iE2 = iG + gl5.a.e(11, this.f405591n);
            v9 v9Var2 = this.f405592o;
            return v9Var2 != null ? iE2 + gl5.a.i(12, v9Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405587g.clear();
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
        nc6 nc6Var = (nc6) objArr[1];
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
                    nc6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                nc6Var.f405584d = aVar3.k(iIntValue);
                return 0;
            case 3:
                nc6Var.f405585e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sq3 sq3Var3 = new sq3();
                    if (bArr3 != null && bArr3.length > 0) {
                        sq3Var3.parseFrom(bArr3);
                    }
                    nc6Var.f405586f = sq3Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    d7 d7Var = new d7();
                    if (bArr4 != null && bArr4.length > 0) {
                        d7Var.parseFrom(bArr4);
                    }
                    nc6Var.f405587g.add(d7Var);
                }
                return 0;
            case 6:
                nc6Var.f405588h = aVar3.k(iIntValue);
                return 0;
            case 7:
                nc6Var.f405589i = aVar3.k(iIntValue);
                return 0;
            case 8:
            case 9:
            default:
                return -1;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ej5 ej5Var3 = new ej5();
                    if (bArr5 != null && bArr5.length > 0) {
                        ej5Var3.parseFrom(bArr5);
                    }
                    nc6Var.f405590m = ej5Var3;
                }
                return 0;
            case 11:
                nc6Var.f405591n = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    v9 v9Var3 = new v9();
                    if (bArr6 != null && bArr6.length > 0) {
                        v9Var3.parseFrom(bArr6);
                    }
                    nc6Var.f405592o = v9Var3;
                }
                return 0;
        }
    }
}
