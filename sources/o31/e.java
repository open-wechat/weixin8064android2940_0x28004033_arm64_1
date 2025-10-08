package o31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(hd.a logicImpl) {
        super(logicImpl);
        o.g(logicImpl, "logicImpl");
    }

    @Override // fg.b0
    public void A(MagicBrushView view) {
        o.g(view, "view");
        m2.j("MicroMsg.GlobalParentScreenCanvasViewDelegate", "hy: removing magicbrush view in global parent screen canvas view delegate " + view.getVirtualElementId(), null);
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new c(this, view));
        }
    }

    @Override // fg.b0
    public void r(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        m2.j("MicroMsg.GlobalParentScreenCanvasViewDelegate", "hy: inserting magicbrush view in global parent screen canvas view delegate " + view.getVirtualElementId(), null);
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new b(view, i18, i19, this, i16, i17, i26));
        }
    }

    @Override // fg.b0
    public void y(MagicBrushView view, int i16, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        n nVarQ = this.f316274d.Q();
        if (nVarQ != null) {
            nVarQ.g1(new d(i16, i17, i18, i19, i26, this, view));
        }
    }
}
