package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fs3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public fr3 f399346d;

    /* renamed from: e, reason: collision with root package name */
    public String f399347e;

    /* renamed from: f, reason: collision with root package name */
    public String f399348f;

    /* renamed from: g, reason: collision with root package name */
    public String f399349g;

    /* renamed from: h, reason: collision with root package name */
    public String f399350h;

    /* renamed from: i, reason: collision with root package name */
    public int f399351i;

    /* renamed from: m, reason: collision with root package name */
    public String f399352m;

    /* renamed from: n, reason: collision with root package name */
    public String f399353n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fs3)) {
            return false;
        }
        fs3 fs3Var = (fs3) fVar;
        return oy0.f.a(this.BaseResponse, fs3Var.BaseResponse) && oy0.f.a(this.f399346d, fs3Var.f399346d) && oy0.f.a(this.f399347e, fs3Var.f399347e) && oy0.f.a(this.f399348f, fs3Var.f399348f) && oy0.f.a(this.f399349g, fs3Var.f399349g) && oy0.f.a(this.f399350h, fs3Var.f399350h) && oy0.f.a(Integer.valueOf(this.f399351i), Integer.valueOf(fs3Var.f399351i)) && oy0.f.a(this.f399352m, fs3Var.f399352m) && oy0.f.a(this.f399353n, fs3Var.f399353n);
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
            fr3 fr3Var = this.f399346d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f399346d.writeFields(aVar);
            }
            String str = this.f399347e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399348f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399349g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399350h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f399351i);
            String str5 = this.f399352m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f399353n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            fr3 fr3Var2 = this.f399346d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            String str7 = this.f399347e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f399348f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f399349g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f399350h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iE = i17 + gl5.a.e(7, this.f399351i);
            String str11 = this.f399352m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f399353n;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        fs3 fs3Var = (fs3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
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
                    fs3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fr3 fr3Var3 = new fr3();
                    if (bArr2 != null && bArr2.length > 0) {
                        fr3Var3.parseFrom(bArr2);
                    }
                    fs3Var.f399346d = fr3Var3;
                }
                return 0;
            case 3:
                fs3Var.f399347e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fs3Var.f399348f = aVar3.k(iIntValue);
                return 0;
            case 5:
                fs3Var.f399349g = aVar3.k(iIntValue);
                return 0;
            case 6:
                fs3Var.f399350h = aVar3.k(iIntValue);
                return 0;
            case 7:
                fs3Var.f399351i = aVar3.g(iIntValue);
                return 0;
            case 8:
                fs3Var.f399352m = aVar3.k(iIntValue);
                return 0;
            case 9:
                fs3Var.f399353n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
