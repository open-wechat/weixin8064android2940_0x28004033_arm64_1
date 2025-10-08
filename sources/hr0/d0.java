package hr0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f264424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xq0.z f264425e;

    public d0(e0 e0Var, xq0.z zVar) {
        this.f264424d = e0Var;
        this.f264425e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/CameraSwitchPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f264424d.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        ((ShootComposingPluginLayout) this.f264425e).W0(!this.f264424d.f264431g);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/CameraSwitchPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
