package hr0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautifyPanel;
import java.util.ArrayList;
import js0.i2;
import js0.m7;

/* loaded from: classes6.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f264448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xq0.z f264449e;

    public h(c0 c0Var, xq0.z zVar) {
        this.f264448d = c0Var;
        this.f264449e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BeautifyPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new i2(m7Var, null), 3, null);
        c0 c0Var = this.f264448d;
        View view2 = c0Var.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        ((ShootComposingPluginLayout) this.f264449e).a1(false);
        ((BeautifyPanel) c0Var.f264422p.getValue()).a();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BeautifyPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
