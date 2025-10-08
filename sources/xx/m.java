package xx;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;

/* loaded from: classes.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f428152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f428153e;

    public m(c0 c0Var, v1 v1Var) {
        this.f428152d = c0Var;
        this.f428153e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/ecs/gift/ui/EcsGiftSendThanksLogicUI$showConfirmDialog$1$1$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f428152d.f292771d = true;
        this.f428153e.o();
        ie0.a.h(this, "com/tencent/mm/feature/ecs/gift/ui/EcsGiftSendThanksLogicUI$showConfirmDialog$1$1$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
