package t42;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.qa;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t4 f361221d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f361222e;

    /* renamed from: f */
    public final /* synthetic */ View f361223f;

    /* renamed from: g */
    public final /* synthetic */ String f361224g;

    public s4(t4 t4Var, BaseFinderFeed baseFinderFeed, View view, String str) {
        this.f361221d = t4Var;
        this.f361222e = baseFinderFeed;
        this.f361223f = view;
        this.f361224g = str;
    }

    public static final void a(t4 t4Var, BaseFinderFeed baseFinderFeed, String str, View view) {
        Map map = t4.f361252x;
        int i16 = !t4Var.G(baseFinderFeed) ? 1 : 2;
        com.tencent.mm.sdk.platformtools.m2.j(t4Var.f361253v, "CgiFinderAudienceReserveLiveNotification do op=" + i16, null);
        qp2.j jVarMa = ((f12.a1) ((qa) bv4.n0.c(qa.class))).ma(str, 2, i16, null, 9, baseFinderFeed.getFeedObject().getFeedObject().getId());
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jVarMa.q(context, view.getContext().getResources().getString(R.string.f9y), 500L);
        jVarMa.j().K(new r4(i16, t4Var, baseFinderFeed, view, str));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FeedJumperNextLiveNoticeObserver$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t4 t4Var = this.f361221d;
        kotlinx.coroutines.q2 q2Var = t4Var.f361254w;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        BaseFinderFeed baseFinderFeed = this.f361222e;
        boolean zG = t4Var.G(baseFinderFeed);
        String str = this.f361224g;
        View view2 = this.f361223f;
        if (zG) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view2.getContext(), 1, true);
            i1Var.O1 = true;
            i1Var.f198461i = new o4(view2);
            i1Var.f198469q = new p4(t4Var, baseFinderFeed, str, view2);
            i1Var.u();
        } else {
            a(t4Var, baseFinderFeed, str, view2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FeedJumperNextLiveNoticeObserver$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
