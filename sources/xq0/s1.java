package xq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f426694d;

    public s1(w1 w1Var) {
        this.f426694d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ShootComposingPluginLayout) this.f426694d.f426793g).M0();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
