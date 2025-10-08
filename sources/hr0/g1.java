package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import jr0.w7;
import jr0.z7;
import js0.d7;
import js0.m7;

/* loaded from: classes6.dex */
public final class g1 extends xq0.a implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    public final z7 f264445g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f264446h;

    /* renamed from: i, reason: collision with root package name */
    public c4 f264447i;

    /* JADX WARN: Illegal instructions before constructor call */
    public g1(ViewGroup sideToolbar, z7 templateCorePlugin) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        View viewFindViewById = sideToolbar.findViewById(R.id.rei);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264445g = templateCorePlugin;
        this.f426200d.setOnClickListener(this);
    }

    public final void b(boolean z16) {
        this.f264446h = z16;
        int i16 = z16 ? R.drawable.cwx : R.drawable.cww;
        View view = this.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView");
        ((SideBarItemView) view).setImageResource(i16);
        boolean z17 = this.f264446h;
        z7 z7Var = this.f264445g;
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new w7(z7Var, z17, null), 3, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SubtitlePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new d7(m7Var, null), 3, null);
        View view2 = this.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        b(!this.f264446h);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SubtitlePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
