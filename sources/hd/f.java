package hd;

import android.content.Context;

/* loaded from: classes8.dex */
public class f extends bd.b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f260585g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, Context context, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, boolean z16) {
        super(context, tVar, z16);
        this.f260585g = aVar;
    }

    @Override // bd.b, bd.g
    public void c(com.tencent.magicbrush.a aVar) {
        super.c(aVar);
        aVar.e(ng.b.EglSurfaceSwapLocker);
        aVar.f(this.f260585g.N().f28912a.getNativeHandle());
    }
}
