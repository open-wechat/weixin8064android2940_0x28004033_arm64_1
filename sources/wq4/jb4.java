package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class jb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402243d;

    /* renamed from: e, reason: collision with root package name */
    public String f402244e;

    /* renamed from: f, reason: collision with root package name */
    public int f402245f;

    /* renamed from: g, reason: collision with root package name */
    public int f402246g;

    /* renamed from: h, reason: collision with root package name */
    public e15 f402247h;

    /* renamed from: i, reason: collision with root package name */
    public va4 f402248i;

    /* renamed from: m, reason: collision with root package name */
    public qb4 f402249m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jb4)) {
            return false;
        }
        jb4 jb4Var = (jb4) fVar;
        return oy0.f.a(this.f402243d, jb4Var.f402243d) && oy0.f.a(this.f402244e, jb4Var.f402244e) && oy0.f.a(Integer.valueOf(this.f402245f), Integer.valueOf(jb4Var.f402245f)) && oy0.f.a(Integer.valueOf(this.f402246g), Integer.valueOf(jb4Var.f402246g)) && oy0.f.a(this.f402247h, jb4Var.f402247h) && oy0.f.a(this.f402248i, jb4Var.f402248i) && oy0.f.a(this.f402249m, jb4Var.f402249m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402243d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402244e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f402245f);
            aVar.e(4, this.f402246g);
            e15 e15Var = this.f402247h;
            if (e15Var != null) {
                aVar.i(5, e15Var.computeSize());
                this.f402247h.writeFields(aVar);
            }
            va4 va4Var = this.f402248i;
            if (va4Var != null) {
                aVar.i(6, va4Var.computeSize());
                this.f402248i.writeFields(aVar);
            }
            qb4 qb4Var = this.f402249m;
            if (qb4Var != null) {
                aVar.i(7, qb4Var.computeSize());
                this.f402249m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f402243d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f402244e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iE = iJ + gl5.a.e(3, this.f402245f) + gl5.a.e(4, this.f402246g);
            e15 e15Var2 = this.f402247h;
            if (e15Var2 != null) {
                iE += gl5.a.i(5, e15Var2.computeSize());
            }
            va4 va4Var2 = this.f402248i;
            if (va4Var2 != null) {
                iE += gl5.a.i(6, va4Var2.computeSize());
            }
            qb4 qb4Var2 = this.f402249m;
            return qb4Var2 != null ? iE + gl5.a.i(7, qb4Var2.computeSize()) : iE;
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
        jb4 jb4Var = (jb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jb4Var.f402243d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jb4Var.f402244e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jb4Var.f402245f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jb4Var.f402246g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e15 e15Var3 = new e15();
                    if (bArr != null && bArr.length > 0) {
                        e15Var3.parseFrom(bArr);
                    }
                    jb4Var.f402247h = e15Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    va4 va4Var3 = new va4();
                    if (bArr2 != null && bArr2.length > 0) {
                        va4Var3.parseFrom(bArr2);
                    }
                    jb4Var.f402248i = va4Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    qb4 qb4Var3 = new qb4();
                    if (bArr3 != null && bArr3.length > 0) {
                        qb4Var3.parseFrom(bArr3);
                    }
                    jb4Var.f402249m = qb4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
