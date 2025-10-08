package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x06 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413890d;

    /* renamed from: e, reason: collision with root package name */
    public String f413891e;

    /* renamed from: f, reason: collision with root package name */
    public String f413892f;

    /* renamed from: g, reason: collision with root package name */
    public String f413893g;

    /* renamed from: h, reason: collision with root package name */
    public int f413894h;

    /* renamed from: m, reason: collision with root package name */
    public w06 f413896m;

    /* renamed from: n, reason: collision with root package name */
    public int f413897n;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f413895i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f413898o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x06)) {
            return false;
        }
        x06 x06Var = (x06) fVar;
        return oy0.f.a(this.BaseRequest, x06Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f413890d), Integer.valueOf(x06Var.f413890d)) && oy0.f.a(this.f413891e, x06Var.f413891e) && oy0.f.a(this.f413892f, x06Var.f413892f) && oy0.f.a(this.f413893g, x06Var.f413893g) && oy0.f.a(Integer.valueOf(this.f413894h), Integer.valueOf(x06Var.f413894h)) && oy0.f.a(this.f413895i, x06Var.f413895i) && oy0.f.a(this.f413896m, x06Var.f413896m) && oy0.f.a(Integer.valueOf(this.f413897n), Integer.valueOf(x06Var.f413897n)) && oy0.f.a(this.f413898o, x06Var.f413898o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413898o;
        LinkedList linkedList2 = this.f413895i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f413890d);
            String str = this.f413891e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413892f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f413893g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f413894h);
            aVar.g(7, 8, linkedList2);
            w06 w06Var = this.f413896m;
            if (w06Var != null) {
                aVar.i(8, w06Var.computeSize());
                this.f413896m.writeFields(aVar);
            }
            aVar.e(9, this.f413897n);
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413890d);
            String str4 = this.f413891e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f413892f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f413893g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            int iE = i17 + gl5.a.e(6, this.f413894h) + gl5.a.g(7, 8, linkedList2);
            w06 w06Var2 = this.f413896m;
            if (w06Var2 != null) {
                iE += gl5.a.i(8, w06Var2.computeSize());
            }
            return iE + gl5.a.e(9, this.f413897n) + gl5.a.g(10, 8, linkedList);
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
        x06 x06Var = (x06) objArr[1];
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
                    x06Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                x06Var.f413890d = aVar3.g(iIntValue);
                return 0;
            case 3:
                x06Var.f413891e = aVar3.k(iIntValue);
                return 0;
            case 4:
                x06Var.f413892f = aVar3.k(iIntValue);
                return 0;
            case 5:
                x06Var.f413893g = aVar3.k(iIntValue);
                return 0;
            case 6:
                x06Var.f413894h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    z06 z06Var = new z06();
                    if (bArr3 != null && bArr3.length > 0) {
                        z06Var.parseFrom(bArr3);
                    }
                    x06Var.f413895i.add(z06Var);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    w06 w06Var3 = new w06();
                    if (bArr4 != null && bArr4.length > 0) {
                        w06Var3.parseFrom(bArr4);
                    }
                    x06Var.f413896m = w06Var3;
                }
                return 0;
            case 9:
                x06Var.f413897n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    w06 w06Var4 = new w06();
                    if (bArr5 != null && bArr5.length > 0) {
                        w06Var4.parseFrom(bArr5);
                    }
                    x06Var.f413898o.add(w06Var4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
