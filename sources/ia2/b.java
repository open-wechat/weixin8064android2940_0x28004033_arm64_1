package ia2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes3.dex */
public final class b implements v1 {

    /* renamed from: d */
    public final /* synthetic */ d f268906d;

    public b(d dVar) {
        this.f268906d = dVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        this.f268906d.f268909b.onAnimationStart();
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        m2.j("BattlePagStartView", "onAnimationEnd ", null);
        this.f268906d.f268909b.onAnimationEnd();
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
