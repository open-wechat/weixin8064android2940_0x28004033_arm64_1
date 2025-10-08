package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class u55 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public cd f411352d;

    /* renamed from: e, reason: collision with root package name */
    public int f411353e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411354f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411355g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411356h;

    /* renamed from: i, reason: collision with root package name */
    public int f411357i;

    /* renamed from: m, reason: collision with root package name */
    public int f411358m;

    /* renamed from: n, reason: collision with root package name */
    public int f411359n;

    /* renamed from: o, reason: collision with root package name */
    public long f411360o;

    /* renamed from: p, reason: collision with root package name */
    public v55 f411361p;

    /* renamed from: q, reason: collision with root package name */
    public rt6 f411362q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f411363r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u55)) {
            return false;
        }
        u55 u55Var = (u55) fVar;
        return oy0.f.a(this.BaseRequest, u55Var.BaseRequest) && oy0.f.a(this.f411352d, u55Var.f411352d) && oy0.f.a(Integer.valueOf(this.f411353e), Integer.valueOf(u55Var.f411353e)) && oy0.f.a(this.f411354f, u55Var.f411354f) && oy0.f.a(this.f411355g, u55Var.f411355g) && oy0.f.a(this.f411356h, u55Var.f411356h) && oy0.f.a(Integer.valueOf(this.f411357i), Integer.valueOf(u55Var.f411357i)) && oy0.f.a(Integer.valueOf(this.f411358m), Integer.valueOf(u55Var.f411358m)) && oy0.f.a(Integer.valueOf(this.f411359n), Integer.valueOf(u55Var.f411359n)) && oy0.f.a(Long.valueOf(this.f411360o), Long.valueOf(u55Var.f411360o)) && oy0.f.a(this.f411361p, u55Var.f411361p) && oy0.f.a(this.f411362q, u55Var.f411362q) && oy0.f.a(this.f411363r, u55Var.f411363r);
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
            cd cdVar = this.f411352d;
            if (cdVar != null) {
                aVar.i(2, cdVar.computeSize());
                this.f411352d.writeFields(aVar);
            }
            aVar.e(3, this.f411353e);
            com.tencent.mm.protobuf.g gVar = this.f411354f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f411355g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f411356h;
            if (gVar3 != null) {
                aVar.b(6, gVar3);
            }
            aVar.e(7, this.f411357i);
            aVar.e(8, this.f411358m);
            aVar.e(9, this.f411359n);
            aVar.h(10, this.f411360o);
            v55 v55Var = this.f411361p;
            if (v55Var != null) {
                aVar.i(11, v55Var.computeSize());
                this.f411361p.writeFields(aVar);
            }
            rt6 rt6Var = this.f411362q;
            if (rt6Var != null) {
                aVar.i(12, rt6Var.computeSize());
                this.f411362q.writeFields(aVar);
            }
            aVar.g(13, 2, this.f411363r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            cd cdVar2 = this.f411352d;
            if (cdVar2 != null) {
                i17 += gl5.a.i(2, cdVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f411353e);
            com.tencent.mm.protobuf.g gVar4 = this.f411354f;
            if (gVar4 != null) {
                iE += gl5.a.b(4, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f411355g;
            if (gVar5 != null) {
                iE += gl5.a.b(5, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f411356h;
            if (gVar6 != null) {
                iE += gl5.a.b(6, gVar6);
            }
            int iE2 = iE + gl5.a.e(7, this.f411357i) + gl5.a.e(8, this.f411358m) + gl5.a.e(9, this.f411359n) + gl5.a.h(10, this.f411360o);
            v55 v55Var2 = this.f411361p;
            if (v55Var2 != null) {
                iE2 += gl5.a.i(11, v55Var2.computeSize());
            }
            rt6 rt6Var2 = this.f411362q;
            if (rt6Var2 != null) {
                iE2 += gl5.a.i(12, rt6Var2.computeSize());
            }
            return iE2 + gl5.a.g(13, 2, this.f411363r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411363r.clear();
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
        u55 u55Var = (u55) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    u55Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    cd cdVar3 = new cd();
                    if (bArr3 != null && bArr3.length > 0) {
                        cdVar3.parseFrom(bArr3);
                    }
                    u55Var.f411352d = cdVar3;
                }
                return 0;
            case 3:
                u55Var.f411353e = aVar3.g(iIntValue);
                return 0;
            case 4:
                u55Var.f411354f = aVar3.d(iIntValue);
                return 0;
            case 5:
                u55Var.f411355g = aVar3.d(iIntValue);
                return 0;
            case 6:
                u55Var.f411356h = aVar3.d(iIntValue);
                return 0;
            case 7:
                u55Var.f411357i = aVar3.g(iIntValue);
                return 0;
            case 8:
                u55Var.f411358m = aVar3.g(iIntValue);
                return 0;
            case 9:
                u55Var.f411359n = aVar3.g(iIntValue);
                return 0;
            case 10:
                u55Var.f411360o = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    v55 v55Var3 = new v55();
                    if (bArr4 != null && bArr4.length > 0) {
                        v55Var3.parseFrom(bArr4);
                    }
                    u55Var.f411361p = v55Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    rt6 rt6Var3 = new rt6();
                    if (bArr5 != null && bArr5.length > 0) {
                        rt6Var3.parseFrom(bArr5);
                    }
                    u55Var.f411362q = rt6Var3;
                }
                return 0;
            case 13:
                u55Var.f411363r.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            default:
                return -1;
        }
    }
}
