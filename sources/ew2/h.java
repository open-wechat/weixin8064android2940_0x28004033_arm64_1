package ew2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class h extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f224377d;

    /* renamed from: e, reason: collision with root package name */
    public String f224378e;

    /* renamed from: f, reason: collision with root package name */
    public int f224379f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f224380g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.BaseRequest, hVar.BaseRequest) && oy0.f.a(this.f224377d, hVar.f224377d) && oy0.f.a(this.f224378e, hVar.f224378e) && oy0.f.a(Integer.valueOf(this.f224379f), Integer.valueOf(hVar.f224379f)) && oy0.f.a(this.f224380g, hVar.f224380g);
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
            String str = this.f224377d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f224378e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f224379f);
            com.tencent.mm.protobuf.g gVar = this.f224380g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f224377d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f224378e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f224379f);
            com.tencent.mm.protobuf.g gVar2 = this.f224380g;
            return gVar2 != null ? iE + gl5.a.b(5, gVar2) : iE;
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
        h hVar = (h) objArr[1];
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
                hVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f224377d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hVar.f224378e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            hVar.f224379f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        hVar.f224380g = aVar3.d(iIntValue);
        return 0;
    }
}
