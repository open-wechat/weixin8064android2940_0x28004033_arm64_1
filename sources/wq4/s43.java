package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s43 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409582d;

    /* renamed from: e, reason: collision with root package name */
    public int f409583e;

    /* renamed from: f, reason: collision with root package name */
    public double f409584f;

    /* renamed from: g, reason: collision with root package name */
    public double f409585g;

    /* renamed from: h, reason: collision with root package name */
    public int f409586h;

    /* renamed from: i, reason: collision with root package name */
    public int f409587i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s43)) {
            return false;
        }
        s43 s43Var = (s43) fVar;
        return oy0.f.a(this.BaseRequest, s43Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409582d), Integer.valueOf(s43Var.f409582d)) && oy0.f.a(Integer.valueOf(this.f409583e), Integer.valueOf(s43Var.f409583e)) && oy0.f.a(Double.valueOf(this.f409584f), Double.valueOf(s43Var.f409584f)) && oy0.f.a(Double.valueOf(this.f409585g), Double.valueOf(s43Var.f409585g)) && oy0.f.a(Integer.valueOf(this.f409586h), Integer.valueOf(s43Var.f409586h)) && oy0.f.a(Integer.valueOf(this.f409587i), Integer.valueOf(s43Var.f409587i));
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
            aVar.e(2, this.f409582d);
            aVar.e(3, this.f409583e);
            aVar.c(4, this.f409584f);
            aVar.c(5, this.f409585g);
            aVar.e(6, this.f409586h);
            aVar.e(7, this.f409587i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409582d) + gl5.a.e(3, this.f409583e) + gl5.a.c(4, this.f409584f) + gl5.a.c(5, this.f409585g) + gl5.a.e(6, this.f409586h) + gl5.a.e(7, this.f409587i);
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
        s43 s43Var = (s43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    s43Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                s43Var.f409582d = aVar3.g(iIntValue);
                return 0;
            case 3:
                s43Var.f409583e = aVar3.g(iIntValue);
                return 0;
            case 4:
                s43Var.f409584f = aVar3.e(iIntValue);
                return 0;
            case 5:
                s43Var.f409585g = aVar3.e(iIntValue);
                return 0;
            case 6:
                s43Var.f409586h = aVar3.g(iIntValue);
                return 0;
            case 7:
                s43Var.f409587i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
