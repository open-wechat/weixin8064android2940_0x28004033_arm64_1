package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yy5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f415645d;

    /* renamed from: e, reason: collision with root package name */
    public String f415646e;

    /* renamed from: f, reason: collision with root package name */
    public long f415647f;

    /* renamed from: g, reason: collision with root package name */
    public int f415648g;

    /* renamed from: h, reason: collision with root package name */
    public long f415649h;

    /* renamed from: i, reason: collision with root package name */
    public int f415650i;

    /* renamed from: m, reason: collision with root package name */
    public int f415651m;

    /* renamed from: n, reason: collision with root package name */
    public int f415652n;

    /* renamed from: o, reason: collision with root package name */
    public int f415653o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yy5)) {
            return false;
        }
        yy5 yy5Var = (yy5) fVar;
        return oy0.f.a(this.BaseRequest, yy5Var.BaseRequest) && oy0.f.a(this.f415645d, yy5Var.f415645d) && oy0.f.a(this.f415646e, yy5Var.f415646e) && oy0.f.a(Long.valueOf(this.f415647f), Long.valueOf(yy5Var.f415647f)) && oy0.f.a(Integer.valueOf(this.f415648g), Integer.valueOf(yy5Var.f415648g)) && oy0.f.a(Long.valueOf(this.f415649h), Long.valueOf(yy5Var.f415649h)) && oy0.f.a(Integer.valueOf(this.f415650i), Integer.valueOf(yy5Var.f415650i)) && oy0.f.a(Integer.valueOf(this.f415651m), Integer.valueOf(yy5Var.f415651m)) && oy0.f.a(Integer.valueOf(this.f415652n), Integer.valueOf(yy5Var.f415652n)) && oy0.f.a(Integer.valueOf(this.f415653o), Integer.valueOf(yy5Var.f415653o));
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
            String str = this.f415645d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415646e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f415647f);
            aVar.e(5, this.f415648g);
            aVar.h(6, this.f415649h);
            aVar.e(7, this.f415650i);
            aVar.e(8, this.f415651m);
            aVar.e(9, this.f415652n);
            aVar.e(10, this.f415653o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f415645d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f415646e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.h(4, this.f415647f) + gl5.a.e(5, this.f415648g) + gl5.a.h(6, this.f415649h) + gl5.a.e(7, this.f415650i) + gl5.a.e(8, this.f415651m) + gl5.a.e(9, this.f415652n) + gl5.a.e(10, this.f415653o);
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
        yy5 yy5Var = (yy5) objArr[1];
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
                    yy5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                yy5Var.f415645d = aVar3.k(iIntValue);
                return 0;
            case 3:
                yy5Var.f415646e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yy5Var.f415647f = aVar3.i(iIntValue);
                return 0;
            case 5:
                yy5Var.f415648g = aVar3.g(iIntValue);
                return 0;
            case 6:
                yy5Var.f415649h = aVar3.i(iIntValue);
                return 0;
            case 7:
                yy5Var.f415650i = aVar3.g(iIntValue);
                return 0;
            case 8:
                yy5Var.f415651m = aVar3.g(iIntValue);
                return 0;
            case 9:
                yy5Var.f415652n = aVar3.g(iIntValue);
                return 0;
            case 10:
                yy5Var.f415653o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
