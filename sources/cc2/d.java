package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22145h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22145h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22145h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        md2.k4 k4Var = md2.k4.f304092a;
        p8 p8Var = this.f209953a;
        tb2.e buContext = p8Var.f22517b;
        y62.b9 b9Var = (y62.b9) p8Var.e(y62.b9.class);
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ((zd2.v0) buContext.a(zd2.v0.class)).W4() ? b9Var != null ? b9Var.f430285o : false : ah0.v.y((int) rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L), 65536);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isAiAssistantSwitchEnabled] result = " + zY, null);
        return zY;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        if (l()) {
            View viewFindViewById = view.findViewById(R.id.tbn);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorAiAssistantOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAiAssistantOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById2 = view.findViewById(R.id.tbn);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorAiAssistantOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAiAssistantOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        kotlin.jvm.internal.o.d(view);
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.tys, md2.k4.f304092a.x1(p8Var.f22517b));
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new a(p8Var), new c(this, view, loadingSwitchBtnG, p8Var, null));
        }
        String string = ((TextView) view.findViewById(R.id.f43583u25)).getText().toString();
        View viewFindViewById3 = view.findViewById(R.id.tbn);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        s(string, viewFindViewById3, loadingSwitchBtnG);
    }
}
