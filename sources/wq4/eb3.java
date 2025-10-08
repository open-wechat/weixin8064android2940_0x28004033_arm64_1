package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class eb3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398084d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f398085e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f398086f;

    /* renamed from: g, reason: collision with root package name */
    public int f398087g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eb3)) {
            return false;
        }
        eb3 eb3Var = (eb3) fVar;
        return oy0.f.a(this.BaseRequest, eb3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f398084d), Integer.valueOf(eb3Var.f398084d)) && oy0.f.a(this.f398085e, eb3Var.f398085e) && oy0.f.a(Integer.valueOf(this.f398086f), Integer.valueOf(eb3Var.f398086f)) && oy0.f.a(Integer.valueOf(this.f398087g), Integer.valueOf(eb3Var.f398087g));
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
            aVar.e(2, this.f398084d);
            aVar.g(3, 8, this.f398085e);
            aVar.e(4, this.f398086f);
            aVar.e(5, this.f398087g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398084d) + gl5.a.g(3, 8, this.f398085e) + gl5.a.e(4, this.f398086f) + gl5.a.e(5, this.f398087g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398085e.clear();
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
        eb3 eb3Var = (eb3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                eb3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            eb3Var.f398084d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                eb3Var.f398086f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            eb3Var.f398087g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            vr4 vr4Var = new vr4();
            if (bArr3 != null && bArr3.length > 0) {
                vr4Var.parseFrom(bArr3);
            }
            eb3Var.f398085e.add(vr4Var);
        }
        return 0;
    }
}
