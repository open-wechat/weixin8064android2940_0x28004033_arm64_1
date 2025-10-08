package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x4 extends dc2.c {

    /* renamed from: h */
    public final String f22782h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22782h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22782h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return ((zd2.v0) this.f209953a.c(zd2.v0.class)).K;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        View viewFindViewById = view.findViewById(R.id.ra4);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantDataPanelOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantDataPanelOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.rba, md2.k4.f304092a.I1(p8Var.f22517b));
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new u4(p8Var), new w4(this, view, loadingSwitchBtnG, p8Var, null));
        }
        String string = ((TextView) view.findViewById(R.id.rbp)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.ra4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }
}
