package st2;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f358912d;

    /* renamed from: e, reason: collision with root package name */
    public final long f358913e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f358914f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f358915g;

    /* renamed from: h, reason: collision with root package name */
    public final String f358916h;

    public j(View view, boolean z16, long j16, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 4) != 0 ? 100L : j16;
        aVar = (i16 & 8) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(view, "view");
        this.f358912d = z16;
        this.f358913e = j16;
        this.f358914f = aVar;
        this.f358915g = new WeakReference(view);
        this.f358916h = "MicroMsg.Album.AnimChangeVisibilityTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = (View) this.f358915g.get();
        String str = this.f358916h;
        if (view == null) {
            m2.e(str, "doAnimUpdateViewVisibility: view null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("visible=");
        sb6.append(view.getVisibility() == 0);
        sb6.append(", alpha=");
        sb6.append(view.getAlpha());
        sb6.append(", toShow=");
        boolean z16 = this.f358912d;
        sb6.append(z16);
        sb6.append(", view=");
        sb6.append(view);
        m2.j(str, sb6.toString(), null);
        long j16 = this.f358913e;
        if (!z16) {
            if (view.getVisibility() == 0) {
                view.animate().alpha(0.0f).setDuration(j16).withEndAction(new h(view, this)).start();
                return;
            }
            return;
        }
        if (view.getVisibility() == 0) {
            if (!(view.getAlpha() == 0.0f)) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask", "doAnimUpdateViewVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask", "doAnimUpdateViewVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask", "doAnimUpdateViewVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask", "doAnimUpdateViewVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(j16);
        final di5.a aVar = this.f358914f;
        duration.withEndAction(aVar != null ? new Runnable(aVar) { // from class: st2.i

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f358911d;

            {
                kotlin.jvm.internal.o.g(aVar, "function");
                this.f358911d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f358911d.invoke();
            }
        } : null).start();
    }
}
