package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: o, reason: collision with root package name */
    public static final m0 f203933o = new m0();

    /* renamed from: d, reason: collision with root package name */
    public String f203934d = "";

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f203935e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f203936f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203937g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203938h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203939i = "";

    /* renamed from: m, reason: collision with root package name */
    public i0 f203940m = new i0();

    /* renamed from: n, reason: collision with root package name */
    public boolean f203941n = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(this.f203934d, m0Var.f203934d) && oy0.f.a(this.f203935e, m0Var.f203935e) && oy0.f.a(Integer.valueOf(this.f203936f), Integer.valueOf(m0Var.f203936f)) && oy0.f.a(this.f203937g, m0Var.f203937g) && oy0.f.a(this.f203938h, m0Var.f203938h) && oy0.f.a(this.f203939i, m0Var.f203939i) && oy0.f.a(this.f203940m, m0Var.f203940m) && oy0.f.a(Boolean.valueOf(this.f203941n), Boolean.valueOf(m0Var.f203941n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203935e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203934d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f203936f);
            String str2 = this.f203937g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f203938h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f203939i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            i0 i0Var = this.f203940m;
            if (i0Var != null) {
                aVar.i(7, i0Var.computeSize());
                this.f203940m.writeFields(aVar);
            }
            aVar.a(8, this.f203941n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f203934d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f203936f);
            String str6 = this.f203937g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            String str7 = this.f203938h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f203939i;
            if (str8 != null) {
                iJ += gl5.a.j(6, str8);
            }
            i0 i0Var2 = this.f203940m;
            if (i0Var2 != null) {
                iJ += gl5.a.i(7, i0Var2.computeSize());
            }
            return iJ + gl5.a.a(8, this.f203941n);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f203934d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l0 l0Var = new l0();
                    if (bArr != null && bArr.length > 0) {
                        l0Var.parseFrom(bArr);
                    }
                    linkedList.add(l0Var);
                }
                return 0;
            case 3:
                this.f203936f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203937g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203938h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203939i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    i0 i0Var3 = new i0();
                    if (bArr2 != null && bArr2.length > 0) {
                        i0Var3.parseFrom(bArr2);
                    }
                    this.f203940m = i0Var3;
                }
                return 0;
            case 8:
                this.f203941n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m0) super.parseFrom(bArr);
    }
}
