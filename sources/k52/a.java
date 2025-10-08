package k52;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes3.dex */
public final class a implements v1 {

    /* renamed from: d */
    public final /* synthetic */ d f286315d;

    public a(d dVar) {
        this.f286315d = dVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        this.f286315d.f286321b.onAnimationStart();
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        m2.j("BattlePagStartView", "onAnimationEnd ", null);
        this.f286315d.f286321b.onAnimationEnd();
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
