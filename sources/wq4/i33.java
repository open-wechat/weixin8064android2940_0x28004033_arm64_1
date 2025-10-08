package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i33 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401305d;

    /* renamed from: e, reason: collision with root package name */
    public double f401306e;

    /* renamed from: f, reason: collision with root package name */
    public double f401307f;

    /* renamed from: g, reason: collision with root package name */
    public long f401308g;

    /* renamed from: h, reason: collision with root package name */
    public int f401309h;

    /* renamed from: i, reason: collision with root package name */
    public int f401310i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i33)) {
            return false;
        }
        i33 i33Var = (i33) fVar;
        return oy0.f.a(this.BaseRequest, i33Var.BaseRequest) && oy0.f.a(this.f401305d, i33Var.f401305d) && oy0.f.a(Double.valueOf(this.f401306e), Double.valueOf(i33Var.f401306e)) && oy0.f.a(Double.valueOf(this.f401307f), Double.valueOf(i33Var.f401307f)) && oy0.f.a(Long.valueOf(this.f401308g), Long.valueOf(i33Var.f401308g)) && oy0.f.a(Integer.valueOf(this.f401309h), Integer.valueOf(i33Var.f401309h)) && oy0.f.a(Integer.valueOf(this.f401310i), Integer.valueOf(i33Var.f401310i));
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
            String str = this.f401305d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.c(3, this.f401306e);
            aVar.c(4, this.f401307f);
            aVar.h(5, this.f401308g);
            aVar.e(6, this.f401309h);
            aVar.e(7, this.f401310i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f401305d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.c(3, this.f401306e) + gl5.a.c(4, this.f401307f) + gl5.a.h(5, this.f401308g) + gl5.a.e(6, this.f401309h) + gl5.a.e(7, this.f401310i);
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
        i33 i33Var = (i33) objArr[1];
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
                    i33Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                i33Var.f401305d = aVar3.k(iIntValue);
                return 0;
            case 3:
                i33Var.f401306e = aVar3.e(iIntValue);
                return 0;
            case 4:
                i33Var.f401307f = aVar3.e(iIntValue);
                return 0;
            case 5:
                i33Var.f401308g = aVar3.i(iIntValue);
                return 0;
            case 6:
                i33Var.f401309h = aVar3.g(iIntValue);
                return 0;
            case 7:
                i33Var.f401310i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
