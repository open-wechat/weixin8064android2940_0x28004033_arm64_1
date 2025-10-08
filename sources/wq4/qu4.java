package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qu4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408501d;

    /* renamed from: e, reason: collision with root package name */
    public String f408502e;

    /* renamed from: f, reason: collision with root package name */
    public String f408503f;

    /* renamed from: g, reason: collision with root package name */
    public String f408504g;

    /* renamed from: h, reason: collision with root package name */
    public String f408505h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qu4)) {
            return false;
        }
        qu4 qu4Var = (qu4) fVar;
        return oy0.f.a(this.BaseRequest, qu4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408501d), Integer.valueOf(qu4Var.f408501d)) && oy0.f.a(this.f408502e, qu4Var.f408502e) && oy0.f.a(this.f408503f, qu4Var.f408503f) && oy0.f.a(this.f408504g, qu4Var.f408504g) && oy0.f.a(this.f408505h, qu4Var.f408505h);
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
            aVar.e(2, this.f408501d);
            String str = this.f408502e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408503f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408504g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f408505h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408501d);
            String str5 = this.f408502e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f408503f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f408504g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f408505h;
            return str8 != null ? i17 + gl5.a.j(6, str8) : i17;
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
        qu4 qu4Var = (qu4) objArr[1];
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
                    qu4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qu4Var.f408501d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qu4Var.f408502e = aVar3.k(iIntValue);
                return 0;
            case 4:
                qu4Var.f408503f = aVar3.k(iIntValue);
                return 0;
            case 5:
                qu4Var.f408504g = aVar3.k(iIntValue);
                return 0;
            case 6:
                qu4Var.f408505h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
