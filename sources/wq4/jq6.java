package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class jq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402629d;

    /* renamed from: e, reason: collision with root package name */
    public int f402630e;

    /* renamed from: f, reason: collision with root package name */
    public long f402631f;

    /* renamed from: g, reason: collision with root package name */
    public pq6 f402632g;

    /* renamed from: h, reason: collision with root package name */
    public long f402633h;

    /* renamed from: i, reason: collision with root package name */
    public int f402634i;

    /* renamed from: m, reason: collision with root package name */
    public int f402635m;

    /* renamed from: n, reason: collision with root package name */
    public int f402636n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jq6)) {
            return false;
        }
        jq6 jq6Var = (jq6) fVar;
        return oy0.f.a(this.BaseRequest, jq6Var.BaseRequest) && oy0.f.a(this.f402629d, jq6Var.f402629d) && oy0.f.a(Integer.valueOf(this.f402630e), Integer.valueOf(jq6Var.f402630e)) && oy0.f.a(Long.valueOf(this.f402631f), Long.valueOf(jq6Var.f402631f)) && oy0.f.a(this.f402632g, jq6Var.f402632g) && oy0.f.a(Long.valueOf(this.f402633h), Long.valueOf(jq6Var.f402633h)) && oy0.f.a(Integer.valueOf(this.f402634i), Integer.valueOf(jq6Var.f402634i)) && oy0.f.a(Integer.valueOf(this.f402635m), Integer.valueOf(jq6Var.f402635m)) && oy0.f.a(Integer.valueOf(this.f402636n), Integer.valueOf(jq6Var.f402636n));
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
            String str = this.f402629d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402630e);
            aVar.h(4, this.f402631f);
            pq6 pq6Var = this.f402632g;
            if (pq6Var != null) {
                aVar.i(5, pq6Var.computeSize());
                this.f402632g.writeFields(aVar);
            }
            aVar.h(6, this.f402633h);
            aVar.e(7, this.f402634i);
            aVar.e(8, this.f402635m);
            aVar.e(9, this.f402636n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f402629d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f402630e) + gl5.a.h(4, this.f402631f);
            pq6 pq6Var2 = this.f402632g;
            if (pq6Var2 != null) {
                iE += gl5.a.i(5, pq6Var2.computeSize());
            }
            return iE + gl5.a.h(6, this.f402633h) + gl5.a.e(7, this.f402634i) + gl5.a.e(8, this.f402635m) + gl5.a.e(9, this.f402636n);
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
        jq6 jq6Var = (jq6) objArr[1];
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
                    jq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jq6Var.f402629d = aVar3.k(iIntValue);
                return 0;
            case 3:
                jq6Var.f402630e = aVar3.g(iIntValue);
                return 0;
            case 4:
                jq6Var.f402631f = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    pq6 pq6Var3 = new pq6();
                    if (bArr2 != null && bArr2.length > 0) {
                        pq6Var3.parseFrom(bArr2);
                    }
                    jq6Var.f402632g = pq6Var3;
                }
                return 0;
            case 6:
                jq6Var.f402633h = aVar3.i(iIntValue);
                return 0;
            case 7:
                jq6Var.f402634i = aVar3.g(iIntValue);
                return 0;
            case 8:
                jq6Var.f402635m = aVar3.g(iIntValue);
                return 0;
            case 9:
                jq6Var.f402636n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
