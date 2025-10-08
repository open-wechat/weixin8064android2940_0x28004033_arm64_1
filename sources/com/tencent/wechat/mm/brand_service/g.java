package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: r, reason: collision with root package name */
    public static final g f203778r = new g();

    /* renamed from: d, reason: collision with root package name */
    public s f203779d = new s();

    /* renamed from: e, reason: collision with root package name */
    public boolean f203780e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f203781f = false;

    /* renamed from: g, reason: collision with root package name */
    public int f203782g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f203783h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f203784i = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f203785m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f203786n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f203787o = 0;

    /* renamed from: p, reason: collision with root package name */
    public c f203788p = new c();

    /* renamed from: q, reason: collision with root package name */
    public boolean f203789q = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f203779d, gVar.f203779d) && oy0.f.a(Boolean.valueOf(this.f203780e), Boolean.valueOf(gVar.f203780e)) && oy0.f.a(Boolean.valueOf(this.f203781f), Boolean.valueOf(gVar.f203781f)) && oy0.f.a(Integer.valueOf(this.f203782g), Integer.valueOf(gVar.f203782g)) && oy0.f.a(Integer.valueOf(this.f203783h), Integer.valueOf(gVar.f203783h)) && oy0.f.a(Long.valueOf(this.f203784i), Long.valueOf(gVar.f203784i)) && oy0.f.a(Boolean.valueOf(this.f203785m), Boolean.valueOf(gVar.f203785m)) && oy0.f.a(Boolean.valueOf(this.f203786n), Boolean.valueOf(gVar.f203786n)) && oy0.f.a(Integer.valueOf(this.f203787o), Integer.valueOf(gVar.f203787o)) && oy0.f.a(this.f203788p, gVar.f203788p) && oy0.f.a(Boolean.valueOf(this.f203789q), Boolean.valueOf(gVar.f203789q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s sVar = this.f203779d;
            if (sVar != null) {
                aVar.i(1, sVar.computeSize());
                this.f203779d.writeFields(aVar);
            }
            aVar.a(2, this.f203780e);
            aVar.a(3, this.f203781f);
            aVar.e(4, this.f203782g);
            aVar.e(5, this.f203783h);
            aVar.h(6, this.f203784i);
            aVar.a(7, this.f203785m);
            aVar.a(8, this.f203786n);
            aVar.e(9, this.f203787o);
            c cVar = this.f203788p;
            if (cVar != null) {
                aVar.i(10, cVar.computeSize());
                this.f203788p.writeFields(aVar);
            }
            aVar.a(11, this.f203789q);
            return 0;
        }
        if (i16 == 1) {
            s sVar2 = this.f203779d;
            int i17 = (sVar2 != null ? 0 + gl5.a.i(1, sVar2.computeSize()) : 0) + gl5.a.a(2, this.f203780e) + gl5.a.a(3, this.f203781f) + gl5.a.e(4, this.f203782g) + gl5.a.e(5, this.f203783h) + gl5.a.h(6, this.f203784i) + gl5.a.a(7, this.f203785m) + gl5.a.a(8, this.f203786n) + gl5.a.e(9, this.f203787o);
            c cVar2 = this.f203788p;
            if (cVar2 != null) {
                i17 += gl5.a.i(10, cVar2.computeSize());
            }
            return i17 + gl5.a.a(11, this.f203789q);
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    s sVar3 = new s();
                    if (bArr != null && bArr.length > 0) {
                        sVar3.parseFrom(bArr);
                    }
                    this.f203779d = sVar3;
                }
                return 0;
            case 2:
                this.f203780e = aVar3.c(iIntValue);
                return 0;
            case 3:
                this.f203781f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f203782g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203783h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203784i = aVar3.i(iIntValue);
                return 0;
            case 7:
                this.f203785m = aVar3.c(iIntValue);
                return 0;
            case 8:
                this.f203786n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f203787o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    c cVar3 = new c();
                    if (bArr2 != null && bArr2.length > 0) {
                        cVar3.parseFrom(bArr2);
                    }
                    this.f203788p = cVar3;
                }
                return 0;
            case 11:
                this.f203789q = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g) super.parseFrom(bArr);
    }
}
