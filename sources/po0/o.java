package po0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f329162d;

    public o(p pVar) {
        this.f329162d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fj3.u uVar = this.f329162d.f247320a;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
