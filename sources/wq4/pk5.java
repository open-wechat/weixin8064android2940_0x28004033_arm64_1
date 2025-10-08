package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407416d;

    /* renamed from: e, reason: collision with root package name */
    public String f407417e;

    /* renamed from: f, reason: collision with root package name */
    public int f407418f;

    /* renamed from: g, reason: collision with root package name */
    public String f407419g;

    /* renamed from: h, reason: collision with root package name */
    public mo4 f407420h;

    /* renamed from: i, reason: collision with root package name */
    public String f407421i;

    /* renamed from: m, reason: collision with root package name */
    public int f407422m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407423n;

    /* renamed from: o, reason: collision with root package name */
    public rj5 f407424o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) fVar;
        return oy0.f.a(this.f407416d, pk5Var.f407416d) && oy0.f.a(this.f407417e, pk5Var.f407417e) && oy0.f.a(Integer.valueOf(this.f407418f), Integer.valueOf(pk5Var.f407418f)) && oy0.f.a(this.f407419g, pk5Var.f407419g) && oy0.f.a(this.f407420h, pk5Var.f407420h) && oy0.f.a(this.f407421i, pk5Var.f407421i) && oy0.f.a(Integer.valueOf(this.f407422m), Integer.valueOf(pk5Var.f407422m)) && oy0.f.a(this.f407423n, pk5Var.f407423n) && oy0.f.a(this.f407424o, pk5Var.f407424o);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.pk5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407416d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407417e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f407418f);
            String str3 = this.f407419g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            mo4 mo4Var = this.f407420h;
            if (mo4Var != null) {
                aVar.i(5, mo4Var.computeSize());
                this.f407420h.writeFields(aVar);
            }
            String str4 = this.f407421i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f407422m);
            com.tencent.mm.protobuf.g gVar = this.f407423n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            rj5 rj5Var = this.f407424o;
            if (rj5Var != null) {
                aVar.i(9, rj5Var.computeSize());
                this.f407424o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407416d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f407417e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f407418f);
            String str7 = this.f407419g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            mo4 mo4Var2 = this.f407420h;
            if (mo4Var2 != null) {
                iE += gl5.a.i(5, mo4Var2.computeSize());
            }
            String str8 = this.f407421i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            int iE2 = iE + gl5.a.e(7, this.f407422m);
            com.tencent.mm.protobuf.g gVar2 = this.f407423n;
            if (gVar2 != null) {
                iE2 += gl5.a.b(8, gVar2);
            }
            rj5 rj5Var2 = this.f407424o;
            return rj5Var2 != null ? iE2 + gl5.a.i(9, rj5Var2.computeSize()) : iE2;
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
        pk5 pk5Var = (pk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pk5Var.f407416d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pk5Var.f407417e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pk5Var.f407418f = aVar3.g(iIntValue);
                return 0;
            case 4:
                pk5Var.f407419g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mo4 mo4Var3 = new mo4();
                    if (bArr != null && bArr.length > 0) {
                        mo4Var3.parseFrom(bArr);
                    }
                    pk5Var.f407420h = mo4Var3;
                }
                return 0;
            case 6:
                pk5Var.f407421i = aVar3.k(iIntValue);
                return 0;
            case 7:
                pk5Var.f407422m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pk5Var.f407423n = aVar3.d(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    rj5 rj5Var3 = new rj5();
                    if (bArr2 != null && bArr2.length > 0) {
                        rj5Var3.parseFrom(bArr2);
                    }
                    pk5Var.f407424o = rj5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
