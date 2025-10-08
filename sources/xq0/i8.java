package xq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class i8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f426437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MoreTemplateFakeView f426438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426439f;

    public i8(kotlin.jvm.internal.c0 c0Var, MoreTemplateFakeView moreTemplateFakeView, ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426437d = c0Var;
        this.f426438e = moreTemplateFakeView;
        this.f426439f = shootComposingPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout$openMoreTemplatePanel$fakeView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f426437d.f292771d = true;
        this.f426438e.setEnabled(false);
        ir0.n nVar = this.f426439f.D1;
        if (nVar != null) {
            nVar.b();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout$openMoreTemplatePanel$fakeView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
