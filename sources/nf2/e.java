package nf2;

import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f310848d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f310849e;

    /* renamed from: f */
    public final /* synthetic */ s0 f310850f;

    public e(q qVar, BaseFinderFeed baseFinderFeed, s0 s0Var) {
        this.f310848d = qVar;
        this.f310849e = baseFinderFeed;
        this.f310850f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshHotCommentList$openCommentListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q.n(this.f310848d, this.f310849e, this.f310850f, 0L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert$refreshHotCommentList$openCommentListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
