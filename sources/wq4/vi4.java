package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vi4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412552d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f412553e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f412554f;

    /* renamed from: g, reason: collision with root package name */
    public String f412555g;

    /* renamed from: h, reason: collision with root package name */
    public int f412556h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vi4)) {
            return false;
        }
        vi4 vi4Var = (vi4) fVar;
        return oy0.f.a(this.BaseRequest, vi4Var.BaseRequest) && oy0.f.a(this.f412552d, vi4Var.f412552d) && oy0.f.a(this.f412553e, vi4Var.f412553e) && oy0.f.a(this.f412554f, vi4Var.f412554f) && oy0.f.a(this.f412555g, vi4Var.f412555g) && oy0.f.a(Integer.valueOf(this.f412556h), Integer.valueOf(vi4Var.f412556h));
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
            String str = this.f412552d;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f412553e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f412553e.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f412554f;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f412554f.writeFields(aVar);
            }
            String str2 = this.f412555g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f412556h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f412552d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            nh5 nh5Var3 = this.f412553e;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(3, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f412554f;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(4, nh5Var4.computeSize());
            }
            String str4 = this.f412555g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            return i17 + gl5.a.e(6, this.f412556h);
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
        vi4 vi4Var = (vi4) objArr[1];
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
                    vi4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vi4Var.f412552d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    vi4Var.f412553e = nh5Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    vi4Var.f412554f = nh5Var6;
                }
                return 0;
            case 5:
                vi4Var.f412555g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vi4Var.f412556h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
