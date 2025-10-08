package pp;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class r extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f329343d;

    /* renamed from: e, reason: collision with root package name */
    public int f329344e;

    /* renamed from: f, reason: collision with root package name */
    public long f329345f;

    /* renamed from: g, reason: collision with root package name */
    public String f329346g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.BaseRequest, rVar.BaseRequest) && oy0.f.a(this.f329343d, rVar.f329343d) && oy0.f.a(Integer.valueOf(this.f329344e), Integer.valueOf(rVar.f329344e)) && oy0.f.a(Long.valueOf(this.f329345f), Long.valueOf(rVar.f329345f)) && oy0.f.a(this.f329346g, rVar.f329346g);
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
            String str = this.f329343d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f329344e);
            aVar.h(4, this.f329345f);
            String str2 = this.f329346g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f329343d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f329344e) + gl5.a.h(4, this.f329345f);
            String str4 = this.f329346g;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        r rVar = (r) objArr[1];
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
                rVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rVar.f329343d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rVar.f329344e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            rVar.f329345f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        rVar.f329346g = aVar3.k(iIntValue);
        return 0;
    }
}
