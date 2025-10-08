package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactIntroUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactIntroUI f340993d;

    public e(BindGoogleContactIntroUI bindGoogleContactIntroUI) {
        this.f340993d = bindGoogleContactIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindGoogleContactIntroUI bindGoogleContactIntroUI = this.f340993d;
        tw4.e1.J(bindGoogleContactIntroUI.getContext(), true, bindGoogleContactIntroUI.getString(R.string.k2d), "", bindGoogleContactIntroUI.getString(R.string.k2c), bindGoogleContactIntroUI.getString(R.string.f46319sg), new c(this), new d(this));
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
