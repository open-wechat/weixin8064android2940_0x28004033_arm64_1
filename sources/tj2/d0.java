package tj2;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b32.k1;
import b32.s1;
import bv4.n0;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import oe2.o1;
import oe2.p1;

/* loaded from: classes3.dex */
public final class d0 implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f365000d;

    /* renamed from: e, reason: collision with root package name */
    public int f365001e;

    /* renamed from: f, reason: collision with root package name */
    public View f365002f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f365003g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f365004h;

    /* renamed from: i, reason: collision with root package name */
    public View f365005i;

    /* renamed from: m, reason: collision with root package name */
    public View f365006m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f365007n;

    /* renamed from: o, reason: collision with root package name */
    public int f365008o;

    public d0(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f365000d = activity;
        this.f365008o = 2;
    }

    public final void a() {
        int i16 = this.f365008o;
        Activity activity = this.f365000d;
        if (i16 == 2) {
            View view = this.f365006m;
            if (view == null) {
                kotlin.jvm.internal.o.o("switchSceneFinderLogo");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "refreshCommentScene", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "refreshCommentScene", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = this.f365003g;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("switchSceneAvatar");
                throw null;
            }
            x05.a.a(imageView, w1.s());
        } else {
            View view2 = this.f365006m;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("switchSceneFinderLogo");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "refreshCommentScene", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "refreshCommentScene", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s1 s1VarB = b32.h.f11556a.b(np2.c.e(activity));
            String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : "";
            p1 p1Var = p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
            ImageView imageView2 = this.f365003g;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("switchSceneAvatar");
                throw null;
            }
            dVarA.c(wVar, imageView2, p1Var.h(o1.f319029h));
        }
        TextView textView = this.f365004h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("switchSceneName");
            throw null;
        }
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String strC = j42.s.c(activity, this.f365008o);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, strC));
    }
}
