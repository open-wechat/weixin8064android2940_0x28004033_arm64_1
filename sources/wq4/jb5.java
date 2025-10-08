package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jb5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f402250d;

    /* renamed from: e, reason: collision with root package name */
    public String f402251e;

    /* renamed from: f, reason: collision with root package name */
    public String f402252f;

    /* renamed from: g, reason: collision with root package name */
    public String f402253g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f402254h;

    /* renamed from: i, reason: collision with root package name */
    public int f402255i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jb5)) {
            return false;
        }
        jb5 jb5Var = (jb5) fVar;
        return oy0.f.a(this.BaseRequest, jb5Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f402250d), Long.valueOf(jb5Var.f402250d)) && oy0.f.a(this.f402251e, jb5Var.f402251e) && oy0.f.a(this.f402252f, jb5Var.f402252f) && oy0.f.a(this.f402253g, jb5Var.f402253g) && oy0.f.a(this.f402254h, jb5Var.f402254h) && oy0.f.a(Integer.valueOf(this.f402255i), Integer.valueOf(jb5Var.f402255i));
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
            aVar.h(2, this.f402250d);
            String str = this.f402251e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402252f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402253g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            nh5 nh5Var = this.f402254h;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f402254h.writeFields(aVar);
            }
            aVar.e(7, this.f402255i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f402250d);
            String str4 = this.f402251e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f402252f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f402253g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            nh5 nh5Var2 = this.f402254h;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(6, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(7, this.f402255i);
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
        jb5 jb5Var = (jb5) objArr[1];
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
                    jb5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jb5Var.f402250d = aVar3.i(iIntValue);
                return 0;
            case 3:
                jb5Var.f402251e = aVar3.k(iIntValue);
                return 0;
            case 4:
                jb5Var.f402252f = aVar3.k(iIntValue);
                return 0;
            case 5:
                jb5Var.f402253g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    jb5Var.f402254h = nh5Var3;
                }
                return 0;
            case 7:
                jb5Var.f402255i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
