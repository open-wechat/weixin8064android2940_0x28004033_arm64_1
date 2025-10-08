package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: q, reason: collision with root package name */
    public static final b f203047q = new b();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.wechat.iam.biz.g f203048d = new com.tencent.wechat.iam.biz.g();

    /* renamed from: e, reason: collision with root package name */
    public String f203049e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203050f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203051g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203052h = "";

    /* renamed from: i, reason: collision with root package name */
    public a f203053i = new a();

    /* renamed from: m, reason: collision with root package name */
    public boolean f203054m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f203055n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203056o = "";

    /* renamed from: p, reason: collision with root package name */
    public boolean f203057p = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f203048d, bVar.f203048d) && oy0.f.a(this.f203049e, bVar.f203049e) && oy0.f.a(this.f203050f, bVar.f203050f) && oy0.f.a(this.f203051g, bVar.f203051g) && oy0.f.a(this.f203052h, bVar.f203052h) && oy0.f.a(this.f203053i, bVar.f203053i) && oy0.f.a(Boolean.valueOf(this.f203054m), Boolean.valueOf(bVar.f203054m)) && oy0.f.a(Integer.valueOf(this.f203055n), Integer.valueOf(bVar.f203055n)) && oy0.f.a(this.f203056o, bVar.f203056o) && oy0.f.a(Boolean.valueOf(this.f203057p), Boolean.valueOf(bVar.f203057p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.wechat.iam.biz.g gVar = this.f203048d;
            if (gVar != null) {
                aVar.i(1, gVar.computeSize());
                this.f203048d.writeFields(aVar);
            }
            String str = this.f203049e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203050f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203051g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f203052h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            a aVar2 = this.f203053i;
            if (aVar2 != null) {
                aVar.i(6, aVar2.computeSize());
                this.f203053i.writeFields(aVar);
            }
            aVar.a(7, this.f203054m);
            aVar.e(8, this.f203055n);
            String str5 = this.f203056o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.a(10, this.f203057p);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.wechat.iam.biz.g gVar2 = this.f203048d;
            int i17 = gVar2 != null ? 0 + gl5.a.i(1, gVar2.computeSize()) : 0;
            String str6 = this.f203049e;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f203050f;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f203051g;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f203052h;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            a aVar3 = this.f203053i;
            if (aVar3 != null) {
                i17 += gl5.a.i(6, aVar3.computeSize());
            }
            int iA = i17 + gl5.a.a(7, this.f203054m) + gl5.a.e(8, this.f203055n);
            String str10 = this.f203056o;
            if (str10 != null) {
                iA += gl5.a.j(9, str10);
            }
            return iA + gl5.a.a(10, this.f203057p);
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    com.tencent.wechat.iam.biz.g gVar3 = new com.tencent.wechat.iam.biz.g();
                    if (bArr != null && bArr.length > 0) {
                        gVar3.parseFrom(bArr);
                    }
                    this.f203048d = gVar3;
                }
                return 0;
            case 2:
                this.f203049e = aVar5.k(iIntValue);
                return 0;
            case 3:
                this.f203050f = aVar5.k(iIntValue);
                return 0;
            case 4:
                this.f203051g = aVar5.k(iIntValue);
                return 0;
            case 5:
                this.f203052h = aVar5.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a aVar6 = new a();
                    if (bArr2 != null && bArr2.length > 0) {
                        aVar6.parseFrom(bArr2);
                    }
                    this.f203053i = aVar6;
                }
                return 0;
            case 7:
                this.f203054m = aVar5.c(iIntValue);
                return 0;
            case 8:
                this.f203055n = aVar5.g(iIntValue);
                return 0;
            case 9:
                this.f203056o = aVar5.k(iIntValue);
                return 0;
            case 10:
                this.f203057p = aVar5.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b) super.parseFrom(bArr);
    }
}
