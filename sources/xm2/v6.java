package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class v6 implements s64.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425233a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fn2.f f425234b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sf2.d3 f425235c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f425236d;

    public v6(FinderThumbPlayerProxy finderThumbPlayerProxy, fn2.f fVar, sf2.d3 d3Var, b6 b6Var) {
        this.f425233a = finderThumbPlayerProxy;
        this.f425234b = fVar;
        this.f425235c = d3Var;
        this.f425236d = b6Var;
    }

    @Override // s64.w
    public void a(int i16, dm.n nVar) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425233a;
        String fTPPTag = finderThumbPlayerProxy.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("FTPP.startCdnDownload#onStart ");
        sb6.append(FinderThumbPlayerProxy.i(finderThumbPlayerProxy));
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(" observer:");
        fn2.f fVar = this.f425234b;
        sb6.append(fVar);
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
        if (i16 == 0 && fVar != null) {
            fn2.g gVar = new fn2.g(true, this.f425235c, null, null);
            fVar.f232094a = gVar;
            di5.l lVar = fVar.f232095b;
            if (lVar != null) {
                lVar.invoke(gVar);
            }
        }
        u bufferProgressConsumer = finderThumbPlayerProxy.getBufferProgressConsumer();
        if (bufferProgressConsumer != null) {
            bufferProgressConsumer.f425213j = true;
        }
        dl2.w wVar = dl2.w.f214876a;
        b6 b6Var = this.f425236d;
        sf2.d3 d3VarC = dl2.w.c(wVar, b6Var.f424831d, false, false, false, 14, null);
        finderThumbPlayerProxy.S.F = d3VarC.field_cacheSize;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.startCdnDownload#onStart hitPreloadSize:" + d3VarC.field_cacheSize, null);
        b6Var.c(false);
        finderThumbPlayerProxy.i0(true);
    }
}
