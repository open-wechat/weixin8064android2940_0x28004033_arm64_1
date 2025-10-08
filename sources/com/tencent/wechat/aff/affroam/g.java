package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: p, reason: collision with root package name */
    public static final g f202439p = new g();

    /* renamed from: d, reason: collision with root package name */
    public long f202440d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f202441e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f202442f = "";

    /* renamed from: g, reason: collision with root package name */
    public u f202443g = new u();

    /* renamed from: h, reason: collision with root package name */
    public String f202444h = "";

    /* renamed from: i, reason: collision with root package name */
    public i f202445i = new i();

    /* renamed from: m, reason: collision with root package name */
    public int f202446m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f202447n = "";

    /* renamed from: o, reason: collision with root package name */
    public h f202448o = new h();

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g parseFrom(byte[] bArr) {
        return (g) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(Long.valueOf(this.f202440d), Long.valueOf(gVar.f202440d)) && oy0.f.a(Integer.valueOf(this.f202441e), Integer.valueOf(gVar.f202441e)) && oy0.f.a(this.f202442f, gVar.f202442f) && oy0.f.a(this.f202443g, gVar.f202443g) && oy0.f.a(this.f202444h, gVar.f202444h) && oy0.f.a(this.f202445i, gVar.f202445i) && oy0.f.a(Integer.valueOf(this.f202446m), Integer.valueOf(gVar.f202446m)) && oy0.f.a(this.f202447n, gVar.f202447n) && oy0.f.a(this.f202448o, gVar.f202448o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202440d);
            aVar.e(2, this.f202441e);
            String str = this.f202442f;
            if (str != null) {
                aVar.j(3, str);
            }
            u uVar = this.f202443g;
            if (uVar != null) {
                aVar.i(4, uVar.computeSize());
                this.f202443g.writeFields(aVar);
            }
            String str2 = this.f202444h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            i iVar = this.f202445i;
            if (iVar != null) {
                aVar.i(6, iVar.computeSize());
                this.f202445i.writeFields(aVar);
            }
            aVar.e(7, this.f202446m);
            String str3 = this.f202447n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            h hVar = this.f202448o;
            if (hVar != null) {
                aVar.i(10, hVar.computeSize());
                this.f202448o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202440d) + 0 + gl5.a.e(2, this.f202441e);
            String str4 = this.f202442f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            u uVar2 = this.f202443g;
            if (uVar2 != null) {
                iH += gl5.a.i(4, uVar2.computeSize());
            }
            String str5 = this.f202444h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            i iVar2 = this.f202445i;
            if (iVar2 != null) {
                iH += gl5.a.i(6, iVar2.computeSize());
            }
            int iE = iH + gl5.a.e(7, this.f202446m);
            String str6 = this.f202447n;
            if (str6 != null) {
                iE += gl5.a.j(8, str6);
            }
            h hVar2 = this.f202448o;
            return hVar2 != null ? iE + gl5.a.i(10, hVar2.computeSize()) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f202440d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202441e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f202442f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    u uVar3 = new u();
                    if (bArr != null && bArr.length > 0) {
                        uVar3.parseFrom(bArr);
                    }
                    this.f202443g = uVar3;
                }
                return 0;
            case 5:
                this.f202444h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    i iVar3 = new i();
                    if (bArr2 != null && bArr2.length > 0) {
                        iVar3.parseFrom(bArr2);
                    }
                    this.f202445i = iVar3;
                }
                return 0;
            case 7:
                this.f202446m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f202447n = aVar3.k(iIntValue);
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    h hVar3 = new h();
                    if (bArr3 != null && bArr3.length > 0) {
                        hVar3.parseFrom(bArr3);
                    }
                    this.f202448o = hVar3;
                }
                return 0;
        }
    }
}
