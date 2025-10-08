package qu1;

import android.content.ClipData;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class v implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f340224d;

    public v(View view) {
        this.f340224d = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/widget/EmojiSortDragGesture$attach$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getActionMasked() == 0) {
            ClipData clipData = new ClipData("", new String[]{"text/plain"}, new ClipData.Item(""));
            View view2 = this.f340224d;
            view2.startDragAndDrop(clipData, new t(view2), null, 0);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/emoji/ui/widget/EmojiSortDragGesture$attach$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
