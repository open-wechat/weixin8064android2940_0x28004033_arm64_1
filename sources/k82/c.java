package k82;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f287119a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f287120b;

    /* renamed from: c, reason: collision with root package name */
    public final View f287121c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f287122d;

    /* renamed from: e, reason: collision with root package name */
    public String f287123e;

    public c(Context context, ViewGroup parentRoot) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        this.f287119a = context;
        this.f287120b = parentRoot;
        View viewInflate = LayoutInflater.from(context).inflate(a(), (ViewGroup) null);
        this.f287121c = viewInflate;
        this.f287122d = (ImageView) viewInflate.findViewById(R.id.a4f);
        this.f287123e = "";
    }

    public abstract int a();

    public int b() {
        return is4.a.b(this.f287119a, 4);
    }

    public final void c() {
        View view = this.f287121c;
        if (view.getVisibility() == 0) {
            View view2 = this.f287121c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/BaseGiftWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/BaseGiftWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287120b.removeView(view);
        }
    }

    public void d(ViewGroup attachView, String giftId) {
        kotlin.jvm.internal.o.g(attachView, "attachView");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        this.f287123e = giftId;
        View view = this.f287121c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/BaseGiftWidget", "showWidget", "(Landroid/view/ViewGroup;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/gift/widget/BaseGiftWidget", "showWidget", "(Landroid/view/ViewGroup;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f287121c;
        view2.getViewTreeObserver().addOnPreDrawListener(new b(this, attachView));
        ViewGroup viewGroup = this.f287120b;
        viewGroup.removeView(view2);
        viewGroup.addView(view2);
    }
}
