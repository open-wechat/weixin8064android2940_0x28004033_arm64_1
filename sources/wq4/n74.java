package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n74 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f405454d;

    /* renamed from: e, reason: collision with root package name */
    public String f405455e;

    /* renamed from: f, reason: collision with root package name */
    public int f405456f;

    /* renamed from: g, reason: collision with root package name */
    public int f405457g;

    /* renamed from: h, reason: collision with root package name */
    public long f405458h;

    /* renamed from: i, reason: collision with root package name */
    public long f405459i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n74)) {
            return false;
        }
        n74 n74Var = (n74) fVar;
        return oy0.f.a(this.BaseRequest, n74Var.BaseRequest) && oy0.f.a(this.f405454d, n74Var.f405454d) && oy0.f.a(this.f405455e, n74Var.f405455e) && oy0.f.a(Integer.valueOf(this.f405456f), Integer.valueOf(n74Var.f405456f)) && oy0.f.a(Integer.valueOf(this.f405457g), Integer.valueOf(n74Var.f405457g)) && oy0.f.a(Long.valueOf(this.f405458h), Long.valueOf(n74Var.f405458h)) && oy0.f.a(Long.valueOf(this.f405459i), Long.valueOf(n74Var.f405459i));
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
            rq0 rq0Var = this.f405454d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f405454d.writeFields(aVar);
            }
            String str = this.f405455e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405456f);
            aVar.e(5, this.f405457g);
            aVar.h(6, this.f405458h);
            aVar.h(7, this.f405459i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f405454d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str2 = this.f405455e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f405456f) + gl5.a.e(5, this.f405457g) + gl5.a.h(6, this.f405458h) + gl5.a.h(7, this.f405459i);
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
        n74 n74Var = (n74) objArr[1];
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
                    n74Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    n74Var.f405454d = rq0Var3;
                }
                return 0;
            case 3:
                n74Var.f405455e = aVar3.k(iIntValue);
                return 0;
            case 4:
                n74Var.f405456f = aVar3.g(iIntValue);
                return 0;
            case 5:
                n74Var.f405457g = aVar3.g(iIntValue);
                return 0;
            case 6:
                n74Var.f405458h = aVar3.i(iIntValue);
                return 0;
            case 7:
                n74Var.f405459i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
