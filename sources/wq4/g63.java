package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399652d;

    /* renamed from: e, reason: collision with root package name */
    public String f399653e;

    /* renamed from: f, reason: collision with root package name */
    public String f399654f;

    /* renamed from: g, reason: collision with root package name */
    public String f399655g;

    /* renamed from: h, reason: collision with root package name */
    public cd f399656h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g63)) {
            return false;
        }
        g63 g63Var = (g63) fVar;
        return oy0.f.a(this.BaseRequest, g63Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399652d), Integer.valueOf(g63Var.f399652d)) && oy0.f.a(this.f399653e, g63Var.f399653e) && oy0.f.a(this.f399654f, g63Var.f399654f) && oy0.f.a(this.f399655g, g63Var.f399655g) && oy0.f.a(this.f399656h, g63Var.f399656h);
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
            aVar.e(2, this.f399652d);
            String str = this.f399653e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399654f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399655g;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            cd cdVar = this.f399656h;
            if (cdVar != null) {
                aVar.i(10, cdVar.computeSize());
                this.f399656h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399652d);
            String str4 = this.f399653e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f399654f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f399655g;
            if (str6 != null) {
                i17 += gl5.a.j(7, str6);
            }
            cd cdVar2 = this.f399656h;
            return cdVar2 != null ? i17 + gl5.a.i(10, cdVar2.computeSize()) : i17;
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
        g63 g63Var = (g63) objArr[1];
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
                g63Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            g63Var.f399652d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            g63Var.f399653e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            g63Var.f399654f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 7) {
            g63Var.f399655g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 10) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            cd cdVar3 = new cd();
            if (bArr2 != null && bArr2.length > 0) {
                cdVar3.parseFrom(bArr2);
            }
            g63Var.f399656h = cdVar3;
        }
        return 0;
    }
}
