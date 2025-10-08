package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileUI f341066d;

    public l2(BindMobileUI bindMobileUI) {
        this.f341066d = bindMobileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobileUI bindMobileUI = this.f341066d;
        if (bindMobileUI.f68800f.getText().toString() == null || bindMobileUI.f68800f.getText().toString().length() == 0) {
            co.a.makeText(bindMobileUI, bindMobileUI.getString(R.string.ag6), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        bindMobileUI.f68804m = bindMobileUI.f68803i.getText().toString().trim() + x8.T1(bindMobileUI.f68800f.getText().toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactUI", "do next, send sms to self", null);
        String str = bindMobileUI.f68804m;
        tw4.e1.t(bindMobileUI.getContext(), String.format("%s\n%s", bindMobileUI.getContext().getString(R.string.ahn), str), bindMobileUI.getContext().getString(R.string.ahm), new k2(bindMobileUI, str), null);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
