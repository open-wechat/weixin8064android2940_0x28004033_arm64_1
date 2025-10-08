package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fz4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399524d;

    /* renamed from: e, reason: collision with root package name */
    public String f399525e;

    /* renamed from: f, reason: collision with root package name */
    public int f399526f;

    /* renamed from: g, reason: collision with root package name */
    public String f399527g;

    /* renamed from: h, reason: collision with root package name */
    public int f399528h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f399529i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fz4)) {
            return false;
        }
        fz4 fz4Var = (fz4) fVar;
        return oy0.f.a(this.BaseRequest, fz4Var.BaseRequest) && oy0.f.a(this.f399524d, fz4Var.f399524d) && oy0.f.a(this.f399525e, fz4Var.f399525e) && oy0.f.a(Integer.valueOf(this.f399526f), Integer.valueOf(fz4Var.f399526f)) && oy0.f.a(this.f399527g, fz4Var.f399527g) && oy0.f.a(Integer.valueOf(this.f399528h), Integer.valueOf(fz4Var.f399528h)) && oy0.f.a(Boolean.valueOf(this.f399529i), Boolean.valueOf(fz4Var.f399529i));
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
            String str = this.f399524d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399525e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399526f);
            String str3 = this.f399527g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f399528h);
            aVar.a(7, this.f399529i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f399524d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f399525e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f399526f);
            String str6 = this.f399527g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f399528h) + gl5.a.a(7, this.f399529i);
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
        fz4 fz4Var = (fz4) objArr[1];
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
                    fz4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fz4Var.f399524d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fz4Var.f399525e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fz4Var.f399526f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fz4Var.f399527g = aVar3.k(iIntValue);
                return 0;
            case 6:
                fz4Var.f399528h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fz4Var.f399529i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
