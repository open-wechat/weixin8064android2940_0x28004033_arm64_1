package se2;

import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;
import s65.v1;

/* loaded from: classes3.dex */
public final class r implements v1 {

    /* renamed from: d */
    public final WeakReference f355097d;

    /* renamed from: e */
    public final String f355098e;

    /* renamed from: f */
    public di5.a f355099f;

    public r(z zVar, WeakReference rPlugin) {
        kotlin.jvm.internal.o.g(rPlugin, "rPlugin");
        this.f355097d = rPlugin;
        this.f355098e = "FinderLiveLotteryCardPlugin";
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        z zVar = (z) this.f355097d.get();
        StringBuilder sb6 = new StringBuilder("BigAnimListener onAnimationCancel ViewCallback is null:");
        sb6.append(zVar == null);
        m2.j(this.f355098e, sb6.toString(), null);
        FrameLayout frameLayout = zVar != null ? zVar.f355177q : null;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        MMPAGView mMPAGView2 = zVar != null ? zVar.f355178r : null;
        if (mMPAGView2 != null) {
            mMPAGView2.setVisibility(8);
        }
        di5.a aVar = this.f355099f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        MMPAGView mMPAGView2;
        z zVar = (z) this.f355097d.get();
        StringBuilder sb6 = new StringBuilder("BigAnimListener onAnimationStart ViewCallback is null:");
        sb6.append(zVar == null);
        m2.j(this.f355098e, sb6.toString(), null);
        FrameLayout frameLayout = zVar != null ? zVar.f355177q : null;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        MMPAGView mMPAGView3 = zVar != null ? zVar.f355178r : null;
        if (mMPAGView3 != null) {
            mMPAGView3.setVisibility(0);
        }
        if (zVar == null || (mMPAGView2 = zVar.f355178r) == null) {
            return;
        }
        mMPAGView2.d();
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        z zVar = (z) this.f355097d.get();
        StringBuilder sb6 = new StringBuilder("BigAnimListener onAnimationEnd ViewCallback is null:");
        sb6.append(zVar == null);
        m2.j(this.f355098e, sb6.toString(), null);
        FrameLayout frameLayout = zVar != null ? zVar.f355177q : null;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        MMPAGView mMPAGView2 = zVar != null ? zVar.f355178r : null;
        if (mMPAGView2 != null) {
            mMPAGView2.setVisibility(8);
        }
        di5.a aVar = this.f355099f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
