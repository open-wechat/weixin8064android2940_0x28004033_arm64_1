package cc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k5 extends dc2.c {

    /* renamed from: h */
    public final String f22386h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22386h = "assistant.more.morefunction.like";
    }

    @Override // dc2.e
    public String g() {
        return this.f22386h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return ((zd2.v0) this.f209953a.c(zd2.v0.class)).B;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        boolean zB2 = md2.k4.f304092a.b2(p8Var.f22517b);
        View viewFindViewById = view.findViewById(R.id.hw6);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantLikeOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantLikeOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.ntf, zB2);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new h5(p8Var), new j5(this, p8Var, null));
        }
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.c9r);
    }
}
