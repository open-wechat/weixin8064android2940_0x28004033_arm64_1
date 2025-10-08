package jk2;

import com.tencent.mm.sdk.platformtools.m2;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class f0 extends f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f280554a;

    public f0(di5.a aVar) {
        this.f280554a = aVar;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationEnd(PAGView pAGView) {
        m2.j("Finder.DynamicIconResService", "pagView onAnimationEnd", null);
        this.f280554a.invoke();
    }
}
