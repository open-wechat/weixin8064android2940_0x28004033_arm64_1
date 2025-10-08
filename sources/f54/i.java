package f54;

import android.view.View;
import c75.s0;
import di5.q;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class i implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f226025d;

    /* renamed from: e */
    public final /* synthetic */ s0 f226026e;

    /* renamed from: f */
    public final /* synthetic */ int f226027f;

    public i(j jVar, s0 s0Var, int i16) {
        this.f226025d = jVar;
        this.f226026e = s0Var;
        this.f226027f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/LikeItemConvert$onBindViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        q qVar = this.f226025d.f226028g;
        if (qVar != null) {
            View itemView = this.f226026e.itemView;
            o.f(itemView, "itemView");
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/convert/like/LikeItemConvert$onBindViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
