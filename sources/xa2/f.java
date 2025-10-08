package xa2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.d0;
import xd2.a0;
import xd2.p;
import zd2.d4;

/* loaded from: classes3.dex */
public class f extends j {

    /* renamed from: y, reason: collision with root package name */
    public final ya2.h f421855y;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context, ya2.h parentPanel, tb2.e liveData, View root, n92.c pluginAbility, n92.e micUserInterface, n92.d dVar, int i16, kotlin.jvm.internal.i iVar) {
        n92.d dVar2 = (i16 & 64) != 0 ? null : dVar;
        o.g(context, "context");
        o.g(parentPanel, "parentPanel");
        o.g(liveData, "liveData");
        o.g(root, "root");
        o.g(pluginAbility, "pluginAbility");
        o.g(micUserInterface, "micUserInterface");
        super(context, liveData, root, pluginAbility, micUserInterface, dVar2);
        this.f421855y = parentPanel;
        View view = this.f421847n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicPayMicAcceptPanelWidget", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicLinkPluginAbility;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicUserInterface;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicSettingChangeListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicPayMicAcceptPanelWidget", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicLinkPluginAbility;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicUserInterface;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicSettingChangeListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // xa2.e
    public void k(String source) {
        ArrayList<p> arrayList;
        String str;
        o.g(source, "source");
        this.f421852s.clear();
        ArrayList arrayList2 = this.f421852s;
        List list = ((d4) this.f421841e.a(d4.class)).f443714w;
        o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!o.b(((p) obj).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList, 10));
        for (p pVar : arrayList) {
            a0 a0Var = pVar.H;
            if (a0Var == null || (str = a0Var.f422609b) == null) {
                str = "";
            }
            arrayList3.add(new ga2.a(pVar, str, a0Var != null ? a0Var.f422608a : 0));
        }
        arrayList2.addAll(arrayList3);
        m2.j(this.f421846m, "fillApplyLinkUserList source: " + source + " applyRealSize: " + this.f421852s.size() + " audienceLinkMicUserList: " + ((d4) this.f421841e.a(d4.class)).f443714w, null);
        this.f421851r.clear();
        this.f421851r.addAll(this.f421852s);
    }

    @Override // xa2.e
    public void m() {
        com.tencent.mm.plugin.finder.live.widget.d0.h(this.f421855y, false, 1, null);
    }

    @Override // xa2.j
    public boolean s() {
        return false;
    }
}
