package dk2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import d05.k0;

/* loaded from: classes3.dex */
public final class e extends k0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f212108d = "LiveReplayCacheSlice";

    /* renamed from: e, reason: collision with root package name */
    public final u2 f212109e = new u2(50);

    public final void A3(long j16, int i16) {
        if (j16 == 0) {
            return;
        }
        m2.j(this.f212108d, "cache offset:" + i16 + " for liveId:" + j16, null);
        u2 u2Var = this.f212109e;
        ak2.g gVar = (ak2.g) u2Var.get(Long.valueOf(j16));
        if (gVar != null) {
            gVar.f4097a = i16;
            return;
        }
        Long lValueOf = Long.valueOf(j16);
        ak2.g gVar2 = new ak2.g();
        gVar2.f4097a = i16;
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
    }
}
