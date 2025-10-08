package i45;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266958d;

    public y(i0 i0Var) {
        this.f266958d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f266958d;
        i0Var.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11140, 0);
        oq4.l.h(i0Var.getActivity(), "pwdgroup", ".ui.FacingCreateChatRoomAllInOneUI");
        ie0.a.h(this, "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
