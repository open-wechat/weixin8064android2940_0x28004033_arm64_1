package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ch0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396391d;

    /* renamed from: e, reason: collision with root package name */
    public int f396392e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396393f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396394g;

    /* renamed from: h, reason: collision with root package name */
    public int f396395h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ch0)) {
            return false;
        }
        ch0 ch0Var = (ch0) fVar;
        return oy0.f.a(this.BaseRequest, ch0Var.BaseRequest) && oy0.f.a(this.f396391d, ch0Var.f396391d) && oy0.f.a(Integer.valueOf(this.f396392e), Integer.valueOf(ch0Var.f396392e)) && oy0.f.a(this.f396393f, ch0Var.f396393f) && oy0.f.a(this.f396394g, ch0Var.f396394g) && oy0.f.a(Integer.valueOf(this.f396395h), Integer.valueOf(ch0Var.f396395h));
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
            String str = this.f396391d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396392e);
            com.tencent.mm.protobuf.g gVar = this.f396393f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396394g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            aVar.e(6, this.f396395h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f396391d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f396392e);
            com.tencent.mm.protobuf.g gVar3 = this.f396393f;
            if (gVar3 != null) {
                iE += gl5.a.b(4, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f396394g;
            if (gVar4 != null) {
                iE += gl5.a.b(5, gVar4);
            }
            return iE + gl5.a.e(6, this.f396395h);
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
        ch0 ch0Var = (ch0) objArr[1];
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
                    ch0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ch0Var.f396391d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ch0Var.f396392e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ch0Var.f396393f = aVar3.d(iIntValue);
                return 0;
            case 5:
                ch0Var.f396394g = aVar3.d(iIntValue);
                return 0;
            case 6:
                ch0Var.f396395h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
