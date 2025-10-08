package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r75 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408830d;

    /* renamed from: e, reason: collision with root package name */
    public String f408831e;

    /* renamed from: f, reason: collision with root package name */
    public String f408832f;

    /* renamed from: g, reason: collision with root package name */
    public String f408833g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r75)) {
            return false;
        }
        r75 r75Var = (r75) fVar;
        return oy0.f.a(this.BaseRequest, r75Var.BaseRequest) && oy0.f.a(this.f408830d, r75Var.f408830d) && oy0.f.a(this.f408831e, r75Var.f408831e) && oy0.f.a(this.f408832f, r75Var.f408832f) && oy0.f.a(this.f408833g, r75Var.f408833g);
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
            String str = this.f408830d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408831e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408832f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f408833g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f408830d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f408831e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f408832f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f408833g;
            return str8 != null ? i17 + gl5.a.j(5, str8) : i17;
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
        r75 r75Var = (r75) objArr[1];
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
                r75Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            r75Var.f408830d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r75Var.f408831e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            r75Var.f408832f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        r75Var.f408833g = aVar3.k(iIntValue);
        return 0;
    }
}
