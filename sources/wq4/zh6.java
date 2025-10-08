package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zh6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f416022d;

    /* renamed from: e, reason: collision with root package name */
    public tn6 f416023e;

    /* renamed from: f, reason: collision with root package name */
    public yh6 f416024f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f416025g;

    /* renamed from: h, reason: collision with root package name */
    public int f416026h;

    /* renamed from: i, reason: collision with root package name */
    public String f416027i;

    /* renamed from: m, reason: collision with root package name */
    public String f416028m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zh6)) {
            return false;
        }
        zh6 zh6Var = (zh6) fVar;
        return oy0.f.a(this.BaseRequest, zh6Var.BaseRequest) && oy0.f.a(this.f416022d, zh6Var.f416022d) && oy0.f.a(this.f416023e, zh6Var.f416023e) && oy0.f.a(this.f416024f, zh6Var.f416024f) && oy0.f.a(this.f416025g, zh6Var.f416025g) && oy0.f.a(Integer.valueOf(this.f416026h), Integer.valueOf(zh6Var.f416026h)) && oy0.f.a(this.f416027i, zh6Var.f416027i) && oy0.f.a(this.f416028m, zh6Var.f416028m);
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
            String str = this.f416022d;
            if (str != null) {
                aVar.j(2, str);
            }
            tn6 tn6Var = this.f416023e;
            if (tn6Var != null) {
                aVar.i(3, tn6Var.computeSize());
                this.f416023e.writeFields(aVar);
            }
            yh6 yh6Var = this.f416024f;
            if (yh6Var != null) {
                aVar.i(4, yh6Var.computeSize());
                this.f416024f.writeFields(aVar);
            }
            nh5 nh5Var = this.f416025g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f416025g.writeFields(aVar);
            }
            aVar.e(6, this.f416026h);
            String str2 = this.f416027i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f416028m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f416022d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            tn6 tn6Var2 = this.f416023e;
            if (tn6Var2 != null) {
                i17 += gl5.a.i(3, tn6Var2.computeSize());
            }
            yh6 yh6Var2 = this.f416024f;
            if (yh6Var2 != null) {
                i17 += gl5.a.i(4, yh6Var2.computeSize());
            }
            nh5 nh5Var2 = this.f416025g;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f416026h);
            String str5 = this.f416027i;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            String str6 = this.f416028m;
            return str6 != null ? iE + gl5.a.j(8, str6) : iE;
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
        zh6 zh6Var = (zh6) objArr[1];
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
                    zh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                zh6Var.f416022d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    tn6 tn6Var3 = new tn6();
                    if (bArr2 != null && bArr2.length > 0) {
                        tn6Var3.parseFrom(bArr2);
                    }
                    zh6Var.f416023e = tn6Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    yh6 yh6Var3 = new yh6();
                    if (bArr3 != null && bArr3.length > 0) {
                        yh6Var3.parseFrom(bArr3);
                    }
                    zh6Var.f416024f = yh6Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    zh6Var.f416025g = nh5Var3;
                }
                return 0;
            case 6:
                zh6Var.f416026h = aVar3.g(iIntValue);
                return 0;
            case 7:
                zh6Var.f416027i = aVar3.k(iIntValue);
                return 0;
            case 8:
                zh6Var.f416028m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
