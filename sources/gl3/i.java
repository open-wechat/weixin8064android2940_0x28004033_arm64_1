package gl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes.dex */
public final class i extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.lxt);
        configHelperRoot.view(R.id.f42916ly0).desc(a.f254265d);
        configHelperRoot.view(R.id.lxl).desc(R.string.i1r);
        configHelperRoot.view(R.id.lxw).disable();
        configHelperRoot.view(R.id.lxy).descFormat(R.string.i1u).valueByView(R.id.lxz);
        configHelperRoot.view(R.id.lxo).descFormat(R.string.i1t).valueByView(R.id.lxn).valueByKey("number_key");
        configHelperRoot.view(R.id.f42916ly0).type(ViewType.Button).desc(b.f254266d);
        configHelperRoot.view(R.id.lxn).descFormat(R.string.i1s).valueByView(R.id.lxn);
        root(R.layout.cex).view(R.id.lxp).desc(e.f254269d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.lxt);
        configHelperRoot2.disable(R.id.lxx);
        configHelperRoot2.disable(R.id.lxz);
        configHelperRoot2.disable(R.id.lxt);
        focusFirst(R.id.f42916ly0);
        focusOrder().next(R.id.f42916ly0).next(R.id.lxl).next(R.id.f42920ly4).next(R.id.ly5);
        focusOrder().next(R.id.lxm).next(R.id.lxn);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.cen);
        Iterator it = c0.i(Integer.valueOf(R.id.lxl), Integer.valueOf(R.id.lxm), Integer.valueOf(R.id.lxy)).iterator();
        while (it.hasNext()) {
            configHelperRoot3.view(((Number) it.next()).intValue()).type(ViewType.Button);
        }
        root(R.layout.cen).view(R.id.ly5).talkOn(R.string.i1v, f.f254270d);
        root(R.layout.cen).view(R.id.lxv).clickAs(R.id.lxu);
        root(R.layout.cen).view(R.id.lxv).disableChildren();
        root(R.layout.cen).view(R.id.lxm).expand(40, 40, 40, 40);
        root(R.layout.cen).view(R.id.f42918ly2).disExpand();
        view(R.layout.cen, R.id.f42919ly3).desc(g.f254271d).checkOn(h.f254272d);
        view(R.layout.cen, R.id.f42919ly3).type(ViewType.SeekBar).onSeekForward(c.f254267d).onSeekBackward(d.f254268d);
    }
}
