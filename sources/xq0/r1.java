package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class r1 implements ki3.r2, View.OnClickListener {

    /* renamed from: d */
    public final View f426671d;

    /* renamed from: e */
    public final WeImageView f426672e;

    /* renamed from: f */
    public final z f426673f;

    /* renamed from: g */
    public volatile boolean f426674g;

    /* renamed from: h */
    public boolean f426675h;

    public r1(View view, WeImageView imageView, z controller) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f426671d = view;
        this.f426672e = imageView;
        this.f426673f = controller;
        view.setOnClickListener(this);
        imageView.setEnableColorFilter(false);
    }

    public final void a(boolean z16) {
        View view = this.f426671d;
        view.setContentDescription(view.getContext().getResources().getString(z16 ? R.string.mcp : R.string.mci));
        this.f426672e.setImageResource(z16 ? R.drawable.cl1 : R.drawable.cl2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/MicMutePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.i7(m7Var, null), 3, null);
        if (this.f426675h) {
            z.b(this.f426673f, !this.f426674g, false, 2, null);
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MicMutePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            z.b(this.f426673f, false, false, 2, null);
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MicMutePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f426671d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MicMutePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/MicMutePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
