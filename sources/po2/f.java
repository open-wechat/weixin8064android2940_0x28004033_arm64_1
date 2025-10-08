package po2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class f implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f329199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderTabLayout f329200b;

    public f(h hVar, FinderTabLayout finderTabLayout) {
        this.f329199a = hVar;
        this.f329200b = finderTabLayout;
    }

    @Override // po2.o
    public void a(u uVar) throws Resources.NotFoundException {
        if (uVar != null) {
            h hVar = this.f329199a;
            z zVarS3 = hVar.S3();
            Context context = this.f329200b.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object obj = uVar.f329244a;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            zVarS3.b(context, (i) obj);
            Object obj2 = uVar.f329244a;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            View view = uVar.f329249f;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((i) obj2).d(true, (ViewGroup) view);
            Object obj3 = uVar.f329244a;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            int iIndexOf = hVar.T3().indexOf((i) obj3);
            m2.j("Finder.FinderTabUIC", "setCurrentPage:" + iIndexOf, null);
            if (iIndexOf == -1) {
                iIndexOf = 0;
            }
            hVar.i4(iIndexOf);
        }
    }

    @Override // po2.o
    public void b(u uVar) {
    }

    @Override // po2.o
    public void c(u uVar) {
        if (uVar == null || !(uVar.f329244a instanceof i)) {
            return;
        }
        z zVarS3 = this.f329199a.S3();
        Context context = this.f329200b.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object obj = uVar.f329244a;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
        zVarS3.a(context, (i) obj);
        Object obj2 = uVar.f329244a;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
        View view = uVar.f329249f;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((i) obj2).d(false, (ViewGroup) view);
    }
}
