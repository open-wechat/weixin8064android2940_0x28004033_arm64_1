package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class ep6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398369d;

    /* renamed from: e, reason: collision with root package name */
    public int f398370e;

    /* renamed from: f, reason: collision with root package name */
    public long f398371f;

    /* renamed from: g, reason: collision with root package name */
    public String f398372g;

    /* renamed from: h, reason: collision with root package name */
    public pq6 f398373h;

    /* renamed from: i, reason: collision with root package name */
    public int f398374i;

    /* renamed from: m, reason: collision with root package name */
    public long f398375m;

    /* renamed from: n, reason: collision with root package name */
    public int f398376n;

    /* renamed from: o, reason: collision with root package name */
    public int f398377o;

    /* renamed from: p, reason: collision with root package name */
    public int f398378p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ep6)) {
            return false;
        }
        ep6 ep6Var = (ep6) fVar;
        return oy0.f.a(this.BaseRequest, ep6Var.BaseRequest) && oy0.f.a(this.f398369d, ep6Var.f398369d) && oy0.f.a(Integer.valueOf(this.f398370e), Integer.valueOf(ep6Var.f398370e)) && oy0.f.a(Long.valueOf(this.f398371f), Long.valueOf(ep6Var.f398371f)) && oy0.f.a(this.f398372g, ep6Var.f398372g) && oy0.f.a(this.f398373h, ep6Var.f398373h) && oy0.f.a(Integer.valueOf(this.f398374i), Integer.valueOf(ep6Var.f398374i)) && oy0.f.a(Long.valueOf(this.f398375m), Long.valueOf(ep6Var.f398375m)) && oy0.f.a(Integer.valueOf(this.f398376n), Integer.valueOf(ep6Var.f398376n)) && oy0.f.a(Integer.valueOf(this.f398377o), Integer.valueOf(ep6Var.f398377o)) && oy0.f.a(Integer.valueOf(this.f398378p), Integer.valueOf(ep6Var.f398378p));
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
            String str = this.f398369d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398370e);
            aVar.h(4, this.f398371f);
            String str2 = this.f398372g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            pq6 pq6Var = this.f398373h;
            if (pq6Var != null) {
                aVar.i(8, pq6Var.computeSize());
                this.f398373h.writeFields(aVar);
            }
            aVar.e(9, this.f398374i);
            aVar.h(10, this.f398375m);
            aVar.e(11, this.f398376n);
            aVar.e(12, this.f398377o);
            aVar.e(13, this.f398378p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f398369d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f398370e) + gl5.a.h(4, this.f398371f);
            String str4 = this.f398372g;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            pq6 pq6Var2 = this.f398373h;
            if (pq6Var2 != null) {
                iE += gl5.a.i(8, pq6Var2.computeSize());
            }
            return iE + gl5.a.e(9, this.f398374i) + gl5.a.h(10, this.f398375m) + gl5.a.e(11, this.f398376n) + gl5.a.e(12, this.f398377o) + gl5.a.e(13, this.f398378p);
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
        ep6 ep6Var = (ep6) objArr[1];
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
                    ep6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ep6Var.f398369d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ep6Var.f398370e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ep6Var.f398371f = aVar3.i(iIntValue);
                return 0;
            case 5:
            case 7:
            default:
                return -1;
            case 6:
                ep6Var.f398372g = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    pq6 pq6Var3 = new pq6();
                    if (bArr2 != null && bArr2.length > 0) {
                        pq6Var3.parseFrom(bArr2);
                    }
                    ep6Var.f398373h = pq6Var3;
                }
                return 0;
            case 9:
                ep6Var.f398374i = aVar3.g(iIntValue);
                return 0;
            case 10:
                ep6Var.f398375m = aVar3.i(iIntValue);
                return 0;
            case 11:
                ep6Var.f398376n = aVar3.g(iIntValue);
                return 0;
            case 12:
                ep6Var.f398377o = aVar3.g(iIntValue);
                return 0;
            case 13:
                ep6Var.f398378p = aVar3.g(iIntValue);
                return 0;
        }
    }
}
