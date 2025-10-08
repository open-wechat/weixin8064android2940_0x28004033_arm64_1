package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class v4 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ w4 f318637a;

    public v4(w4 w4Var) {
        this.f318637a = w4Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup parent, View view) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ck9, parent, false);
        u4 u4Var = this.f318637a.D;
        kotlin.jvm.internal.o.e(u4Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveHeaderDataItem.HeaderViewHolder");
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.gzf) : null;
        kotlin.jvm.internal.o.e(textView, "null cannot be cast to non-null type android.widget.TextView");
        u4Var.f318609a = textView;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.gzg) : null;
        u4Var.f318610b = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveHeaderDataItem$HeaderViewItem", "inflateView", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveHeaderDataItem$HeaderViewItem", "inflateView", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewInflate != null) {
            viewInflate.setTag(u4Var);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View v16, com.tencent.mm.ui.contact.item.d data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(data, "data");
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b holder, com.tencent.mm.ui.contact.item.d data, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        q10.t tVar = (q10.t) bv4.n0.c(q10.t.class);
        String str = ((w4) data).B;
        TextView textView = ((u4) holder).f318609a;
        ((o10.d0) tVar).getClass();
        com.tencent.mm.plugin.fts.ui.e3.a(str, textView);
    }
}
