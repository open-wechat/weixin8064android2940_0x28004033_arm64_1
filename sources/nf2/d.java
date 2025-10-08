package nf2;

import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310845d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f310846e;

    /* renamed from: f */
    public final /* synthetic */ s0 f310847f;

    public d(q qVar, BaseFinderFeed baseFinderFeed, s0 s0Var) {
        this.f310845d = qVar;
        this.f310846e = baseFinderFeed;
        this.f310847f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshCommentCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q.n(this.f310845d, this.f310846e, this.f310847f, 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshCommentCount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
