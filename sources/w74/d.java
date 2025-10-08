package w74;

import android.view.View;
import com.tencent.mm.plugin.ting.membership.view.TingMembershipInfoDialog;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMembershipInfoDialog f389603d;

    public d(TingMembershipInfoDialog tingMembershipInfoDialog) {
        this.f389603d = tingMembershipInfoDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/membership/view/TingMembershipInfoDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TingMembershipInfoDialog tingMembershipInfoDialog = this.f389603d;
        b bVar = tingMembershipInfoDialog.A;
        if (bVar != null && (onClickListener = bVar.f389596f) != null) {
            onClickListener.onClick(view);
        }
        tingMembershipInfoDialog.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/membership/view/TingMembershipInfoDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
