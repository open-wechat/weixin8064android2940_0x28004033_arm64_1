package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class my extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public cd f405246d;

    /* renamed from: e, reason: collision with root package name */
    public String f405247e;

    /* renamed from: f, reason: collision with root package name */
    public long f405248f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof my)) {
            return false;
        }
        my myVar = (my) fVar;
        return oy0.f.a(this.BaseRequest, myVar.BaseRequest) && oy0.f.a(this.f405246d, myVar.f405246d) && oy0.f.a(this.f405247e, myVar.f405247e) && oy0.f.a(Long.valueOf(this.f405248f), Long.valueOf(myVar.f405248f));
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
            cd cdVar = this.f405246d;
            if (cdVar != null) {
                aVar.i(2, cdVar.computeSize());
                this.f405246d.writeFields(aVar);
            }
            String str = this.f405247e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f405248f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            cd cdVar2 = this.f405246d;
            if (cdVar2 != null) {
                i17 += gl5.a.i(2, cdVar2.computeSize());
            }
            String str2 = this.f405247e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.h(4, this.f405248f);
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
        my myVar = (my) objArr[1];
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
                myVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                myVar.f405247e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            myVar.f405248f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            cd cdVar3 = new cd();
            if (bArr2 != null && bArr2.length > 0) {
                cdVar3.parseFrom(bArr2);
            }
            myVar.f405246d = cdVar3;
        }
        return 0;
    }
}
