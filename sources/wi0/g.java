package wi0;

import ah0.v;
import android.widget.ImageView;
import com.tencent.mm.live.core.view.LiveVideoViewCompatCover;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveVideoViewCompatCover f392188d;

    public g(LiveVideoViewCompatCover liveVideoViewCompatCover) {
        this.f392188d = liveVideoViewCompatCover;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveVideoViewCompatCover liveVideoViewCompatCover = this.f392188d;
        ImageView imageView = liveVideoViewCompatCover.f64625d;
        if (imageView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/live/core/view/LiveVideoViewCompatCover$hideCoverImage$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(imageView, "com/tencent/mm/live/core/view/LiveVideoViewCompatCover$hideCoverImage$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(imageView, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView2 = liveVideoViewCompatCover.f64625d;
        if (imageView2 != null) {
            imageView2.setAlpha(0.0f);
        }
        ImageView imageView3 = liveVideoViewCompatCover.f64625d;
        if (imageView3 != null) {
            v.A(imageView3);
        }
    }
}
