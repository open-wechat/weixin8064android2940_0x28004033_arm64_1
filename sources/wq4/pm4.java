package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pm4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407498d;

    /* renamed from: e, reason: collision with root package name */
    public String f407499e;

    /* renamed from: f, reason: collision with root package name */
    public String f407500f;

    /* renamed from: g, reason: collision with root package name */
    public r1 f407501g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm4)) {
            return false;
        }
        pm4 pm4Var = (pm4) fVar;
        return oy0.f.a(this.BaseRequest, pm4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407498d), Integer.valueOf(pm4Var.f407498d)) && oy0.f.a(this.f407499e, pm4Var.f407499e) && oy0.f.a(this.f407500f, pm4Var.f407500f) && oy0.f.a(this.f407501g, pm4Var.f407501g);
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
            aVar.e(2, this.f407498d);
            String str = this.f407499e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407500f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            r1 r1Var = this.f407501g;
            if (r1Var != null) {
                aVar.i(5, r1Var.computeSize());
                this.f407501g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407498d);
            String str3 = this.f407499e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f407500f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            r1 r1Var2 = this.f407501g;
            return r1Var2 != null ? i17 + gl5.a.i(5, r1Var2.computeSize()) : i17;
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
        pm4 pm4Var = (pm4) objArr[1];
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
                pm4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            pm4Var.f407498d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pm4Var.f407499e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pm4Var.f407500f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            r1 r1Var3 = new r1();
            if (bArr2 != null && bArr2.length > 0) {
                r1Var3.parseFrom(bArr2);
            }
            pm4Var.f407501g = r1Var3;
        }
        return 0;
    }
}
