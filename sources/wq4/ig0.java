package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ig0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401559d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401560e;

    /* renamed from: f, reason: collision with root package name */
    public String f401561f;

    /* renamed from: g, reason: collision with root package name */
    public String f401562g;

    /* renamed from: h, reason: collision with root package name */
    public int f401563h;

    /* renamed from: i, reason: collision with root package name */
    public String f401564i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ig0)) {
            return false;
        }
        ig0 ig0Var = (ig0) fVar;
        return oy0.f.a(this.BaseRequest, ig0Var.BaseRequest) && oy0.f.a(this.f401559d, ig0Var.f401559d) && oy0.f.a(this.f401560e, ig0Var.f401560e) && oy0.f.a(this.f401561f, ig0Var.f401561f) && oy0.f.a(this.f401562g, ig0Var.f401562g) && oy0.f.a(Integer.valueOf(this.f401563h), Integer.valueOf(ig0Var.f401563h)) && oy0.f.a(this.f401564i, ig0Var.f401564i);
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
            com.tencent.mm.protobuf.g gVar = this.f401559d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401560e;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            String str = this.f401561f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f401562g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f401563h);
            String str3 = this.f401564i;
            if (str3 != null) {
                aVar.j(101, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f401559d;
            if (gVar3 != null) {
                i17 += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f401560e;
            if (gVar4 != null) {
                i17 += gl5.a.b(3, gVar4);
            }
            String str4 = this.f401561f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f401562g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iE = i17 + gl5.a.e(6, this.f401563h);
            String str6 = this.f401564i;
            return str6 != null ? iE + gl5.a.j(101, str6) : iE;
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
        ig0 ig0Var = (ig0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 101) {
            ig0Var.f401564i = aVar3.k(iIntValue);
            return 0;
        }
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
                    ig0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ig0Var.f401559d = aVar3.d(iIntValue);
                return 0;
            case 3:
                ig0Var.f401560e = aVar3.d(iIntValue);
                return 0;
            case 4:
                ig0Var.f401561f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ig0Var.f401562g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ig0Var.f401563h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
