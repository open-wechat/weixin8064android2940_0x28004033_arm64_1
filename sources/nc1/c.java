package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardShowFrag f309812d;

    public c(AppBrandIDCardShowFrag appBrandIDCardShowFrag) {
        this.f309812d = appBrandIDCardShowFrag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrandIDCardShowFrag", "verifyPayPassword click", null);
        m0 m0Var = this.f309812d.f84290d;
        if (m0Var != null) {
            ((c0) m0Var).b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
