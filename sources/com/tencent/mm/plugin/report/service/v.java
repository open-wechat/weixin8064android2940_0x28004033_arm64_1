package com.tencent.mm.plugin.report.service;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f148980d;

    /* renamed from: e, reason: collision with root package name */
    public String f148981e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f148982f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f148983g;

    /* renamed from: h, reason: collision with root package name */
    public int f148984h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f148985i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(Integer.valueOf(this.f148980d), Integer.valueOf(vVar.f148980d)) && oy0.f.a(this.f148981e, vVar.f148981e) && oy0.f.a(Boolean.valueOf(this.f148982f), Boolean.valueOf(vVar.f148982f)) && oy0.f.a(Boolean.valueOf(this.f148983g), Boolean.valueOf(vVar.f148983g)) && oy0.f.a(Integer.valueOf(this.f148984h), Integer.valueOf(vVar.f148984h)) && oy0.f.a(Boolean.valueOf(this.f148985i), Boolean.valueOf(vVar.f148985i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f148980d);
            String str = this.f148981e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f148982f);
            aVar.a(4, this.f148983g);
            aVar.e(5, this.f148984h);
            aVar.a(6, this.f148985i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f148980d) + 0;
            String str2 = this.f148981e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.a(3, this.f148982f) + gl5.a.a(4, this.f148983g) + gl5.a.e(5, this.f148984h) + gl5.a.a(6, this.f148985i);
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
        v vVar = (v) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vVar.f148980d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vVar.f148981e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vVar.f148982f = aVar3.c(iIntValue);
                return 0;
            case 4:
                vVar.f148983g = aVar3.c(iIntValue);
                return 0;
            case 5:
                vVar.f148984h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vVar.f148985i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
