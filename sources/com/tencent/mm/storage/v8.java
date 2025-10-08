package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class v8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f183843d;

    /* renamed from: e, reason: collision with root package name */
    public long f183844e;

    /* renamed from: f, reason: collision with root package name */
    public long f183845f;

    /* renamed from: g, reason: collision with root package name */
    public String f183846g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v8)) {
            return false;
        }
        v8 v8Var = (v8) fVar;
        return oy0.f.a(Long.valueOf(this.f183843d), Long.valueOf(v8Var.f183843d)) && oy0.f.a(Long.valueOf(this.f183844e), Long.valueOf(v8Var.f183844e)) && oy0.f.a(Long.valueOf(this.f183845f), Long.valueOf(v8Var.f183845f)) && oy0.f.a(this.f183846g, v8Var.f183846g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f183843d);
            aVar.h(2, this.f183844e);
            aVar.h(3, this.f183845f);
            String str = this.f183846g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f183843d) + 0 + gl5.a.h(2, this.f183844e) + gl5.a.h(3, this.f183845f);
            String str2 = this.f183846g;
            return str2 != null ? iH + gl5.a.j(4, str2) : iH;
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
        v8 v8Var = (v8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v8Var.f183843d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            v8Var.f183844e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            v8Var.f183845f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        v8Var.f183846g = aVar3.k(iIntValue);
        return 0;
    }
}
