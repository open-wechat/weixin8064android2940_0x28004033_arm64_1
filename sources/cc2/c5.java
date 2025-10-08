package cc2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import pp2.qa;
import x52.nl;

/* loaded from: classes.dex */
public final class c5 extends dc2.c {

    /* renamed from: h */
    public final String f22135h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22135h = "assistant.more.commentmanage.quickreply";
    }

    @Override // dc2.e
    public String g() {
        return this.f22135h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420403a0).getValue()).p()).intValue() == 1;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 moreCommentSettingBottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(moreCommentSettingBottomSheet, "moreCommentSettingBottomSheet");
        View viewFindViewById = moreCommentSettingBottomSheet.f125216f.findViewById(R.id.hwz);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AssistantFastCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AssistantFastCommentOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.L, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new b5(this, p8Var, moreCommentSettingBottomSheet));
        }
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.d71);
    }
}
