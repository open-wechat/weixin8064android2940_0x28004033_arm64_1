package o31;

import android.widget.FrameLayout;
import com.tencent.magicbrush.ui.MagicBrushView;
import ge.n;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i extends a {

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f316307e;

    /* renamed from: f, reason: collision with root package name */
    public final og.g f316308f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(hd.a logicImpl) {
        super(logicImpl);
        o.g(logicImpl, "logicImpl");
        this.f316308f = new og.g();
    }

    @Override // fg.b0
    public void A(MagicBrushView view) {
        o.g(view, "view");
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new g(this, view));
        }
    }

    @Override // fg.b0
    public void r(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new f(this, view, i26, i18, i19, i16, i17));
        }
    }

    @Override // fg.b0
    public void y(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new h(i18, i19, i16, i17, this, view, i26));
        }
    }
}
