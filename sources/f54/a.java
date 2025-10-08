package f54;

import android.view.View;
import c75.s0;
import di5.q;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f226006d;

    /* renamed from: e */
    public final /* synthetic */ s0 f226007e;

    /* renamed from: f */
    public final /* synthetic */ int f226008f;

    public a(c cVar, s0 s0Var, int i16) {
        this.f226006d = cVar;
        this.f226007e = s0Var;
        this.f226008f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/CommentHistoryItemConvert$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        q qVar = this.f226006d.f226014g;
        if (qVar != null) {
            View itemView = this.f226007e.itemView;
            o.f(itemView, "itemView");
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/convert/like/CommentHistoryItemConvert$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
