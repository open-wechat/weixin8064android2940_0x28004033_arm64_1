package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g0 extends n {
    public final View B;
    public final ya2.p C;
    public final xa2.k D;
    public View E;
    public final va2.p F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, n92.e userInterface, n92.c pluginAbility) {
        super(context, userInterface, pluginAbility);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        View viewFindViewById = w().findViewById(R.id.r9j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.B = viewFindViewById;
        View view = this.E;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        this.F = new va2.p(view, pluginAbility.m(), new e0(pluginAbility), null, new f0(this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorVisitorPkPanelWidget", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicUserInterface;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicLinkPluginAbility;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorVisitorPkPanelWidget", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicUserInterface;Lcom/tencent/mm/plugin/finder/live/mic/api/IMicLinkPluginAbility;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.D = new xa2.k(context, pluginAbility.m(), viewFindViewById, pluginAbility, userInterface, new d0(this));
        View viewW = w();
        View viewFindViewById2 = w().findViewById(R.id.qv7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.C = new ya2.p(viewW, viewFindViewById2, pluginAbility.m(), userInterface);
    }

    @Override // ba2.n, com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        super.m(rootView);
        View viewFindViewById = rootView.findViewById(R.id.qtx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.E = viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        if (y()) {
            this.F.b();
        }
    }

    @Override // ba2.n, com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws Resources.NotFoundException {
        super.u();
        this.C.n();
        this.D.s();
        View view = this.E;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorVisitorPkPanelWidget", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (y()) {
            this.F.f();
        }
    }

    @Override // ba2.n
    public void x() {
        super.x();
        this.D.r("onTimerUpdateData");
        ya2.p pVar = this.C;
        pVar.getClass();
        ah0.v.V(new ya2.l(pVar));
        if (y()) {
            this.F.c();
        }
    }

    public final boolean y() {
        n92.c cVar = this.f13811h;
        return ((zd2.x0) cVar.m().a(zd2.x0.class)).O3() || ((zd2.v0) cVar.m().a(zd2.v0.class)).I;
    }
}
