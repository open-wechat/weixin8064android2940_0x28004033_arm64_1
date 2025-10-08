package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xj extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414369d;

    /* renamed from: e, reason: collision with root package name */
    public int f414370e;

    /* renamed from: f, reason: collision with root package name */
    public String f414371f;

    /* renamed from: g, reason: collision with root package name */
    public String f414372g;

    /* renamed from: h, reason: collision with root package name */
    public String f414373h;

    /* renamed from: i, reason: collision with root package name */
    public int f414374i;

    /* renamed from: m, reason: collision with root package name */
    public int f414375m;

    /* renamed from: n, reason: collision with root package name */
    public int f414376n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f414377o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public long f414378p;

    /* renamed from: q, reason: collision with root package name */
    public int f414379q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xj)) {
            return false;
        }
        xj xjVar = (xj) fVar;
        return oy0.f.a(this.BaseRequest, xjVar.BaseRequest) && oy0.f.a(this.f414369d, xjVar.f414369d) && oy0.f.a(Integer.valueOf(this.f414370e), Integer.valueOf(xjVar.f414370e)) && oy0.f.a(this.f414371f, xjVar.f414371f) && oy0.f.a(this.f414372g, xjVar.f414372g) && oy0.f.a(this.f414373h, xjVar.f414373h) && oy0.f.a(Integer.valueOf(this.f414374i), Integer.valueOf(xjVar.f414374i)) && oy0.f.a(Integer.valueOf(this.f414375m), Integer.valueOf(xjVar.f414375m)) && oy0.f.a(Integer.valueOf(this.f414376n), Integer.valueOf(xjVar.f414376n)) && oy0.f.a(this.f414377o, xjVar.f414377o) && oy0.f.a(Long.valueOf(this.f414378p), Long.valueOf(xjVar.f414378p)) && oy0.f.a(Integer.valueOf(this.f414379q), Integer.valueOf(xjVar.f414379q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414377o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f414369d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f414370e);
            String str = this.f414371f;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f414372g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f414373h;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f414374i);
            aVar.e(9, this.f414375m);
            aVar.e(10, this.f414376n);
            aVar.g(17, 8, linkedList);
            aVar.h(18, this.f414378p);
            aVar.e(22, this.f414379q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f414369d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(3, this.f414370e);
            String str4 = this.f414371f;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            String str5 = this.f414372g;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            String str6 = this.f414373h;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            return iE + gl5.a.e(8, this.f414374i) + gl5.a.e(9, this.f414375m) + gl5.a.e(10, this.f414376n) + gl5.a.g(17, 8, linkedList) + gl5.a.h(18, this.f414378p) + gl5.a.e(22, this.f414379q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        xj xjVar = (xj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                xjVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            xjVar.f414369d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xjVar.f414370e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 17) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                kh khVar = new kh();
                if (bArr3 != null && bArr3.length > 0) {
                    khVar.parseFrom(bArr3);
                }
                xjVar.f414377o.add(khVar);
            }
            return 0;
        }
        if (iIntValue == 18) {
            xjVar.f414378p = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 22) {
            xjVar.f414379q = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 5:
                xjVar.f414371f = aVar3.k(iIntValue);
                return 0;
            case 6:
                xjVar.f414372g = aVar3.k(iIntValue);
                return 0;
            case 7:
                xjVar.f414373h = aVar3.k(iIntValue);
                return 0;
            case 8:
                xjVar.f414374i = aVar3.g(iIntValue);
                return 0;
            case 9:
                xjVar.f414375m = aVar3.g(iIntValue);
                return 0;
            case 10:
                xjVar.f414376n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
