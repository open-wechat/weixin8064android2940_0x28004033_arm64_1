package od2;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import qb2.ee;

/* loaded from: classes3.dex */
public abstract class p1 {
    public static final void a(TextView textView, ee songItem) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        kotlin.jvm.internal.o.g(songItem, "songItem");
        int i16 = songItem.f334319i;
        if (i16 == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setTextColor(textView.getContext().getColor(R.color.FG_2));
            textView.setText(textView.getContext().getText(R.string.lri));
            return;
        }
        if (i16 != 2) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(textView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText("");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(textView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapterKt", "updateAuditStatus", "(Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/live/model/SongItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setTextColor(textView.getContext().getColor(R.color.Red_100));
        textView.setText(textView.getContext().getText(R.string.lkw));
    }
}
