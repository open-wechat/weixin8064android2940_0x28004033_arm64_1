package m83;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.recyclerview.ScreenThumbLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public final class b1 {

    /* renamed from: a */
    public final Context f303377a;

    /* renamed from: b */
    public final b f303378b;

    /* renamed from: c */
    public final CopyOnWriteArrayList f303379c;

    /* renamed from: d */
    public View f303380d;

    /* renamed from: e */
    public ScreenThumbLayoutManager f303381e;

    /* renamed from: f */
    public p83.e f303382f;

    /* renamed from: g */
    public p83.b f303383g;

    /* renamed from: h */
    public RecyclerView f303384h;

    /* renamed from: i */
    public FrameLayout f303385i;

    /* renamed from: j */
    public y0 f303386j;

    /* renamed from: k */
    public FrameLayout f303387k;

    /* renamed from: l */
    public View f303388l;

    /* renamed from: m */
    public int f303389m;

    /* renamed from: n */
    public int f303390n;

    /* renamed from: o */
    public String f303391o;

    /* renamed from: p */
    public boolean f303392p;

    /* renamed from: q */
    public boolean f303393q;

    /* renamed from: r */
    public int f303394r;

    /* renamed from: s */
    public int f303395s;

    public b1(Context context, b statusManager) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303377a = context;
        this.f303378b = statusManager;
        this.f303379c = new CopyOnWriteArrayList();
        this.f303389m = -1;
        this.f303390n = -1;
        this.f303395s = 3;
    }

    public final void a() {
        FrameLayout frameLayout = this.f303387k;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            y0 y0Var = this.f303386j;
            if (y0Var != null) {
                y0Var.c(this.f303377a, frameLayout);
            }
        }
        b bVar = this.f303378b;
        if (bVar.f() == 90 || bVar.f() == 270) {
            RecyclerView recyclerView = this.f303384h;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(4);
            return;
        }
        RecyclerView recyclerView2 = this.f303384h;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(4);
        }
        View view = this.f303388l;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b() {
        Bundle bundle = new Bundle();
        bundle.putInt("thumb_current_page", this.f303394r);
        this.f303378b.e(a.f303358r, bundle);
    }

    public final void c() {
        FrameLayout frameLayout = this.f303387k;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            y0 y0Var = this.f303386j;
            if (y0Var != null) {
                y0Var.c(this.f303377a, frameLayout);
            }
        }
        y0 y0Var2 = this.f303386j;
        if (y0Var2 != null) {
            y0Var2.d();
        }
        FrameLayout frameLayout2 = this.f303387k;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        FrameLayout frameLayout3 = this.f303385i;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        RecyclerView recyclerView = this.f303384h;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        View view = this.f303388l;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        d(this.f303389m);
    }

    public final void d(int i16) {
        if (this.f303384h == null || i16 < 0 || this.f303390n < 0) {
            return;
        }
        y0 y0Var = this.f303386j;
        if (y0Var != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i16 + 1);
            sb6.append('/');
            sb6.append(this.f303390n);
            y0Var.e(sb6.toString());
        }
        p83.b bVar = this.f303383g;
        if (bVar != null) {
            bVar.f325786i = i16;
            bVar.notifyDataSetChanged();
        }
        ScreenThumbLayoutManager screenThumbLayoutManager = this.f303381e;
        if (screenThumbLayoutManager != null) {
            RecyclerView recyclerView = this.f303384h;
            kotlin.jvm.internal.o.d(recyclerView);
            screenThumbLayoutManager.smoothScrollToPosition(recyclerView, new e3(), i16);
        }
    }
}
