package lz0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f301433a;

    public c(d dVar) {
        this.f301433a = dVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.ANY";
    }

    @Override // a65.a
    public Object call(Object obj) {
        int i16;
        h65.b bVar = (h65.b) obj;
        b bVar2 = this.f301433a.f301434a;
        boolean zBooleanValue = ((Boolean) bVar.a(0)).booleanValue();
        int iIntValue = ((Integer) bVar.a(1)).intValue();
        if (!zBooleanValue || (i16 = bVar2.f301426q) <= 0) {
            i16 = 20;
        } else {
            bVar2.f301426q = 0;
            bVar2.f301431v = false;
        }
        int i17 = (bVar2.f301432w != iIntValue || i16 > 20) ? 20 : i16;
        bVar2.f301432w = iIntValue;
        m2.j("MicroMsg.AAQueryListInteractor", "getNextAAQueryPage, currentPageOffset: %s, force: %s", Integer.valueOf(bVar2.f301426q), Boolean.valueOf(zBooleanValue));
        e65.b bVarB = e65.u.b();
        bVarB.b();
        (bVar2.f301431v ? new jz0.c(i17, bVar2.f301426q, iIntValue, bVar2.f301427r, bVar2.f301428s, bVar2.f301429t, bVar2.f301430u) : new jz0.c(i17, bVar2.f301426q, iIntValue)).j().i(new a(bVar2, bVarB));
        return null;
    }
}
