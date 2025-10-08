package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class t0 extends dc2.c {

    /* renamed from: h */
    public final String f22649h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22649h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22649h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        boolean zK = k();
        p8 p8Var = this.f209953a;
        if (zK) {
            return ((zd2.v0) p8Var.c(zd2.v0.class)).A;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        l8 l8Var = p8Var.f22527g;
        if (l8Var != null) {
            l8Var.c();
        }
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean zK = k();
        tb2.e eVar = p8Var.f22517b;
        boolean zA4 = zK ? ((zd2.v0) p8Var.c(zd2.v0.class)).a4() : md2.k4.f304092a.U1(eVar);
        View viewFindViewById = view.findViewById(R.id.hx3);
        if (viewFindViewById != null) {
            s65.a1.h(viewFindViewById, new p0(this));
            int i16 = zA4 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorHonorOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorHonorOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntw, md2.k4.f304092a.W1(eVar));
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new q0(p8Var), new s0(this, view, loadingSwitchBtnG, p8Var, null));
        }
        String string = ((TextView) view.findViewById(R.id.onh)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.hx3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }
}
