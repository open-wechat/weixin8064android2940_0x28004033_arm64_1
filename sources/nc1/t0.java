package nc1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes8.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardVerifyPwdFrag f309872d;

    public t0(AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag) {
        this.f309872d = appBrandIDCardVerifyPwdFrag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = this.f309872d;
        e1.B(appBrandIDCardVerifyPwdFrag.getContext(), appBrandIDCardVerifyPwdFrag.getString(R.string.mv) + appBrandIDCardVerifyPwdFrag.f84326f.f404824e, appBrandIDCardVerifyPwdFrag.getString(R.string.ms), appBrandIDCardVerifyPwdFrag.getString(R.string.x1), appBrandIDCardVerifyPwdFrag.getString(R.string.sg), false, new r0(this), new s0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
