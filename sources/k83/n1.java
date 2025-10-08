package k83;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f287520a;

    /* renamed from: b, reason: collision with root package name */
    public final View f287521b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f287522c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f287523d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f287524e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f287525f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f287526g;

    public n1(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f287520a = rootView;
        Context context = rootView.getContext();
        this.f287524e = context;
        WeImageView weImageView = (WeImageView) rootView.findViewById(R.id.f42389jx4);
        this.f287522c = weImageView;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.icons_filled_video_call);
        }
        if (weImageView != null) {
            weImageView.setIconColor(Color.parseColor("#07C160"));
        }
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        WeImageView weImageView2 = (WeImageView) rootView.findViewById(R.id.jx5);
        this.f287523d = weImageView2;
        if (weImageView2 != null) {
            weImageView2.setImageResource(R.raw.icons_filled_mike);
        }
        if (weImageView2 != null) {
            kotlin.jvm.internal.o.d(context);
            weImageView2.setIconColor(context.getResources().getColor(R.color.f35342m));
        }
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        View viewFindViewById = rootView.findViewById(R.id.h69);
        this.f287521b = viewFindViewById;
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniStatusLayout", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniStatusLayout", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void a(boolean z16, boolean z17) {
        View view = this.f287521b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniStatusLayout", "setDoubleIcon", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniStatusLayout", "setDoubleIcon", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeImageView weImageView = this.f287523d;
        if (weImageView != null) {
            weImageView.setVisibility(0);
        }
        WeImageView weImageView2 = this.f287522c;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        Context context = this.f287524e;
        if (z16) {
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_mike);
            }
            if (weImageView != null) {
                kotlin.jvm.internal.o.d(context);
                weImageView.setIconColor(context.getResources().getColor(R.color.FG_2));
            }
        } else {
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_mike);
            }
            if (weImageView != null) {
                kotlin.jvm.internal.o.d(context);
                weImageView.setIconColor(context.getResources().getColor(R.color.f35342m));
            }
        }
        if (z17) {
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.icons_filled_video_call);
            }
            if (weImageView2 != null) {
                kotlin.jvm.internal.o.d(context);
                weImageView2.setIconColor(context.getResources().getColor(R.color.f35342m));
                return;
            }
            return;
        }
        if (weImageView2 != null) {
            weImageView2.setImageResource(R.raw.icons_filled_video_call);
        }
        if (weImageView2 != null) {
            kotlin.jvm.internal.o.d(context);
            weImageView2.setIconColor(context.getResources().getColor(R.color.FG_2));
        }
    }
}
