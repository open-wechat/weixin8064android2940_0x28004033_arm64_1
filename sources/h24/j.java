package h24;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f258557d;

    public j(k kVar) {
        this.f258557d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/album/StoryAlbumItemAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof e24.h) && (lVar = this.f258557d.f258559e) != null) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.story.storage.StoryHistoryInfo");
            lVar.invoke((e24.h) tag);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/album/StoryAlbumItemAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
