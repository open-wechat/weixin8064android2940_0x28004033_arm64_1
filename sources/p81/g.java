package p81;

import af.w;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g implements b41.h {

    /* renamed from: d, reason: collision with root package name */
    public boolean f325758d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f325759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f325760f;

    public g(h hVar, y yVar, w wVar) {
        this.f325759e = yVar;
        this.f325760f = wVar;
    }

    @Override // b41.h
    public void a(b41.c cVar) {
        m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "checkCanInsertLivePusher, onStatusChange, status: %s", cVar);
        boolean z16 = cVar instanceof b41.a;
        w wVar = this.f325760f;
        if (z16) {
            wVar.n();
            this.f325758d = true;
        } else if (this.f325758d) {
            this.f325758d = false;
            wVar.o();
        }
    }

    @Override // b41.h
    public y getLifecycleOwner() {
        return this.f325759e;
    }
}
