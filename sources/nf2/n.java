package nf2;

import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310871d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f310872e;

    /* renamed from: f */
    public final /* synthetic */ s0 f310873f;

    public n(q qVar, BaseFinderFeed baseFinderFeed, s0 s0Var) {
        this.f310871d = qVar;
        this.f310872e = baseFinderFeed;
        this.f310873f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$updateCommentTotalText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q.n(this.f310871d, this.f310872e, this.f310873f, 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$updateCommentTotalText$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
