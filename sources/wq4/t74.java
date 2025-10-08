package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class t74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f410532d;

    /* renamed from: e, reason: collision with root package name */
    public lc0 f410533e;

    /* renamed from: f, reason: collision with root package name */
    public String f410534f;

    /* renamed from: g, reason: collision with root package name */
    public String f410535g;

    /* renamed from: h, reason: collision with root package name */
    public String f410536h;

    /* renamed from: i, reason: collision with root package name */
    public String f410537i;

    /* renamed from: m, reason: collision with root package name */
    public String f410538m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t74)) {
            return false;
        }
        t74 t74Var = (t74) fVar;
        return oy0.f.a(this.f410532d, t74Var.f410532d) && oy0.f.a(this.f410533e, t74Var.f410533e) && oy0.f.a(this.f410534f, t74Var.f410534f) && oy0.f.a(this.f410535g, t74Var.f410535g) && oy0.f.a(this.f410536h, t74Var.f410536h) && oy0.f.a(this.f410537i, t74Var.f410537i) && oy0.f.a(this.f410538m, t74Var.f410538m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f410532d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f410532d.writeFields(aVar);
            }
            lc0 lc0Var = this.f410533e;
            if (lc0Var != null) {
                aVar.i(2, lc0Var.computeSize());
                this.f410533e.writeFields(aVar);
            }
            String str = this.f410534f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410535g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410536h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410537i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f410538m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var2 = this.f410532d;
            int i17 = nh5Var2 != null ? 0 + gl5.a.i(1, nh5Var2.computeSize()) : 0;
            lc0 lc0Var2 = this.f410533e;
            if (lc0Var2 != null) {
                i17 += gl5.a.i(2, lc0Var2.computeSize());
            }
            String str6 = this.f410534f;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f410535g;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f410536h;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f410537i;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            String str10 = this.f410538m;
            return str10 != null ? i17 + gl5.a.j(7, str10) : i17;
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
        t74 t74Var = (t74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    t74Var.f410532d = nh5Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    lc0 lc0Var3 = new lc0();
                    if (bArr2 != null && bArr2.length > 0) {
                        lc0Var3.parseFrom(bArr2);
                    }
                    t74Var.f410533e = lc0Var3;
                }
                return 0;
            case 3:
                t74Var.f410534f = aVar3.k(iIntValue);
                return 0;
            case 4:
                t74Var.f410535g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t74Var.f410536h = aVar3.k(iIntValue);
                return 0;
            case 6:
                t74Var.f410537i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t74Var.f410538m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
