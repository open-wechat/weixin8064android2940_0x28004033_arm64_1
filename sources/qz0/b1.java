package qz0;

import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f340974d;

    public b1(BindMContactIntroUI bindMContactIntroUI) {
        this.f340974d = bindMContactIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMContactIntroUI bindMContactIntroUI = this.f340974d;
        int iOrdinal = bindMContactIntroUI.f68741o.ordinal();
        if (iOrdinal == 1) {
            rg0.j1.u().d().w(4097, "");
            rg0.j1.u().d().w(6, "");
            bindMContactIntroUI.initView();
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            bindMContactIntroUI.Q6(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
