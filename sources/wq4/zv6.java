package wq4;

/* loaded from: classes4.dex */
public class zv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f416424d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f416425e;

    /* renamed from: f, reason: collision with root package name */
    public String f416426f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zv6)) {
            return false;
        }
        zv6 zv6Var = (zv6) fVar;
        return oy0.f.a(Long.valueOf(this.f416424d), Long.valueOf(zv6Var.f416424d)) && oy0.f.a(Boolean.valueOf(this.f416425e), Boolean.valueOf(zv6Var.f416425e)) && oy0.f.a(this.f416426f, zv6Var.f416426f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f416424d);
            aVar.a(2, this.f416425e);
            String str = this.f416426f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f416424d) + 0 + gl5.a.a(2, this.f416425e);
            String str2 = this.f416426f;
            return str2 != null ? iH + gl5.a.j(3, str2) : iH;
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
        zv6 zv6Var = (zv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zv6Var.f416424d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zv6Var.f416425e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        zv6Var.f416426f = aVar3.k(iIntValue);
        return 0;
    }
}
