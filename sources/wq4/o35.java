package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o35 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406226d;

    /* renamed from: e, reason: collision with root package name */
    public int f406227e;

    /* renamed from: f, reason: collision with root package name */
    public String f406228f;

    /* renamed from: g, reason: collision with root package name */
    public String f406229g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o35)) {
            return false;
        }
        o35 o35Var = (o35) fVar;
        return oy0.f.a(this.BaseRequest, o35Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f406226d), Integer.valueOf(o35Var.f406226d)) && oy0.f.a(Integer.valueOf(this.f406227e), Integer.valueOf(o35Var.f406227e)) && oy0.f.a(this.f406228f, o35Var.f406228f) && oy0.f.a(this.f406229g, o35Var.f406229g);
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
            aVar.e(2, this.f406226d);
            aVar.e(3, this.f406227e);
            String str = this.f406228f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f406229g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406226d) + gl5.a.e(3, this.f406227e);
            String str3 = this.f406228f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f406229g;
            return str4 != null ? i17 + gl5.a.j(5, str4) : i17;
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
        o35 o35Var = (o35) objArr[1];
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
                o35Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            o35Var.f406226d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o35Var.f406227e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            o35Var.f406228f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        o35Var.f406229g = aVar3.k(iIntValue);
        return 0;
    }
}
