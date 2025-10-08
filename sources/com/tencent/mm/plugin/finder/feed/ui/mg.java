package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class mg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104539d;

    public mg(FinderPostPreviewUI finderPostPreviewUI) {
        this.f104539d = finderPostPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPostPreviewUI finderPostPreviewUI = this.f104539d;
        Intent intent = finderPostPreviewUI.K;
        if (intent != null) {
            finderPostPreviewUI.finish();
            intent.putExtra("KEY_IS_FULLSCREEN", !finderPostPreviewUI.L);
            FinderAtFeedLoader finderAtFeedLoader = finderPostPreviewUI.f103724x;
            if (finderAtFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            j42.z.b(intent, 0, finderAtFeedLoader.getDataList(), null, null);
            Intent intent2 = finderPostPreviewUI.K;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(finderPostPreviewUI, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finderPostPreviewUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(finderPostPreviewUI, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
