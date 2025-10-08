package g24;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f235270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x14.a f235271e;

    public o(q qVar, x14.a aVar) {
        this.f235270d = qVar;
        this.f235271e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/adapter/StoryCommentAdapter$StoryCommentViewHolder$onBindOpTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f235270d.f235276f;
        if (pVar != null) {
            pVar.invoke(this.f235271e, Boolean.FALSE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/adapter/StoryCommentAdapter$StoryCommentViewHolder$onBindOpTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
