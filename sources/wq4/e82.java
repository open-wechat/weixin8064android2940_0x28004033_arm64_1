package wq4;

import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e82 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f398009d;

    /* renamed from: e, reason: collision with root package name */
    public FinderObjectDesc f398010e;

    /* renamed from: f, reason: collision with root package name */
    public String f398011f;

    /* renamed from: g, reason: collision with root package name */
    public String f398012g;

    /* renamed from: h, reason: collision with root package name */
    public long f398013h;

    /* renamed from: i, reason: collision with root package name */
    public float f398014i;

    /* renamed from: m, reason: collision with root package name */
    public float f398015m;

    /* renamed from: n, reason: collision with root package name */
    public float f398016n;

    /* renamed from: o, reason: collision with root package name */
    public float f398017o;

    /* renamed from: p, reason: collision with root package name */
    public int f398018p;

    /* renamed from: q, reason: collision with root package name */
    public String f398019q;

    /* renamed from: r, reason: collision with root package name */
    public long f398020r;

    /* renamed from: s, reason: collision with root package name */
    public int f398021s;

    /* renamed from: t, reason: collision with root package name */
    public long f398022t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e82)) {
            return false;
        }
        e82 e82Var = (e82) fVar;
        return oy0.f.a(this.BaseRequest, e82Var.BaseRequest) && oy0.f.a(this.f398009d, e82Var.f398009d) && oy0.f.a(this.f398010e, e82Var.f398010e) && oy0.f.a(this.f398011f, e82Var.f398011f) && oy0.f.a(this.f398012g, e82Var.f398012g) && oy0.f.a(Long.valueOf(this.f398013h), Long.valueOf(e82Var.f398013h)) && oy0.f.a(Float.valueOf(this.f398014i), Float.valueOf(e82Var.f398014i)) && oy0.f.a(Float.valueOf(this.f398015m), Float.valueOf(e82Var.f398015m)) && oy0.f.a(Float.valueOf(this.f398016n), Float.valueOf(e82Var.f398016n)) && oy0.f.a(Float.valueOf(this.f398017o), Float.valueOf(e82Var.f398017o)) && oy0.f.a(Integer.valueOf(this.f398018p), Integer.valueOf(e82Var.f398018p)) && oy0.f.a(this.f398019q, e82Var.f398019q) && oy0.f.a(Long.valueOf(this.f398020r), Long.valueOf(e82Var.f398020r)) && oy0.f.a(Integer.valueOf(this.f398021s), Integer.valueOf(e82Var.f398021s)) && oy0.f.a(Long.valueOf(this.f398022t), Long.valueOf(e82Var.f398022t));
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
            rq0 rq0Var = this.f398009d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f398009d.writeFields(aVar);
            }
            FinderObjectDesc finderObjectDesc = this.f398010e;
            if (finderObjectDesc != null) {
                aVar.i(3, finderObjectDesc.computeSize());
                this.f398010e.writeFields(aVar);
            }
            String str = this.f398011f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f398012g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f398013h);
            aVar.d(7, this.f398014i);
            aVar.d(8, this.f398015m);
            aVar.d(9, this.f398016n);
            aVar.d(10, this.f398017o);
            aVar.e(11, this.f398018p);
            String str3 = this.f398019q;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            aVar.h(13, this.f398020r);
            aVar.e(14, this.f398021s);
            aVar.h(15, this.f398022t);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f398009d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            FinderObjectDesc finderObjectDesc2 = this.f398010e;
            if (finderObjectDesc2 != null) {
                i17 += gl5.a.i(3, finderObjectDesc2.computeSize());
            }
            String str4 = this.f398011f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f398012g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iH = i17 + gl5.a.h(6, this.f398013h) + gl5.a.d(7, this.f398014i) + gl5.a.d(8, this.f398015m) + gl5.a.d(9, this.f398016n) + gl5.a.d(10, this.f398017o) + gl5.a.e(11, this.f398018p);
            String str6 = this.f398019q;
            if (str6 != null) {
                iH += gl5.a.j(12, str6);
            }
            return iH + gl5.a.h(13, this.f398020r) + gl5.a.e(14, this.f398021s) + gl5.a.h(15, this.f398022t);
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
        e82 e82Var = (e82) objArr[1];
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
                    e82Var.BaseRequest = jdVar3;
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
                    e82Var.f398009d = rq0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    FinderObjectDesc finderObjectDesc3 = new FinderObjectDesc();
                    if (bArr3 != null && bArr3.length > 0) {
                        finderObjectDesc3.parseFrom(bArr3);
                    }
                    e82Var.f398010e = finderObjectDesc3;
                }
                return 0;
            case 4:
                e82Var.f398011f = aVar3.k(iIntValue);
                return 0;
            case 5:
                e82Var.f398012g = aVar3.k(iIntValue);
                return 0;
            case 6:
                e82Var.f398013h = aVar3.i(iIntValue);
                return 0;
            case 7:
                e82Var.f398014i = aVar3.f(iIntValue);
                return 0;
            case 8:
                e82Var.f398015m = aVar3.f(iIntValue);
                return 0;
            case 9:
                e82Var.f398016n = aVar3.f(iIntValue);
                return 0;
            case 10:
                e82Var.f398017o = aVar3.f(iIntValue);
                return 0;
            case 11:
                e82Var.f398018p = aVar3.g(iIntValue);
                return 0;
            case 12:
                e82Var.f398019q = aVar3.k(iIntValue);
                return 0;
            case 13:
                e82Var.f398020r = aVar3.i(iIntValue);
                return 0;
            case 14:
                e82Var.f398021s = aVar3.g(iIntValue);
                return 0;
            case 15:
                e82Var.f398022t = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
