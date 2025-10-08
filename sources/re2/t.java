package re2;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;
import s65.v1;

/* loaded from: classes3.dex */
public final class t implements v1 {

    /* renamed from: d */
    public final WeakReference f344618d;

    /* renamed from: e */
    public di5.a f344619e;

    /* renamed from: f */
    public final /* synthetic */ c0 f344620f;

    public t(c0 c0Var, c0 viewCallback) {
        kotlin.jvm.internal.o.g(viewCallback, "viewCallback");
        this.f344620f = c0Var;
        this.f344618d = new WeakReference(viewCallback);
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        boolean z16 = ((c0) this.f344618d.get()) == null;
        String str = this.f344620f.f344568m;
        StringBuilder sb6 = new StringBuilder("showPrepareLottery onAnimationCancel,view:");
        sb6.append(mMPAGView != null ? mMPAGView.hashCode() : 0);
        sb6.append(" emptyViewCallback:");
        sb6.append(z16);
        m2.j(str, sb6.toString(), null);
        di5.a aVar = this.f344619e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        String str = this.f344620f.f344568m;
        StringBuilder sb6 = new StringBuilder("onAnimationStart:$");
        sb6.append(mMPAGView != null ? mMPAGView.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        c0 c0Var = (c0) this.f344618d.get();
        boolean z16 = c0Var == null;
        String str = this.f344620f.f344568m;
        StringBuilder sb6 = new StringBuilder("showPrepareLottery onAnimationEnd,view:");
        sb6.append(mMPAGView != null ? mMPAGView.hashCode() : 0);
        sb6.append(" emptyViewCallback:");
        sb6.append(z16);
        m2.j(str, sb6.toString(), null);
        TextView textViewX = c0Var != null ? c0Var.x() : null;
        if (textViewX != null) {
            textViewX.setVisibility(0);
        }
        di5.a aVar = this.f344619e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        String str = this.f344620f.f344568m;
        StringBuilder sb6 = new StringBuilder("onAnimationRepeat:$");
        sb6.append(mMPAGView != null ? mMPAGView.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
    }
}
