package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class tv3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411085d;

    /* renamed from: e, reason: collision with root package name */
    public float f411086e;

    /* renamed from: f, reason: collision with root package name */
    public float f411087f;

    /* renamed from: g, reason: collision with root package name */
    public int f411088g;

    /* renamed from: h, reason: collision with root package name */
    public String f411089h;

    /* renamed from: i, reason: collision with root package name */
    public String f411090i;

    /* renamed from: m, reason: collision with root package name */
    public int f411091m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f411092n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f411093o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tv3)) {
            return false;
        }
        tv3 tv3Var = (tv3) fVar;
        return oy0.f.a(this.BaseRequest, tv3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f411085d), Integer.valueOf(tv3Var.f411085d)) && oy0.f.a(Float.valueOf(this.f411086e), Float.valueOf(tv3Var.f411086e)) && oy0.f.a(Float.valueOf(this.f411087f), Float.valueOf(tv3Var.f411087f)) && oy0.f.a(Integer.valueOf(this.f411088g), Integer.valueOf(tv3Var.f411088g)) && oy0.f.a(this.f411089h, tv3Var.f411089h) && oy0.f.a(this.f411090i, tv3Var.f411090i) && oy0.f.a(Integer.valueOf(this.f411091m), Integer.valueOf(tv3Var.f411091m)) && oy0.f.a(this.f411092n, tv3Var.f411092n) && oy0.f.a(this.f411093o, tv3Var.f411093o);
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
            aVar.e(2, this.f411085d);
            aVar.d(3, this.f411086e);
            aVar.d(4, this.f411087f);
            aVar.e(5, this.f411088g);
            String str = this.f411089h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f411090i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f411091m);
            nh5 nh5Var = this.f411092n;
            if (nh5Var != null) {
                aVar.i(9, nh5Var.computeSize());
                this.f411092n.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f411093o;
            if (nh5Var2 != null) {
                aVar.i(10, nh5Var2.computeSize());
                this.f411093o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411085d) + gl5.a.d(3, this.f411086e) + gl5.a.d(4, this.f411087f) + gl5.a.e(5, this.f411088g);
            String str3 = this.f411089h;
            if (str3 != null) {
                i17 += gl5.a.j(6, str3);
            }
            String str4 = this.f411090i;
            if (str4 != null) {
                i17 += gl5.a.j(7, str4);
            }
            int iE = i17 + gl5.a.e(8, this.f411091m);
            nh5 nh5Var3 = this.f411092n;
            if (nh5Var3 != null) {
                iE += gl5.a.i(9, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f411093o;
            return nh5Var4 != null ? iE + gl5.a.i(10, nh5Var4.computeSize()) : iE;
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
        tv3 tv3Var = (tv3) objArr[1];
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
                    tv3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                tv3Var.f411085d = aVar3.g(iIntValue);
                return 0;
            case 3:
                tv3Var.f411086e = aVar3.f(iIntValue);
                return 0;
            case 4:
                tv3Var.f411087f = aVar3.f(iIntValue);
                return 0;
            case 5:
                tv3Var.f411088g = aVar3.g(iIntValue);
                return 0;
            case 6:
                tv3Var.f411089h = aVar3.k(iIntValue);
                return 0;
            case 7:
                tv3Var.f411090i = aVar3.k(iIntValue);
                return 0;
            case 8:
                tv3Var.f411091m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    tv3Var.f411092n = nh5Var5;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    tv3Var.f411093o = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
