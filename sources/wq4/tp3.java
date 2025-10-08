package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tp3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public f65 f410915d;

    /* renamed from: e, reason: collision with root package name */
    public String f410916e;

    /* renamed from: f, reason: collision with root package name */
    public int f410917f;

    /* renamed from: g, reason: collision with root package name */
    public jw2 f410918g;

    /* renamed from: h, reason: collision with root package name */
    public ri f410919h;

    /* renamed from: i, reason: collision with root package name */
    public String f410920i;

    /* renamed from: m, reason: collision with root package name */
    public String f410921m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tp3)) {
            return false;
        }
        tp3 tp3Var = (tp3) fVar;
        return oy0.f.a(this.BaseResponse, tp3Var.BaseResponse) && oy0.f.a(this.f410915d, tp3Var.f410915d) && oy0.f.a(this.f410916e, tp3Var.f410916e) && oy0.f.a(Integer.valueOf(this.f410917f), Integer.valueOf(tp3Var.f410917f)) && oy0.f.a(this.f410918g, tp3Var.f410918g) && oy0.f.a(this.f410919h, tp3Var.f410919h) && oy0.f.a(this.f410920i, tp3Var.f410920i) && oy0.f.a(this.f410921m, tp3Var.f410921m);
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
            f65 f65Var = this.f410915d;
            if (f65Var != null) {
                aVar.i(2, f65Var.computeSize());
                this.f410915d.writeFields(aVar);
            }
            String str = this.f410916e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410917f);
            jw2 jw2Var = this.f410918g;
            if (jw2Var != null) {
                aVar.i(5, jw2Var.computeSize());
                this.f410918g.writeFields(aVar);
            }
            ri riVar = this.f410919h;
            if (riVar != null) {
                aVar.i(6, riVar.computeSize());
                this.f410919h.writeFields(aVar);
            }
            String str2 = this.f410920i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f410921m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            f65 f65Var2 = this.f410915d;
            if (f65Var2 != null) {
                i17 += gl5.a.i(2, f65Var2.computeSize());
            }
            String str4 = this.f410916e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f410917f);
            jw2 jw2Var2 = this.f410918g;
            if (jw2Var2 != null) {
                iE += gl5.a.i(5, jw2Var2.computeSize());
            }
            ri riVar2 = this.f410919h;
            if (riVar2 != null) {
                iE += gl5.a.i(6, riVar2.computeSize());
            }
            String str5 = this.f410920i;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            String str6 = this.f410921m;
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
        tp3 tp3Var = (tp3) objArr[1];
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
                    tp3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    f65 f65Var3 = new f65();
                    if (bArr2 != null && bArr2.length > 0) {
                        f65Var3.parseFrom(bArr2);
                    }
                    tp3Var.f410915d = f65Var3;
                }
                return 0;
            case 3:
                tp3Var.f410916e = aVar3.k(iIntValue);
                return 0;
            case 4:
                tp3Var.f410917f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    jw2 jw2Var3 = new jw2();
                    if (bArr3 != null && bArr3.length > 0) {
                        jw2Var3.parseFrom(bArr3);
                    }
                    tp3Var.f410918g = jw2Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ri riVar3 = new ri();
                    if (bArr4 != null && bArr4.length > 0) {
                        riVar3.parseFrom(bArr4);
                    }
                    tp3Var.f410919h = riVar3;
                }
                return 0;
            case 7:
                tp3Var.f410920i = aVar3.k(iIntValue);
                return 0;
            case 8:
                tp3Var.f410921m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
