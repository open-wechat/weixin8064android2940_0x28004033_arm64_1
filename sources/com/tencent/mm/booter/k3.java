package com.tencent.mm.booter;

/* loaded from: classes11.dex */
public enum k3 extends n3 {
    public k3(String str, int i16) {
        super(str, i16, null);
    }

    @Override // com.tencent.mm.booter.n3
    public rd5.c a(rd5.b bVar) {
        int i16 = this.f60548d;
        rd5.c cVar = bVar.f344475a;
        cVar.f344479b = i16 * 4;
        cVar.f344478a = i16 * 6;
        int iMax = (int) Math.max(8.0f, i16 * 1.5f);
        rd5.c cVar2 = bVar.f344475a;
        cVar2.f344480c = iMax;
        cVar2.f344481d = 259200000L;
        cVar2.f344483f = true;
        cVar2.f344482e = ae5.i.FS_POLICY;
        cVar2.f344484g = true;
        return cVar2;
    }
}
