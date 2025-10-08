package wd0;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes7.dex */
public class c extends df5 {

    /* renamed from: d */
    public String f390561d;

    /* renamed from: e */
    public String f390562e;

    /* renamed from: f */
    public String f390563f;

    /* renamed from: g */
    public String f390564g;

    /* renamed from: h */
    public String f390565h;

    /* renamed from: i */
    public int f390566i;

    /* renamed from: m */
    public String f390567m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.BaseRequest, cVar.BaseRequest) && oy0.f.a(this.f390561d, cVar.f390561d) && oy0.f.a(this.f390562e, cVar.f390562e) && oy0.f.a(this.f390563f, cVar.f390563f) && oy0.f.a(this.f390564g, cVar.f390564g) && oy0.f.a(this.f390565h, cVar.f390565h) && oy0.f.a(Integer.valueOf(this.f390566i), Integer.valueOf(cVar.f390566i)) && oy0.f.a(this.f390567m, cVar.f390567m);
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
            String str = this.f390561d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f390562e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f390563f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f390564g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f390565h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f390566i);
            String str6 = this.f390567m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f390561d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f390562e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f390563f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f390564g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f390565h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            int iE = i17 + gl5.a.e(7, this.f390566i);
            String str12 = this.f390567m;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        c cVar = (c) objArr[1];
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
                    cVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cVar.f390561d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cVar.f390562e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cVar.f390563f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cVar.f390564g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cVar.f390565h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cVar.f390566i = aVar3.g(iIntValue);
                return 0;
            case 8:
                cVar.f390567m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
