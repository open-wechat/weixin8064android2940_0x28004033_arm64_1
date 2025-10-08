package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.plugin.story.ui.StoryBrowseUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CategoryTipView f194074d;

    public m0(CategoryTipView categoryTipView) {
        this.f194074d = categoryTipView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/CategoryTipView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CategoryTipView categoryTipView = this.f194074d;
        long j16 = categoryTipView.f193406f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < 1000) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/CategoryTipView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        categoryTipView.f193406f = SystemClock.elapsedRealtime();
        if (categoryTipView.c()) {
            StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
            storyPreviewReportStruct.f58013t = storyPreviewReportStruct.b("SessionId", categoryTipView.f193407g, true);
            d24.d.f207630d.f57998e = 6L;
            Context context = categoryTipView.getContext();
            try {
                ArrayList arrayList2 = new ArrayList(new ArrayList());
                int i16 = StoryBrowseUI.f161974i;
                Intent intent = new Intent(context, (Class<?>) StoryBrowseUI.class);
                intent.putExtra("user_list", arrayList2);
                intent.putExtra("delete_when_first_empty", false);
                intent.putExtra("gallery_session_id", (String) null);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent);
                Collections.reverse(arrayList3);
                ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/story/api/LaunchStory", "startStoryBrowse", "(Landroid/content/Context;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/story/api/LaunchStory", "startStoryBrowse", "(Landroid/content/Context;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (ClassNotFoundException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("LaunchStory", e16, "startStoryBrowse failed", new Object[0]);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/CategoryTipView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
