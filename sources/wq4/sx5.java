package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sx5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410264d;

    /* renamed from: e, reason: collision with root package name */
    public long f410265e;

    /* renamed from: f, reason: collision with root package name */
    public String f410266f;

    /* renamed from: g, reason: collision with root package name */
    public int f410267g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f410268h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f410269i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sx5)) {
            return false;
        }
        sx5 sx5Var = (sx5) fVar;
        return oy0.f.a(this.BaseRequest, sx5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f410264d), Integer.valueOf(sx5Var.f410264d)) && oy0.f.a(Long.valueOf(this.f410265e), Long.valueOf(sx5Var.f410265e)) && oy0.f.a(this.f410266f, sx5Var.f410266f) && oy0.f.a(Integer.valueOf(this.f410267g), Integer.valueOf(sx5Var.f410267g)) && oy0.f.a(this.f410268h, sx5Var.f410268h) && oy0.f.a(Integer.valueOf(this.f410269i), Integer.valueOf(sx5Var.f410269i));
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
            aVar.e(2, this.f410264d);
            aVar.h(3, this.f410265e);
            String str = this.f410266f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f410267g);
            aVar.g(6, 8, this.f410268h);
            aVar.e(7, this.f410269i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410264d) + gl5.a.h(3, this.f410265e);
            String str2 = this.f410266f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f410267g) + gl5.a.g(6, 8, this.f410268h) + gl5.a.e(7, this.f410269i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410268h.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        sx5 sx5Var = (sx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    sx5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                sx5Var.f410264d = aVar3.g(iIntValue);
                return 0;
            case 3:
                sx5Var.f410265e = aVar3.i(iIntValue);
                return 0;
            case 4:
                sx5Var.f410266f = aVar3.k(iIntValue);
                return 0;
            case 5:
                sx5Var.f410267g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    sx5Var.f410268h.add(oh5Var);
                }
                return 0;
            case 7:
                sx5Var.f410269i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
