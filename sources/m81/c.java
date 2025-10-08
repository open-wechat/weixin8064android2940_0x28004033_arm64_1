package m81;

import af.w;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements b41.h {

    /* renamed from: d, reason: collision with root package name */
    public boolean f303312d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f303313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f303314f;

    public c(e eVar, y yVar, w wVar) {
        this.f303313e = yVar;
        this.f303314f = wVar;
    }

    @Override // b41.h
    public void a(b41.c cVar) {
        m2.j("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "checkCanInsertLivePlayer, onStatusChange, status: %s", cVar);
        boolean z16 = cVar instanceof b41.a;
        w wVar = this.f303314f;
        if (z16) {
            wVar.n();
            this.f303312d = true;
        } else if (this.f303312d) {
            this.f303312d = false;
            wVar.o();
        }
    }

    @Override // b41.h
    public y getLifecycleOwner() {
        return this.f303313e;
    }
}
