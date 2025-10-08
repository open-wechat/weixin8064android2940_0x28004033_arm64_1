package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nv5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public vu5 f406064d;

    /* renamed from: e, reason: collision with root package name */
    public String f406065e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f406066f;

    /* renamed from: g, reason: collision with root package name */
    public String f406067g;

    /* renamed from: h, reason: collision with root package name */
    public wv5 f406068h;

    /* renamed from: i, reason: collision with root package name */
    public String f406069i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nv5)) {
            return false;
        }
        nv5 nv5Var = (nv5) fVar;
        return oy0.f.a(this.BaseRequest, nv5Var.BaseRequest) && oy0.f.a(this.f406064d, nv5Var.f406064d) && oy0.f.a(this.f406065e, nv5Var.f406065e) && oy0.f.a(this.f406066f, nv5Var.f406066f) && oy0.f.a(this.f406067g, nv5Var.f406067g) && oy0.f.a(this.f406068h, nv5Var.f406068h) && oy0.f.a(this.f406069i, nv5Var.f406069i);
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
            vu5 vu5Var = this.f406064d;
            if (vu5Var != null) {
                aVar.i(2, vu5Var.computeSize());
                this.f406064d.writeFields(aVar);
            }
            String str = this.f406065e;
            if (str != null) {
                aVar.j(3, str);
            }
            oh5 oh5Var = this.f406066f;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f406066f.writeFields(aVar);
            }
            String str2 = this.f406067g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            wv5 wv5Var = this.f406068h;
            if (wv5Var != null) {
                aVar.i(6, wv5Var.computeSize());
                this.f406068h.writeFields(aVar);
            }
            String str3 = this.f406069i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            vu5 vu5Var2 = this.f406064d;
            if (vu5Var2 != null) {
                i17 += gl5.a.i(2, vu5Var2.computeSize());
            }
            String str4 = this.f406065e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            oh5 oh5Var2 = this.f406066f;
            if (oh5Var2 != null) {
                i17 += gl5.a.i(4, oh5Var2.computeSize());
            }
            String str5 = this.f406067g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            wv5 wv5Var2 = this.f406068h;
            if (wv5Var2 != null) {
                i17 += gl5.a.i(6, wv5Var2.computeSize());
            }
            String str6 = this.f406069i;
            return str6 != null ? i17 + gl5.a.j(7, str6) : i17;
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
        nv5 nv5Var = (nv5) objArr[1];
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
                    nv5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    vu5 vu5Var3 = new vu5();
                    if (bArr2 != null && bArr2.length > 0) {
                        vu5Var3.parseFrom(bArr2);
                    }
                    nv5Var.f406064d = vu5Var3;
                }
                return 0;
            case 3:
                nv5Var.f406065e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var3 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var3.b(bArr3);
                    }
                    nv5Var.f406066f = oh5Var3;
                }
                return 0;
            case 5:
                nv5Var.f406067g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    wv5 wv5Var3 = new wv5();
                    if (bArr4 != null && bArr4.length > 0) {
                        wv5Var3.parseFrom(bArr4);
                    }
                    nv5Var.f406068h = wv5Var3;
                }
                return 0;
            case 7:
                nv5Var.f406069i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
