package cm2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.kj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class w extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.uniComments.d f25232e;

    /* renamed from: f, reason: collision with root package name */
    public final int f25233f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25234g;

    public w(com.tencent.mm.plugin.finder.uniComments.d presenter) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f25232e = presenter;
        this.f25233f = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36464bn);
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36490c9);
        this.f25234g = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36534de);
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43956x;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r43, c75.c r44, int r45, int r46, boolean r47, java.util.List r48) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2114
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cm2.w.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView.setLimitLine(4);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new v(holder));
        View viewN = holder.n(R.id.i0p);
        viewN.setTouchDelegate(new kj(viewN));
        is4.a.f(holder.f20431e, R.dimen.f36506cn);
    }

    public final void n(View view, String str, fm2.d dVar, boolean z16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) view.findViewById(R.id.mvi)).setText(str);
        View viewFindViewById = view.findViewById(R.id.mvf);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.mvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(new l(viewFindViewById, viewFindViewById2, this, dVar, z16));
    }

    public final void o(View view, View view2, boolean z16) {
        if (view != null) {
            view.setBackground(z16 ? view.getResources().getDrawable(R.drawable.b67) : view.getResources().getDrawable(R.drawable.b68));
        }
        if (view2 != null) {
            view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), this.f25233f);
        }
    }

    public final void p(View view, View view2, boolean z16) {
        if (view != null) {
            view.setBackground(z16 ? view.getResources().getDrawable(R.drawable.b6c) : view.getResources().getDrawable(R.drawable.b6d));
        }
        if (view2 != null) {
            view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), this.f25233f);
        }
    }
}
