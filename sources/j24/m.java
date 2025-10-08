package j24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f276360d;

    public m(p pVar) {
        this.f276360d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f276360d;
        int iB = is4.a.b(pVar.f276380a.getContext(), 112);
        View viewInflate = LayoutInflater.from(pVar.f276380a.getContext()).inflate(R.layout.cx3, (ViewGroup) pVar.f276380a, false);
        pVar.f276386g = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.npp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((ImageView) viewFindViewById).setImageDrawable(gk.e(pVar.f276380a.getContext(), R.raw.close_icon_nor, -1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iB);
        layoutParams.addRule(12, 1);
        pVar.f276380a.addView(viewInflate, layoutParams);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryScrollUpCheck$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryScrollUpCheck$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewInflate.animate().alpha(1.0f).start();
        pVar.f276381b.a1(0, iB, null);
        pVar.f276383d = true;
    }
}
