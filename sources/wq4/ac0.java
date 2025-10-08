package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ac0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394618d;

    /* renamed from: e, reason: collision with root package name */
    public int f394619e;

    /* renamed from: f, reason: collision with root package name */
    public int f394620f;

    /* renamed from: g, reason: collision with root package name */
    public int f394621g;

    /* renamed from: h, reason: collision with root package name */
    public String f394622h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f394623i;

    /* renamed from: m, reason: collision with root package name */
    public int f394624m;

    /* renamed from: n, reason: collision with root package name */
    public int f394625n;

    /* renamed from: o, reason: collision with root package name */
    public long f394626o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac0)) {
            return false;
        }
        ac0 ac0Var = (ac0) fVar;
        return oy0.f.a(Integer.valueOf(this.f394618d), Integer.valueOf(ac0Var.f394618d)) && oy0.f.a(Integer.valueOf(this.f394619e), Integer.valueOf(ac0Var.f394619e)) && oy0.f.a(Integer.valueOf(this.f394620f), Integer.valueOf(ac0Var.f394620f)) && oy0.f.a(Integer.valueOf(this.f394621g), Integer.valueOf(ac0Var.f394621g)) && oy0.f.a(this.f394622h, ac0Var.f394622h) && oy0.f.a(this.f394623i, ac0Var.f394623i) && oy0.f.a(Integer.valueOf(this.f394624m), Integer.valueOf(ac0Var.f394624m)) && oy0.f.a(this.BaseResponse, ac0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394625n), Integer.valueOf(ac0Var.f394625n)) && oy0.f.a(Long.valueOf(this.f394626o), Long.valueOf(ac0Var.f394626o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394618d);
            aVar.e(2, this.f394619e);
            aVar.e(3, this.f394620f);
            aVar.e(5, this.f394621g);
            String str = this.f394622h;
            if (str != null) {
                aVar.j(6, str);
            }
            nh5 nh5Var = this.f394623i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f394623i.writeFields(aVar);
            }
            aVar.e(8, this.f394624m);
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(9, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(10, this.f394625n);
            aVar.h(11, this.f394626o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394618d) + 0 + gl5.a.e(2, this.f394619e) + gl5.a.e(3, this.f394620f) + gl5.a.e(5, this.f394621g);
            String str2 = this.f394622h;
            if (str2 != null) {
                iE += gl5.a.j(6, str2);
            }
            nh5 nh5Var2 = this.f394623i;
            if (nh5Var2 != null) {
                iE += gl5.a.i(7, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f394624m);
            kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null) {
                iE2 += gl5.a.i(9, kdVar2.computeSize());
            }
            return iE2 + gl5.a.e(10, this.f394625n) + gl5.a.h(11, this.f394626o);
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
        ac0 ac0Var = (ac0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ac0Var.f394618d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ac0Var.f394619e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ac0Var.f394620f = aVar3.g(iIntValue);
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                ac0Var.f394621g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ac0Var.f394622h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    ac0Var.f394623i = nh5Var3;
                }
                return 0;
            case 8:
                ac0Var.f394624m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ac0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 10:
                ac0Var.f394625n = aVar3.g(iIntValue);
                return 0;
            case 11:
                ac0Var.f394626o = aVar3.i(iIntValue);
                return 0;
        }
    }
}
