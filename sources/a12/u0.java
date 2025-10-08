package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f538e;

    public u0(FavVideoView favVideoView, boolean z16) {
        this.f538e = favVideoView;
        this.f537d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavVideoView favVideoView = this.f538e;
        String str = favVideoView.f95881d;
        boolean z16 = this.f537d;
        m2.j(str, "VideoPlay: switch video model isVideoPlay %b ", Boolean.valueOf(z16));
        View view = (View) favVideoView.f95884g;
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            favVideoView.f95883f.setVisibility(0);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        favVideoView.f95883f.setVisibility(8);
        favVideoView.f95889o.setVideoTotalTime(favVideoView.f95884g.getDuration() / 1000);
    }
}
