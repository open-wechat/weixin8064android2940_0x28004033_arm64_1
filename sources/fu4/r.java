package fu4;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f233722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f233723e;

    public r(c0 c0Var, v1 v1Var) {
        this.f233722d = c0Var;
        this.f233723e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showRequestPermissionDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f233722d.f292771d = true;
        this.f233723e.o();
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showRequestPermissionDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
