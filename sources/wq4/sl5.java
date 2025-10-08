package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sl5 extends df5 {

    /* renamed from: d */
    public String f410003d;

    /* renamed from: e */
    public String f410004e;

    /* renamed from: f */
    public String f410005f;

    /* renamed from: g */
    public String f410006g;

    /* renamed from: h */
    public int f410007h;

    /* renamed from: i */
    public int f410008i;

    /* renamed from: m */
    public String f410009m;

    /* renamed from: n */
    public int f410010n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sl5)) {
            return false;
        }
        sl5 sl5Var = (sl5) fVar;
        return oy0.f.a(this.BaseRequest, sl5Var.BaseRequest) && oy0.f.a(this.f410003d, sl5Var.f410003d) && oy0.f.a(this.f410004e, sl5Var.f410004e) && oy0.f.a(this.f410005f, sl5Var.f410005f) && oy0.f.a(this.f410006g, sl5Var.f410006g) && oy0.f.a(Integer.valueOf(this.f410007h), Integer.valueOf(sl5Var.f410007h)) && oy0.f.a(Integer.valueOf(this.f410008i), Integer.valueOf(sl5Var.f410008i)) && oy0.f.a(this.f410009m, sl5Var.f410009m) && oy0.f.a(Integer.valueOf(this.f410010n), Integer.valueOf(sl5Var.f410010n));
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
            String str = this.f410003d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410004e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410005f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410006g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f410007h);
            aVar.e(7, this.f410008i);
            String str5 = this.f410009m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f410010n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f410003d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f410004e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f410005f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f410006g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iE = i17 + gl5.a.e(6, this.f410007h) + gl5.a.e(7, this.f410008i);
            String str10 = this.f410009m;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            return iE + gl5.a.e(9, this.f410010n);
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
        sl5 sl5Var = (sl5) objArr[1];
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
                    sl5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                sl5Var.f410003d = aVar3.k(iIntValue);
                return 0;
            case 3:
                sl5Var.f410004e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sl5Var.f410005f = aVar3.k(iIntValue);
                return 0;
            case 5:
                sl5Var.f410006g = aVar3.k(iIntValue);
                return 0;
            case 6:
                sl5Var.f410007h = aVar3.g(iIntValue);
                return 0;
            case 7:
                sl5Var.f410008i = aVar3.g(iIntValue);
                return 0;
            case 8:
                sl5Var.f410009m = aVar3.k(iIntValue);
                return 0;
            case 9:
                sl5Var.f410010n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
