package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class n83 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f405487d;

    /* renamed from: e, reason: collision with root package name */
    public int f405488e;

    /* renamed from: g, reason: collision with root package name */
    public int f405490g;

    /* renamed from: i, reason: collision with root package name */
    public int f405492i;

    /* renamed from: m, reason: collision with root package name */
    public String f405493m;

    /* renamed from: n, reason: collision with root package name */
    public String f405494n;

    /* renamed from: o, reason: collision with root package name */
    public int f405495o;

    /* renamed from: p, reason: collision with root package name */
    public String f405496p;

    /* renamed from: q, reason: collision with root package name */
    public int f405497q;

    /* renamed from: r, reason: collision with root package name */
    public rv3 f405498r;

    /* renamed from: s, reason: collision with root package name */
    public String f405499s;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f405489f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f405491h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n83)) {
            return false;
        }
        n83 n83Var = (n83) fVar;
        return oy0.f.a(this.BaseResponse, n83Var.BaseResponse) && oy0.f.a(this.f405487d, n83Var.f405487d) && oy0.f.a(Integer.valueOf(this.f405488e), Integer.valueOf(n83Var.f405488e)) && oy0.f.a(this.f405489f, n83Var.f405489f) && oy0.f.a(Integer.valueOf(this.f405490g), Integer.valueOf(n83Var.f405490g)) && oy0.f.a(this.f405491h, n83Var.f405491h) && oy0.f.a(Integer.valueOf(this.f405492i), Integer.valueOf(n83Var.f405492i)) && oy0.f.a(this.f405493m, n83Var.f405493m) && oy0.f.a(this.f405494n, n83Var.f405494n) && oy0.f.a(Integer.valueOf(this.f405495o), Integer.valueOf(n83Var.f405495o)) && oy0.f.a(this.f405496p, n83Var.f405496p) && oy0.f.a(Integer.valueOf(this.f405497q), Integer.valueOf(n83Var.f405497q)) && oy0.f.a(this.f405498r, n83Var.f405498r) && oy0.f.a(this.f405499s, n83Var.f405499s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405491h;
        LinkedList linkedList2 = this.f405489f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            nh5 nh5Var = this.f405487d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f405487d.writeFields(aVar);
            }
            aVar.e(3, this.f405488e);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f405490g);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f405492i);
            String str = this.f405493m;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f405494n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f405495o);
            String str3 = this.f405496p;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            aVar.e(12, this.f405497q);
            rv3 rv3Var = this.f405498r;
            if (rv3Var != null) {
                aVar.i(13, rv3Var.computeSize());
                this.f405498r.writeFields(aVar);
            }
            String str4 = this.f405499s;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            nh5 nh5Var2 = this.f405487d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f405488e) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f405490g) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f405492i);
            String str5 = this.f405493m;
            if (str5 != null) {
                iE += gl5.a.j(8, str5);
            }
            String str6 = this.f405494n;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            int iE2 = iE + gl5.a.e(10, this.f405495o);
            String str7 = this.f405496p;
            if (str7 != null) {
                iE2 += gl5.a.j(11, str7);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f405497q);
            rv3 rv3Var2 = this.f405498r;
            if (rv3Var2 != null) {
                iE3 += gl5.a.i(13, rv3Var2.computeSize());
            }
            String str8 = this.f405499s;
            return str8 != null ? iE3 + gl5.a.j(14, str8) : iE3;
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
        n83 n83Var = (n83) objArr[1];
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
                    n83Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    n83Var.f405487d = nh5Var3;
                }
                return 0;
            case 3:
                n83Var.f405488e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    n83Var.f405489f.add(oh5Var);
                }
                return 0;
            case 5:
                n83Var.f405490g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    qv3 qv3Var = new qv3();
                    if (bArr5 != null && bArr5.length > 0) {
                        qv3Var.parseFrom(bArr5);
                    }
                    n83Var.f405491h.add(qv3Var);
                }
                return 0;
            case 7:
                n83Var.f405492i = aVar3.g(iIntValue);
                return 0;
            case 8:
                n83Var.f405493m = aVar3.k(iIntValue);
                return 0;
            case 9:
                n83Var.f405494n = aVar3.k(iIntValue);
                return 0;
            case 10:
                n83Var.f405495o = aVar3.g(iIntValue);
                return 0;
            case 11:
                n83Var.f405496p = aVar3.k(iIntValue);
                return 0;
            case 12:
                n83Var.f405497q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    rv3 rv3Var3 = new rv3();
                    if (bArr6 != null && bArr6.length > 0) {
                        rv3Var3.parseFrom(bArr6);
                    }
                    n83Var.f405498r = rv3Var3;
                }
                return 0;
            case 14:
                n83Var.f405499s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
