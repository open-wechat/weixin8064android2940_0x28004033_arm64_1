package i45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f266928d;

    public p(t tVar) {
        this.f266928d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/ImportFromGroupUIC$onCreate$1$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f266928d;
        tVar.getClass();
        Intent intent = new Intent();
        intent.setClassName(tVar.getActivity(), "com.tencent.mm.plugin.label.ui.ContactLabelSelectUI");
        intent.putExtra("privacy_from_select_contact_ui", true);
        intent.putExtra("option_button_wording_res_id", R.string.f46430vn);
        tVar.getActivity().startActivityForResult(intent, 8);
        ie0.a.h(this, "com/tencent/mm/ui/uic/ImportFromGroupUIC$onCreate$1$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
