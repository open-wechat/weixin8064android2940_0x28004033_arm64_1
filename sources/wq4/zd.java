package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zd extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f415943d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f415944e;

    /* renamed from: f, reason: collision with root package name */
    public int f415945f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zd)) {
            return false;
        }
        zd zdVar = (zd) fVar;
        return oy0.f.a(this.BaseRequest, zdVar.BaseRequest) && oy0.f.a(this.f415943d, zdVar.f415943d) && oy0.f.a(Integer.valueOf(this.f415944e), Integer.valueOf(zdVar.f415944e)) && oy0.f.a(Integer.valueOf(this.f415945f), Integer.valueOf(zdVar.f415945f));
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
            aVar.g(2, 8, this.f415943d);
            aVar.e(3, this.f415944e);
            aVar.e(4, this.f415945f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.f415943d) + gl5.a.e(3, this.f415944e) + gl5.a.e(4, this.f415945f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415943d.clear();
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
        zd zdVar = (zd) objArr[1];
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
                zdVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                zdVar.f415944e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            zdVar.f415945f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            fu4 fu4Var = new fu4();
            if (bArr3 != null && bArr3.length > 0) {
                fu4Var.parseFrom(bArr3);
            }
            zdVar.f415943d.add(fu4Var);
        }
        return 0;
    }
}
