package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jn6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402579d;

    /* renamed from: e, reason: collision with root package name */
    public nn6 f402580e;

    /* renamed from: f, reason: collision with root package name */
    public long f402581f;

    /* renamed from: g, reason: collision with root package name */
    public String f402582g;

    /* renamed from: h, reason: collision with root package name */
    public String f402583h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jn6)) {
            return false;
        }
        jn6 jn6Var = (jn6) fVar;
        return oy0.f.a(this.BaseRequest, jn6Var.BaseRequest) && oy0.f.a(this.f402579d, jn6Var.f402579d) && oy0.f.a(this.f402580e, jn6Var.f402580e) && oy0.f.a(Long.valueOf(this.f402581f), Long.valueOf(jn6Var.f402581f)) && oy0.f.a(this.f402582g, jn6Var.f402582g) && oy0.f.a(this.f402583h, jn6Var.f402583h);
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
            String str = this.f402579d;
            if (str != null) {
                aVar.j(2, str);
            }
            nn6 nn6Var = this.f402580e;
            if (nn6Var != null) {
                aVar.i(3, nn6Var.computeSize());
                this.f402580e.writeFields(aVar);
            }
            aVar.h(4, this.f402581f);
            String str2 = this.f402582g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f402583h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f402579d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            nn6 nn6Var2 = this.f402580e;
            if (nn6Var2 != null) {
                i17 += gl5.a.i(3, nn6Var2.computeSize());
            }
            int iH = i17 + gl5.a.h(4, this.f402581f);
            String str5 = this.f402582g;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            String str6 = this.f402583h;
            return str6 != null ? iH + gl5.a.j(6, str6) : iH;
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
        jn6 jn6Var = (jn6) objArr[1];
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
                    jn6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jn6Var.f402579d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nn6 nn6Var3 = new nn6();
                    if (bArr2 != null && bArr2.length > 0) {
                        nn6Var3.parseFrom(bArr2);
                    }
                    jn6Var.f402580e = nn6Var3;
                }
                return 0;
            case 4:
                jn6Var.f402581f = aVar3.i(iIntValue);
                return 0;
            case 5:
                jn6Var.f402582g = aVar3.k(iIntValue);
                return 0;
            case 6:
                jn6Var.f402583h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
