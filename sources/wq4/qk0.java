package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qk0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408345d;

    /* renamed from: e, reason: collision with root package name */
    public String f408346e;

    /* renamed from: f, reason: collision with root package name */
    public float f408347f;

    /* renamed from: g, reason: collision with root package name */
    public float f408348g;

    /* renamed from: h, reason: collision with root package name */
    public int f408349h;

    /* renamed from: i, reason: collision with root package name */
    public String f408350i;

    /* renamed from: m, reason: collision with root package name */
    public String f408351m;

    /* renamed from: n, reason: collision with root package name */
    public int f408352n;

    /* renamed from: o, reason: collision with root package name */
    public String f408353o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk0)) {
            return false;
        }
        qk0 qk0Var = (qk0) fVar;
        return oy0.f.a(this.BaseRequest, qk0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408345d), Integer.valueOf(qk0Var.f408345d)) && oy0.f.a(this.f408346e, qk0Var.f408346e) && oy0.f.a(Float.valueOf(this.f408347f), Float.valueOf(qk0Var.f408347f)) && oy0.f.a(Float.valueOf(this.f408348g), Float.valueOf(qk0Var.f408348g)) && oy0.f.a(Integer.valueOf(this.f408349h), Integer.valueOf(qk0Var.f408349h)) && oy0.f.a(this.f408350i, qk0Var.f408350i) && oy0.f.a(this.f408351m, qk0Var.f408351m) && oy0.f.a(Integer.valueOf(this.f408352n), Integer.valueOf(qk0Var.f408352n)) && oy0.f.a(this.f408353o, qk0Var.f408353o);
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
            aVar.e(2, this.f408345d);
            String str = this.f408346e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.d(4, this.f408347f);
            aVar.d(5, this.f408348g);
            aVar.e(6, this.f408349h);
            String str2 = this.f408350i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f408351m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f408352n);
            String str4 = this.f408353o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408345d);
            String str5 = this.f408346e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iD = i17 + gl5.a.d(4, this.f408347f) + gl5.a.d(5, this.f408348g) + gl5.a.e(6, this.f408349h);
            String str6 = this.f408350i;
            if (str6 != null) {
                iD += gl5.a.j(7, str6);
            }
            String str7 = this.f408351m;
            if (str7 != null) {
                iD += gl5.a.j(8, str7);
            }
            int iE = iD + gl5.a.e(9, this.f408352n);
            String str8 = this.f408353o;
            return str8 != null ? iE + gl5.a.j(10, str8) : iE;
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
        qk0 qk0Var = (qk0) objArr[1];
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
                    qk0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qk0Var.f408345d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qk0Var.f408346e = aVar3.k(iIntValue);
                return 0;
            case 4:
                qk0Var.f408347f = aVar3.f(iIntValue);
                return 0;
            case 5:
                qk0Var.f408348g = aVar3.f(iIntValue);
                return 0;
            case 6:
                qk0Var.f408349h = aVar3.g(iIntValue);
                return 0;
            case 7:
                qk0Var.f408350i = aVar3.k(iIntValue);
                return 0;
            case 8:
                qk0Var.f408351m = aVar3.k(iIntValue);
                return 0;
            case 9:
                qk0Var.f408352n = aVar3.g(iIntValue);
                return 0;
            case 10:
                qk0Var.f408353o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
