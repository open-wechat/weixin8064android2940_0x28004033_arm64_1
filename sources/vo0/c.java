package vo0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kq0.d;
import kq0.e;
import oh5.n;
import so0.f;
import so0.i;

/* loaded from: classes6.dex */
public final class c extends k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        a panel = (a) baseComposingPanel;
        o.g(panel, "panel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void a4(BaseComposingPanel baseComposingPanel) {
        a panel = (a) baseComposingPanel;
        o.g(panel, "panel");
        l.d(getMainScope(), null, null, new b(this, null), 3, null);
    }

    public final void e4(k childPanelUIC, Map map, kq0.b entrance, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o oVar) {
        i panelAnimation;
        o.g(childPanelUIC, "childPanelUIC");
        o.g(entrance, "entrance");
        a aVar = (a) this.f65158w;
        if (aVar == null || (panelAnimation = aVar.getPanelAnimation()) == null) {
            return;
        }
        c4(childPanelUIC, map, new e(entrance, d.f293554f), (f) ((n) panelAnimation.f357666c).getValue(), oVar);
    }
}
