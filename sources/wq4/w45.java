package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class w45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413152d;

    /* renamed from: e, reason: collision with root package name */
    public String f413153e;

    /* renamed from: f, reason: collision with root package name */
    public String f413154f;

    /* renamed from: g, reason: collision with root package name */
    public String f413155g;

    /* renamed from: h, reason: collision with root package name */
    public e1 f413156h;

    /* renamed from: i, reason: collision with root package name */
    public r86 f413157i;

    /* renamed from: m, reason: collision with root package name */
    public ky4 f413158m;

    /* renamed from: n, reason: collision with root package name */
    public String f413159n;

    /* renamed from: o, reason: collision with root package name */
    public String f413160o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w45)) {
            return false;
        }
        w45 w45Var = (w45) fVar;
        return oy0.f.a(this.BaseResponse, w45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413152d), Integer.valueOf(w45Var.f413152d)) && oy0.f.a(this.f413153e, w45Var.f413153e) && oy0.f.a(this.f413154f, w45Var.f413154f) && oy0.f.a(this.f413155g, w45Var.f413155g) && oy0.f.a(this.f413156h, w45Var.f413156h) && oy0.f.a(this.f413157i, w45Var.f413157i) && oy0.f.a(this.f413158m, w45Var.f413158m) && oy0.f.a(this.f413159n, w45Var.f413159n) && oy0.f.a(this.f413160o, w45Var.f413160o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413152d);
            String str = this.f413153e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413154f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f413155g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            e1 e1Var = this.f413156h;
            if (e1Var != null) {
                aVar.i(6, e1Var.computeSize());
                this.f413156h.writeFields(aVar);
            }
            r86 r86Var = this.f413157i;
            if (r86Var != null) {
                aVar.i(7, r86Var.computeSize());
                this.f413157i.writeFields(aVar);
            }
            ky4 ky4Var = this.f413158m;
            if (ky4Var != null) {
                aVar.i(8, ky4Var.computeSize());
                this.f413158m.writeFields(aVar);
            }
            String str4 = this.f413159n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f413160o;
            if (str5 != null) {
                aVar.j(100, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413152d);
            String str6 = this.f413153e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f413154f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f413155g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            e1 e1Var2 = this.f413156h;
            if (e1Var2 != null) {
                i17 += gl5.a.i(6, e1Var2.computeSize());
            }
            r86 r86Var2 = this.f413157i;
            if (r86Var2 != null) {
                i17 += gl5.a.i(7, r86Var2.computeSize());
            }
            ky4 ky4Var2 = this.f413158m;
            if (ky4Var2 != null) {
                i17 += gl5.a.i(8, ky4Var2.computeSize());
            }
            String str9 = this.f413159n;
            if (str9 != null) {
                i17 += gl5.a.j(9, str9);
            }
            String str10 = this.f413160o;
            return str10 != null ? i17 + gl5.a.j(100, str10) : i17;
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
        w45 w45Var = (w45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            w45Var.f413160o = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    w45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                w45Var.f413152d = aVar3.g(iIntValue);
                return 0;
            case 3:
                w45Var.f413153e = aVar3.k(iIntValue);
                return 0;
            case 4:
                w45Var.f413154f = aVar3.k(iIntValue);
                return 0;
            case 5:
                w45Var.f413155g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    e1 e1Var3 = new e1();
                    if (bArr2 != null && bArr2.length > 0) {
                        e1Var3.parseFrom(bArr2);
                    }
                    w45Var.f413156h = e1Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    r86 r86Var3 = new r86();
                    if (bArr3 != null && bArr3.length > 0) {
                        r86Var3.parseFrom(bArr3);
                    }
                    w45Var.f413157i = r86Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ky4 ky4Var3 = new ky4();
                    if (bArr4 != null && bArr4.length > 0) {
                        ky4Var3.parseFrom(bArr4);
                    }
                    w45Var.f413158m = ky4Var3;
                }
                return 0;
            case 9:
                w45Var.f413159n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
