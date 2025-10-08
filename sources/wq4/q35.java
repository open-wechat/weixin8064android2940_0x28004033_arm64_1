package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class q35 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407978d;

    /* renamed from: e, reason: collision with root package name */
    public long f407979e;

    /* renamed from: f, reason: collision with root package name */
    public long f407980f;

    /* renamed from: g, reason: collision with root package name */
    public long f407981g;

    /* renamed from: h, reason: collision with root package name */
    public int f407982h;

    /* renamed from: i, reason: collision with root package name */
    public int f407983i;

    /* renamed from: m, reason: collision with root package name */
    public int f407984m;

    /* renamed from: n, reason: collision with root package name */
    public long f407985n;

    /* renamed from: o, reason: collision with root package name */
    public long f407986o;

    /* renamed from: p, reason: collision with root package name */
    public int f407987p;

    /* renamed from: q, reason: collision with root package name */
    public String f407988q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q35)) {
            return false;
        }
        q35 q35Var = (q35) fVar;
        return oy0.f.a(this.BaseRequest, q35Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407978d), Integer.valueOf(q35Var.f407978d)) && oy0.f.a(Long.valueOf(this.f407979e), Long.valueOf(q35Var.f407979e)) && oy0.f.a(Long.valueOf(this.f407980f), Long.valueOf(q35Var.f407980f)) && oy0.f.a(Long.valueOf(this.f407981g), Long.valueOf(q35Var.f407981g)) && oy0.f.a(Integer.valueOf(this.f407982h), Integer.valueOf(q35Var.f407982h)) && oy0.f.a(Integer.valueOf(this.f407983i), Integer.valueOf(q35Var.f407983i)) && oy0.f.a(Integer.valueOf(this.f407984m), Integer.valueOf(q35Var.f407984m)) && oy0.f.a(Long.valueOf(this.f407985n), Long.valueOf(q35Var.f407985n)) && oy0.f.a(Long.valueOf(this.f407986o), Long.valueOf(q35Var.f407986o)) && oy0.f.a(Integer.valueOf(this.f407987p), Integer.valueOf(q35Var.f407987p)) && oy0.f.a(this.f407988q, q35Var.f407988q);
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
            aVar.e(2, this.f407978d);
            aVar.h(3, this.f407979e);
            aVar.h(4, this.f407980f);
            aVar.h(5, this.f407981g);
            aVar.e(6, this.f407982h);
            aVar.e(7, this.f407983i);
            aVar.e(8, this.f407984m);
            aVar.h(9, this.f407985n);
            aVar.h(10, this.f407986o);
            aVar.e(11, this.f407987p);
            String str = this.f407988q;
            if (str != null) {
                aVar.j(12, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407978d) + gl5.a.h(3, this.f407979e) + gl5.a.h(4, this.f407980f) + gl5.a.h(5, this.f407981g) + gl5.a.e(6, this.f407982h) + gl5.a.e(7, this.f407983i) + gl5.a.e(8, this.f407984m) + gl5.a.h(9, this.f407985n) + gl5.a.h(10, this.f407986o) + gl5.a.e(11, this.f407987p);
            String str2 = this.f407988q;
            return str2 != null ? i17 + gl5.a.j(12, str2) : i17;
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
        q35 q35Var = (q35) objArr[1];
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
                    q35Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                q35Var.f407978d = aVar3.g(iIntValue);
                return 0;
            case 3:
                q35Var.f407979e = aVar3.i(iIntValue);
                return 0;
            case 4:
                q35Var.f407980f = aVar3.i(iIntValue);
                return 0;
            case 5:
                q35Var.f407981g = aVar3.i(iIntValue);
                return 0;
            case 6:
                q35Var.f407982h = aVar3.g(iIntValue);
                return 0;
            case 7:
                q35Var.f407983i = aVar3.g(iIntValue);
                return 0;
            case 8:
                q35Var.f407984m = aVar3.g(iIntValue);
                return 0;
            case 9:
                q35Var.f407985n = aVar3.i(iIntValue);
                return 0;
            case 10:
                q35Var.f407986o = aVar3.i(iIntValue);
                return 0;
            case 11:
                q35Var.f407987p = aVar3.g(iIntValue);
                return 0;
            case 12:
                q35Var.f407988q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
