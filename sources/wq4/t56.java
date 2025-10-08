package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t56 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410515d;

    /* renamed from: e, reason: collision with root package name */
    public int f410516e;

    /* renamed from: f, reason: collision with root package name */
    public String f410517f;

    /* renamed from: g, reason: collision with root package name */
    public wa0 f410518g;

    /* renamed from: h, reason: collision with root package name */
    public wa0 f410519h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t56)) {
            return false;
        }
        t56 t56Var = (t56) fVar;
        return oy0.f.a(Integer.valueOf(this.f410515d), Integer.valueOf(t56Var.f410515d)) && oy0.f.a(Integer.valueOf(this.f410516e), Integer.valueOf(t56Var.f410516e)) && oy0.f.a(this.f410517f, t56Var.f410517f) && oy0.f.a(this.f410518g, t56Var.f410518g) && oy0.f.a(this.f410519h, t56Var.f410519h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410515d);
            aVar.e(2, this.f410516e);
            String str = this.f410517f;
            if (str != null) {
                aVar.j(3, str);
            }
            wa0 wa0Var = this.f410518g;
            if (wa0Var != null) {
                aVar.i(4, wa0Var.computeSize());
                this.f410518g.writeFields(aVar);
            }
            wa0 wa0Var2 = this.f410519h;
            if (wa0Var2 != null) {
                aVar.i(5, wa0Var2.computeSize());
                this.f410519h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410515d) + 0 + gl5.a.e(2, this.f410516e);
            String str2 = this.f410517f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            wa0 wa0Var3 = this.f410518g;
            if (wa0Var3 != null) {
                iE += gl5.a.i(4, wa0Var3.computeSize());
            }
            wa0 wa0Var4 = this.f410519h;
            return wa0Var4 != null ? iE + gl5.a.i(5, wa0Var4.computeSize()) : iE;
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
        t56 t56Var = (t56) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t56Var.f410515d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t56Var.f410516e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t56Var.f410517f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                wa0 wa0Var5 = new wa0();
                if (bArr != null && bArr.length > 0) {
                    wa0Var5.parseFrom(bArr);
                }
                t56Var.f410518g = wa0Var5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            wa0 wa0Var6 = new wa0();
            if (bArr2 != null && bArr2.length > 0) {
                wa0Var6.parseFrom(bArr2);
            }
            t56Var.f410519h = wa0Var6;
        }
        return 0;
    }
}
