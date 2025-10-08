package po0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class p extends gj3.c {

    /* renamed from: b */
    public final Context f329164b;

    /* renamed from: c */
    public View f329165c;

    /* renamed from: d */
    public final /* synthetic */ q f329166d;

    public p(q qVar, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f329166d = qVar;
        this.f329164b = context;
    }

    @Override // gj3.c
    public View a() {
        if (this.f329165c == null) {
            n nVar = new n(this.f329166d, this.f329164b);
            this.f329165c = nVar;
            nVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(nVar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nVar.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(nVar, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nVar.setOnClickListener(new o(this));
        }
        return this.f329165c;
    }

    @Override // gj3.c
    public void f(fj3.u layout, float f16, String source) {
        View view;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.f(layout, f16, source);
        View view2 = this.f329165c;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        float borderPeek = layout.getCanPeek() ? layout.getBorderPeek() : layout.getBorderExpand();
        float borderClose = layout.getBorderClose();
        float f17 = (borderClose - f16) / (borderClose - borderPeek);
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (0.0f >= f17) {
            f17 = 0.0f;
        }
        View view3 = this.f329165c;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f17));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (!(f17 == 0.0f) || (view = this.f329165c) == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerDrawerImpl$MovieComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
