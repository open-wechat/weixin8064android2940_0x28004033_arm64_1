package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class m2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f386609d;

    /* renamed from: e, reason: collision with root package name */
    public int f386610e;

    /* renamed from: f, reason: collision with root package name */
    public String f386611f;

    /* renamed from: g, reason: collision with root package name */
    public int f386612g;

    /* renamed from: h, reason: collision with root package name */
    public int f386613h;

    /* renamed from: i, reason: collision with root package name */
    public String f386614i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) fVar;
        return oy0.f.a(this.BaseRequest, m2Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f386609d), Integer.valueOf(m2Var.f386609d)) && oy0.f.a(Integer.valueOf(this.f386610e), Integer.valueOf(m2Var.f386610e)) && oy0.f.a(this.f386611f, m2Var.f386611f) && oy0.f.a(Integer.valueOf(this.f386612g), Integer.valueOf(m2Var.f386612g)) && oy0.f.a(Integer.valueOf(this.f386613h), Integer.valueOf(m2Var.f386613h)) && oy0.f.a(this.f386614i, m2Var.f386614i);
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
            aVar.e(2, this.f386609d);
            aVar.e(3, this.f386610e);
            String str = this.f386611f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f386612g);
            aVar.e(6, this.f386613h);
            String str2 = this.f386614i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f386609d) + gl5.a.e(3, this.f386610e);
            String str3 = this.f386611f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f386612g) + gl5.a.e(6, this.f386613h);
            String str4 = this.f386614i;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        m2 m2Var = (m2) objArr[1];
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
                    m2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m2Var.f386609d = aVar3.g(iIntValue);
                return 0;
            case 3:
                m2Var.f386610e = aVar3.g(iIntValue);
                return 0;
            case 4:
                m2Var.f386611f = aVar3.k(iIntValue);
                return 0;
            case 5:
                m2Var.f386612g = aVar3.g(iIntValue);
                return 0;
            case 6:
                m2Var.f386613h = aVar3.g(iIntValue);
                return 0;
            case 7:
                m2Var.f386614i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
