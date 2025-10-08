package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vd5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public float f412421d;

    /* renamed from: e, reason: collision with root package name */
    public float f412422e;

    /* renamed from: f, reason: collision with root package name */
    public float f412423f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412424g;

    /* renamed from: h, reason: collision with root package name */
    public String f412425h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f412426i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f412427m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vd5)) {
            return false;
        }
        vd5 vd5Var = (vd5) fVar;
        return oy0.f.a(this.BaseRequest, vd5Var.BaseRequest) && oy0.f.a(Float.valueOf(this.f412421d), Float.valueOf(vd5Var.f412421d)) && oy0.f.a(Float.valueOf(this.f412422e), Float.valueOf(vd5Var.f412422e)) && oy0.f.a(Float.valueOf(this.f412423f), Float.valueOf(vd5Var.f412423f)) && oy0.f.a(this.f412424g, vd5Var.f412424g) && oy0.f.a(this.f412425h, vd5Var.f412425h) && oy0.f.a(Boolean.valueOf(this.f412426i), Boolean.valueOf(vd5Var.f412426i)) && oy0.f.a(Boolean.valueOf(this.f412427m), Boolean.valueOf(vd5Var.f412427m));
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
            aVar.d(2, this.f412421d);
            aVar.d(3, this.f412422e);
            aVar.d(4, this.f412423f);
            com.tencent.mm.protobuf.g gVar = this.f412424g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            String str = this.f412425h;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.a(7, this.f412426i);
            aVar.a(8, this.f412427m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.d(2, this.f412421d) + gl5.a.d(3, this.f412422e) + gl5.a.d(4, this.f412423f);
            com.tencent.mm.protobuf.g gVar2 = this.f412424g;
            if (gVar2 != null) {
                i17 += gl5.a.b(5, gVar2);
            }
            String str2 = this.f412425h;
            if (str2 != null) {
                i17 += gl5.a.j(6, str2);
            }
            return i17 + gl5.a.a(7, this.f412426i) + gl5.a.a(8, this.f412427m);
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
        vd5 vd5Var = (vd5) objArr[1];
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
                    vd5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vd5Var.f412421d = aVar3.f(iIntValue);
                return 0;
            case 3:
                vd5Var.f412422e = aVar3.f(iIntValue);
                return 0;
            case 4:
                vd5Var.f412423f = aVar3.f(iIntValue);
                return 0;
            case 5:
                vd5Var.f412424g = aVar3.d(iIntValue);
                return 0;
            case 6:
                vd5Var.f412425h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vd5Var.f412426i = aVar3.c(iIntValue);
                return 0;
            case 8:
                vd5Var.f412427m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
