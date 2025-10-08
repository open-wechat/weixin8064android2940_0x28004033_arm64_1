package pp;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class g extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f329297d;

    /* renamed from: e, reason: collision with root package name */
    public String f329298e;

    /* renamed from: f, reason: collision with root package name */
    public int f329299f;

    /* renamed from: g, reason: collision with root package name */
    public String f329300g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.BaseRequest, gVar.BaseRequest) && oy0.f.a(this.f329297d, gVar.f329297d) && oy0.f.a(this.f329298e, gVar.f329298e) && oy0.f.a(Integer.valueOf(this.f329299f), Integer.valueOf(gVar.f329299f)) && oy0.f.a(this.f329300g, gVar.f329300g);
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
            String str = this.f329297d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f329298e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f329299f);
            String str3 = this.f329300g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f329297d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f329298e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f329299f);
            String str6 = this.f329300g;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                gVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            gVar.f329297d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gVar.f329298e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            gVar.f329299f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        gVar.f329300g = aVar3.k(iIntValue);
        return 0;
    }
}
