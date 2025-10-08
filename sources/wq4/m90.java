package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class m90 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404771d;

    /* renamed from: e, reason: collision with root package name */
    public String f404772e;

    /* renamed from: f, reason: collision with root package name */
    public int f404773f;

    /* renamed from: g, reason: collision with root package name */
    public int f404774g;

    /* renamed from: h, reason: collision with root package name */
    public int f404775h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m90)) {
            return false;
        }
        m90 m90Var = (m90) fVar;
        return oy0.f.a(this.BaseRequest, m90Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f404771d), Integer.valueOf(m90Var.f404771d)) && oy0.f.a(this.f404772e, m90Var.f404772e) && oy0.f.a(Integer.valueOf(this.f404773f), Integer.valueOf(m90Var.f404773f)) && oy0.f.a(Integer.valueOf(this.f404774g), Integer.valueOf(m90Var.f404774g)) && oy0.f.a(Integer.valueOf(this.f404775h), Integer.valueOf(m90Var.f404775h));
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
            aVar.e(2, this.f404771d);
            String str = this.f404772e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f404773f);
            aVar.e(5, this.f404774g);
            aVar.e(6, this.f404775h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404771d);
            String str2 = this.f404772e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f404773f) + gl5.a.e(5, this.f404774g) + gl5.a.e(6, this.f404775h);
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
        m90 m90Var = (m90) objArr[1];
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
                    m90Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m90Var.f404771d = aVar3.g(iIntValue);
                return 0;
            case 3:
                m90Var.f404772e = aVar3.k(iIntValue);
                return 0;
            case 4:
                m90Var.f404773f = aVar3.g(iIntValue);
                return 0;
            case 5:
                m90Var.f404774g = aVar3.g(iIntValue);
                return 0;
            case 6:
                m90Var.f404775h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
