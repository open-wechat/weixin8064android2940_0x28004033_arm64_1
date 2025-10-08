package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ta0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410598d;

    /* renamed from: e, reason: collision with root package name */
    public qa0 f410599e;

    /* renamed from: f, reason: collision with root package name */
    public qa0 f410600f;

    /* renamed from: g, reason: collision with root package name */
    public int f410601g;

    /* renamed from: h, reason: collision with root package name */
    public int f410602h;

    /* renamed from: i, reason: collision with root package name */
    public int f410603i;

    /* renamed from: m, reason: collision with root package name */
    public int f410604m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ta0)) {
            return false;
        }
        ta0 ta0Var = (ta0) fVar;
        return oy0.f.a(Integer.valueOf(this.f410598d), Integer.valueOf(ta0Var.f410598d)) && oy0.f.a(this.f410599e, ta0Var.f410599e) && oy0.f.a(this.f410600f, ta0Var.f410600f) && oy0.f.a(Integer.valueOf(this.f410601g), Integer.valueOf(ta0Var.f410601g)) && oy0.f.a(Integer.valueOf(this.f410602h), Integer.valueOf(ta0Var.f410602h)) && oy0.f.a(Integer.valueOf(this.f410603i), Integer.valueOf(ta0Var.f410603i)) && oy0.f.a(Integer.valueOf(this.f410604m), Integer.valueOf(ta0Var.f410604m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410598d);
            qa0 qa0Var = this.f410599e;
            if (qa0Var != null) {
                aVar.i(2, qa0Var.computeSize());
                this.f410599e.writeFields(aVar);
            }
            qa0 qa0Var2 = this.f410600f;
            if (qa0Var2 != null) {
                aVar.i(3, qa0Var2.computeSize());
                this.f410600f.writeFields(aVar);
            }
            aVar.e(4, this.f410601g);
            aVar.e(5, this.f410602h);
            aVar.e(6, this.f410603i);
            aVar.e(7, this.f410604m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410598d) + 0;
            qa0 qa0Var3 = this.f410599e;
            if (qa0Var3 != null) {
                iE += gl5.a.i(2, qa0Var3.computeSize());
            }
            qa0 qa0Var4 = this.f410600f;
            if (qa0Var4 != null) {
                iE += gl5.a.i(3, qa0Var4.computeSize());
            }
            return iE + gl5.a.e(4, this.f410601g) + gl5.a.e(5, this.f410602h) + gl5.a.e(6, this.f410603i) + gl5.a.e(7, this.f410604m);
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
        ta0 ta0Var = (ta0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ta0Var.f410598d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qa0 qa0Var5 = new qa0();
                    if (bArr != null && bArr.length > 0) {
                        qa0Var5.parseFrom(bArr);
                    }
                    ta0Var.f410599e = qa0Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    qa0 qa0Var6 = new qa0();
                    if (bArr2 != null && bArr2.length > 0) {
                        qa0Var6.parseFrom(bArr2);
                    }
                    ta0Var.f410600f = qa0Var6;
                }
                return 0;
            case 4:
                ta0Var.f410601g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ta0Var.f410602h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ta0Var.f410603i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ta0Var.f410604m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
