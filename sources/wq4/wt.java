package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wt extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413704d;

    /* renamed from: e, reason: collision with root package name */
    public String f413705e;

    /* renamed from: f, reason: collision with root package name */
    public String f413706f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f413707g;

    /* renamed from: h, reason: collision with root package name */
    public String f413708h;

    /* renamed from: i, reason: collision with root package name */
    public int f413709i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wt)) {
            return false;
        }
        wt wtVar = (wt) fVar;
        return oy0.f.a(this.BaseRequest, wtVar.BaseRequest) && oy0.f.a(this.f413704d, wtVar.f413704d) && oy0.f.a(this.f413705e, wtVar.f413705e) && oy0.f.a(this.f413706f, wtVar.f413706f) && oy0.f.a(Boolean.valueOf(this.f413707g), Boolean.valueOf(wtVar.f413707g)) && oy0.f.a(this.f413708h, wtVar.f413708h) && oy0.f.a(Integer.valueOf(this.f413709i), Integer.valueOf(wtVar.f413709i));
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
            String str = this.f413704d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413705e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413706f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f413707g);
            String str4 = this.f413708h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f413709i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f413704d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f413705e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f413706f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iA = i17 + gl5.a.a(5, this.f413707g);
            String str8 = this.f413708h;
            if (str8 != null) {
                iA += gl5.a.j(6, str8);
            }
            return iA + gl5.a.e(7, this.f413709i);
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
        wt wtVar = (wt) objArr[1];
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
                    wtVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wtVar.f413704d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wtVar.f413705e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wtVar.f413706f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wtVar.f413707g = aVar3.c(iIntValue);
                return 0;
            case 6:
                wtVar.f413708h = aVar3.k(iIntValue);
                return 0;
            case 7:
                wtVar.f413709i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
