package cm2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.g2;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.ui.kj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class c1 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final g2 f25141e;

    public c1(g2 presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f25141e = presenter;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43958z;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0589  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r45, c75.c r46, int r47, int r48, boolean r49, java.util.List r50) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3115
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cm2.c1.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView.setLimitLine(4);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new z0(holder));
        View viewN = holder.n(R.id.i0p);
        kj kjVar = new kj(viewN);
        viewN.setTouchDelegate(kjVar);
        int iF = is4.a.f(holder.f20431e, R.dimen.f36506cn);
        View viewN2 = holder.n(R.id.a_z);
        if (viewN2 != null) {
            viewN2.post(new a1(viewN2, iF, kjVar));
        }
    }

    public final void n(View view, String str, fm2.i iVar, boolean z16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) view.findViewById(R.id.mvi)).setText(str);
        View viewFindViewById = view.findViewById(R.id.mvf);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.mvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/uniComments/storge/UniFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(new o0(viewFindViewById, viewFindViewById2, this, iVar, z16));
    }
}
