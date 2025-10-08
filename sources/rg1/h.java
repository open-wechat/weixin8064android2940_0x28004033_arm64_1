package rg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class h implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f345619d;

    public h(j jVar) {
        this.f345619d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        m2.j("MicroMsg.ConvChooseHelper", "clearChooseData", null);
        j jVar = this.f345619d;
        jVar.f345630t.clear();
        jVar.f345631u = null;
        jVar.f345625o = null;
        jVar.f345616g = false;
        jVar.f345615f = false;
        return true;
    }
}
