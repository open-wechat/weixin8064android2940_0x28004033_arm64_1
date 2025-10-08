package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gc5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399795d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f399796e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399797f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399798g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc5)) {
            return false;
        }
        gc5 gc5Var = (gc5) fVar;
        return oy0.f.a(this.BaseRequest, gc5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399795d), Integer.valueOf(gc5Var.f399795d)) && oy0.f.a(this.f399796e, gc5Var.f399796e) && oy0.f.a(this.f399797f, gc5Var.f399797f) && oy0.f.a(this.f399798g, gc5Var.f399798g);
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
            aVar.e(2, this.f399795d);
            aVar.g(3, 3, this.f399796e);
            com.tencent.mm.protobuf.g gVar = this.f399797f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399798g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399795d) + gl5.a.g(3, 3, this.f399796e);
            com.tencent.mm.protobuf.g gVar3 = this.f399797f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f399798g;
            return gVar4 != null ? i17 + gl5.a.b(5, gVar4) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399796e.clear();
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
        gc5 gc5Var = (gc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                gc5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            gc5Var.f399795d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gc5Var.f399796e.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue == 4) {
            gc5Var.f399797f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        gc5Var.f399798g = aVar3.d(iIntValue);
        return 0;
    }
}
