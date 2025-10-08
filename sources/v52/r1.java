package v52;

import android.view.View;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class r1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f378623d;

    /* renamed from: e */
    public final /* synthetic */ int f378624e;

    public r1(s1 s1Var, int i16) {
        this.f378623d = s1Var;
        this.f378624e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        FinderLiveRecyclerView finderLiveRecyclerView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/FinderLiveAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f378623d;
        FinderLiveViewCallback finderLiveViewCallback = s1Var.f378642f;
        int i16 = this.f378624e;
        if (finderLiveViewCallback != null && (finderLiveRecyclerView = finderLiveViewCallback.f105652q) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(finderLiveRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/FinderLiveAdapter$onBindViewHolder$3", "onClick", "(Landroid/view/View;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            finderLiveRecyclerView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(finderLiveRecyclerView, "com/tencent/mm/plugin/finder/live/FinderLiveAdapter$onBindViewHolder$3", "onClick", "(Landroid/view/View;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        FinderLiveViewCallback finderLiveViewCallback2 = s1Var.f378642f;
        if (finderLiveViewCallback2 != null) {
            finderLiveViewCallback2.o();
        }
        FinderLiveViewCallback finderLiveViewCallback3 = s1Var.f378642f;
        if (finderLiveViewCallback3 != null) {
            finderLiveViewCallback3.s(false, false);
        }
        FinderLiveViewCallback finderLiveViewCallback4 = s1Var.f378642f;
        if (finderLiveViewCallback4 != null) {
            finderLiveViewCallback4.p(i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/FinderLiveAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
