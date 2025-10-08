package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396013d;

    /* renamed from: e, reason: collision with root package name */
    public int f396014e;

    /* renamed from: f, reason: collision with root package name */
    public String f396015f;

    /* renamed from: g, reason: collision with root package name */
    public String f396016g;

    /* renamed from: h, reason: collision with root package name */
    public int f396017h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(this.BaseRequest, c0Var.BaseRequest) && oy0.f.a(this.f396013d, c0Var.f396013d) && oy0.f.a(Integer.valueOf(this.f396014e), Integer.valueOf(c0Var.f396014e)) && oy0.f.a(this.f396015f, c0Var.f396015f) && oy0.f.a(this.f396016g, c0Var.f396016g) && oy0.f.a(Integer.valueOf(this.f396017h), Integer.valueOf(c0Var.f396017h));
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
            String str = this.f396013d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396014e);
            String str2 = this.f396015f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396016g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f396017h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f396013d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f396014e);
            String str5 = this.f396015f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f396016g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f396017h);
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
        c0 c0Var = (c0) objArr[1];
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
                    c0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                c0Var.f396013d = aVar3.k(iIntValue);
                return 0;
            case 3:
                c0Var.f396014e = aVar3.g(iIntValue);
                return 0;
            case 4:
                c0Var.f396015f = aVar3.k(iIntValue);
                return 0;
            case 5:
                c0Var.f396016g = aVar3.k(iIntValue);
                return 0;
            case 6:
                c0Var.f396017h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
