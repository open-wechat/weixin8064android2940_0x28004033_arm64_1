package nc1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class w implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309877d;

    public w(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309877d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        PhoneItem phoneItem;
        z31.p pVar;
        int i16 = AppBrandIDCardUI.D;
        AppBrandIDCardUI appBrandIDCardUI = this.f309877d;
        appBrandIDCardUI.M6(17);
        Iterator it = appBrandIDCardUI.f84323z.f441344z.iterator();
        while (true) {
            if (!it.hasNext()) {
                phoneItem = null;
                break;
            }
            phoneItem = (PhoneItem) it.next();
            if (phoneItem.f82310o) {
                break;
            }
        }
        appBrandIDCardUI.B = phoneItem;
        wd1.c0 c0Var = appBrandIDCardUI.f84322y;
        if (c0Var != null && (pVar = appBrandIDCardUI.f84323z) != null) {
            c0Var.c(pVar);
        }
        ((c0) appBrandIDCardUI.C).b();
        return null;
    }
}
