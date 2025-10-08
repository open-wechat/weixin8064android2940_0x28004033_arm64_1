package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ye6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f415135d;

    /* renamed from: e, reason: collision with root package name */
    public String f415136e;

    /* renamed from: f, reason: collision with root package name */
    public ni f415137f;

    /* renamed from: g, reason: collision with root package name */
    public ni f415138g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ye6)) {
            return false;
        }
        ye6 ye6Var = (ye6) fVar;
        return oy0.f.a(this.BaseRequest, ye6Var.BaseRequest) && oy0.f.a(this.f415135d, ye6Var.f415135d) && oy0.f.a(this.f415136e, ye6Var.f415136e) && oy0.f.a(this.f415137f, ye6Var.f415137f) && oy0.f.a(this.f415138g, ye6Var.f415138g);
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
            String str = this.f415135d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415136e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            ni niVar = this.f415137f;
            if (niVar != null) {
                aVar.i(4, niVar.computeSize());
                this.f415137f.writeFields(aVar);
            }
            ni niVar2 = this.f415138g;
            if (niVar2 != null) {
                aVar.i(5, niVar2.computeSize());
                this.f415138g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f415135d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f415136e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            ni niVar3 = this.f415137f;
            if (niVar3 != null) {
                i17 += gl5.a.i(4, niVar3.computeSize());
            }
            ni niVar4 = this.f415138g;
            return niVar4 != null ? i17 + gl5.a.i(5, niVar4.computeSize()) : i17;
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
        ye6 ye6Var = (ye6) objArr[1];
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
                ye6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ye6Var.f415135d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ye6Var.f415136e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ni niVar5 = new ni();
                if (bArr2 != null && bArr2.length > 0) {
                    niVar5.parseFrom(bArr2);
                }
                ye6Var.f415137f = niVar5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ni niVar6 = new ni();
            if (bArr3 != null && bArr3.length > 0) {
                niVar6.parseFrom(bArr3);
            }
            ye6Var.f415138g = niVar6;
        }
        return 0;
    }
}
