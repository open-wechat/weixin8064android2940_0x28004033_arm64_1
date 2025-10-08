package m83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a */
    public final Context f303423a;

    /* renamed from: b */
    public WeImageView f303424b;

    /* renamed from: c */
    public View f303425c;

    /* renamed from: d */
    public q3 f303426d;

    /* renamed from: e */
    public View f303427e;

    /* renamed from: f */
    public TextView f303428f;

    /* renamed from: g */
    public WeImageView f303429g;

    /* renamed from: h */
    public boolean f303430h;

    /* renamed from: i */
    public RelativeLayout f303431i;

    /* renamed from: j */
    public View f303432j;

    /* renamed from: k */
    public final Runnable f303433k;

    public g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f303423a = context;
        this.f303433k = new f(this);
    }

    public final void a(RelativeLayout rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f303432j = rootView;
        View viewInflate = LayoutInflater.from(this.f303423a).inflate(R.layout.ci4, rootView);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        this.f303431i = relativeLayout;
        WeImageView weImageView = (WeImageView) relativeLayout.findViewById(R.id.mbf);
        this.f303424b = weImageView;
        if (weImageView != null) {
            weImageView.setImageDrawable(gk.e(rootView.getContext(), R.raw.icons_filled_board, -1));
        }
        WeImageView weImageView2 = this.f303424b;
        if (weImageView2 != null) {
            weImageView2.setIconColor(-1);
        }
        RelativeLayout relativeLayout2 = this.f303431i;
        this.f303425c = relativeLayout2 != null ? relativeLayout2.findViewById(R.id.mbg) : null;
        RelativeLayout relativeLayout3 = this.f303431i;
        View viewFindViewById = relativeLayout3 != null ? relativeLayout3.findViewById(R.id.jwq) : null;
        this.f303427e = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(gk.e(rootView.getContext(), R.drawable.aqf, rootView.getContext().getResources().getColor(R.color.g)));
        }
        View view = this.f303427e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "getNavLayout", "(Landroid/widget/RelativeLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "getNavLayout", "(Landroid/widget/RelativeLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RelativeLayout relativeLayout4 = this.f303431i;
        this.f303428f = relativeLayout4 != null ? (TextView) relativeLayout4.findViewById(R.id.mbh) : null;
        RelativeLayout relativeLayout5 = this.f303431i;
        WeImageView weImageView3 = relativeLayout5 != null ? (WeImageView) relativeLayout5.findViewById(R.id.jwy) : null;
        this.f303429g = weImageView3;
        if (weImageView3 == null) {
            return;
        }
        weImageView3.setVisibility(8);
    }

    public final void b() {
        q3 q3Var = this.f303426d;
        if (q3Var != null) {
            q3Var.removeCallbacks(this.f303433k);
        }
        q3 q3Var2 = this.f303426d;
        if (q3Var2 != null) {
            q3Var2.removeCallbacksAndMessages(null);
        }
        q3 q3Var3 = this.f303426d;
        if (q3Var3 != null) {
            q3Var3.quitSafely();
        }
        View view = this.f303425c;
        if (view != null) {
            view.clearAnimation();
        }
        WeImageView weImageView = this.f303424b;
        if (weImageView != null) {
            weImageView.clearAnimation();
        }
        c(0);
        this.f303430h = true;
        WeImageView weImageView2 = this.f303424b;
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        View view2 = this.f303425c;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "reachAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "reachAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f303428f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void c(int i16) {
        m2.j("MicroMsg.ScreenAvatarNavAnimatorUI", "showScreenIconAvatar " + i16, null);
        View view = this.f303432j;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeImageView weImageView = this.f303429g;
        Context context = this.f303423a;
        if (weImageView != null) {
            weImageView.setImageDrawable(gk.e(context, R.raw.icons_filled_board, context.getResources().getColor(R.color.an)));
        }
        WeImageView weImageView2 = this.f303429g;
        if (weImageView2 != null) {
            weImageView2.setIconColor(context.getResources().getColor(R.color.an));
        }
        WeImageView weImageView3 = this.f303429g;
        if (weImageView3 != null) {
            weImageView3.setVisibility(i16);
        }
        View view2 = this.f303427e;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeImageView weImageView4 = this.f303424b;
        if (weImageView4 != null) {
            weImageView4.setVisibility(8);
        }
        View view3 = this.f303425c;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenAvatarNavAnimatorUI", "showScreenIconAvatar", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f303428f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
