package dg3;

import android.view.View;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f211194d;

    public t(z zVar) {
        this.f211194d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoAuthScopeUIC$initManageBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f211194d;
        if (zVar.f211204f == 1) {
            zVar.f211204f = 2;
            zVar.C3().setText(zVar.getResources().getString(R.string.f46412v5));
        } else {
            zVar.f211204f = 1;
            zVar.C3().setText(zVar.getResources().getString(R.string.f48206g93));
        }
        m2.j("NewBizInfoAuthScopeUIC", "btn state switched =  " + ((Object) zVar.C3().getText()), null);
        c2 adapter = zVar.B3().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoAuthScopeUIC$initManageBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
