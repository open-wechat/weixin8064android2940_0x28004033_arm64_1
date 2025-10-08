package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a76 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394510d;

    /* renamed from: e, reason: collision with root package name */
    public long f394511e;

    /* renamed from: f, reason: collision with root package name */
    public int f394512f;

    /* renamed from: g, reason: collision with root package name */
    public int f394513g;

    /* renamed from: h, reason: collision with root package name */
    public int f394514h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a76)) {
            return false;
        }
        a76 a76Var = (a76) fVar;
        return oy0.f.a(this.BaseRequest, a76Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f394510d), Integer.valueOf(a76Var.f394510d)) && oy0.f.a(Long.valueOf(this.f394511e), Long.valueOf(a76Var.f394511e)) && oy0.f.a(Integer.valueOf(this.f394512f), Integer.valueOf(a76Var.f394512f)) && oy0.f.a(Integer.valueOf(this.f394513g), Integer.valueOf(a76Var.f394513g)) && oy0.f.a(Integer.valueOf(this.f394514h), Integer.valueOf(a76Var.f394514h));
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
            aVar.e(2, this.f394510d);
            aVar.h(3, this.f394511e);
            aVar.e(4, this.f394512f);
            aVar.e(5, this.f394513g);
            aVar.e(6, this.f394514h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394510d) + gl5.a.h(3, this.f394511e) + gl5.a.e(4, this.f394512f) + gl5.a.e(5, this.f394513g) + gl5.a.e(6, this.f394514h);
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
        a76 a76Var = (a76) objArr[1];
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
                    a76Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                a76Var.f394510d = aVar3.g(iIntValue);
                return 0;
            case 3:
                a76Var.f394511e = aVar3.i(iIntValue);
                return 0;
            case 4:
                a76Var.f394512f = aVar3.g(iIntValue);
                return 0;
            case 5:
                a76Var.f394513g = aVar3.g(iIntValue);
                return 0;
            case 6:
                a76Var.f394514h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
