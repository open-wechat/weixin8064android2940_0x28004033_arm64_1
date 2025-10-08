package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p53 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407098d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f407099e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f407100f;

    /* renamed from: g, reason: collision with root package name */
    public String f407101g;

    /* renamed from: h, reason: collision with root package name */
    public int f407102h;

    /* renamed from: i, reason: collision with root package name */
    public int f407103i;

    /* renamed from: m, reason: collision with root package name */
    public ag0 f407104m;

    static {
        new p53();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p53)) {
            return false;
        }
        p53 p53Var = (p53) fVar;
        return oy0.f.a(this.BaseResponse, p53Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407098d), Integer.valueOf(p53Var.f407098d)) && oy0.f.a(this.f407099e, p53Var.f407099e) && oy0.f.a(Integer.valueOf(this.f407100f), Integer.valueOf(p53Var.f407100f)) && oy0.f.a(this.f407101g, p53Var.f407101g) && oy0.f.a(Integer.valueOf(this.f407102h), Integer.valueOf(p53Var.f407102h)) && oy0.f.a(Integer.valueOf(this.f407103i), Integer.valueOf(p53Var.f407103i)) && oy0.f.a(this.f407104m, p53Var.f407104m);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407099e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f407098d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f407100f);
            String str = this.f407101g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f407102h);
            aVar.e(8, this.f407103i);
            ag0 ag0Var = this.f407104m;
            if (ag0Var != null) {
                aVar.i(9, ag0Var.computeSize());
                this.f407104m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407098d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f407100f);
            String str2 = this.f407101g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            int iE = i17 + gl5.a.e(6, this.f407102h) + gl5.a.e(8, this.f407103i);
            ag0 ag0Var2 = this.f407104m;
            return ag0Var2 != null ? iE + gl5.a.i(9, ag0Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                this.f407098d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    vf0 vf0Var = new vf0();
                    if (bArr2 != null && bArr2.length > 0) {
                        vf0Var.parseFrom(bArr2);
                    }
                    linkedList.add(vf0Var);
                }
                return 0;
            case 4:
                this.f407100f = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f407101g = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f407102h = aVar3.g(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                this.f407103i = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ag0 ag0Var3 = new ag0();
                    if (bArr3 != null && bArr3.length > 0) {
                        ag0Var3.parseFrom(bArr3);
                    }
                    this.f407104m = ag0Var3;
                }
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (p53) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
