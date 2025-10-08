package g01;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SafeDeviceListPreference;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SafeDeviceListPreference f234556d;

    public z(SafeDeviceListPreference safeDeviceListPreference) {
        this.f234556d = safeDeviceListPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/SafeDeviceListPreference$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SafeDeviceListPreference safeDeviceListPreference = this.f234556d;
        Context context = safeDeviceListPreference.K;
        String string = safeDeviceListPreference.L.field_online ? context.getString(R.string.i7h) : context.getString(R.string.i7g);
        Context context2 = safeDeviceListPreference.K;
        e1.z(context, string, "", is4.a.r(context2, R.string.i7i), is4.a.r(context2, R.string.sg), new x(safeDeviceListPreference), new y(safeDeviceListPreference)).g(-1).setTextColor(safeDeviceListPreference.f186180d.getResources().getColor(R.color.ac));
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/SafeDeviceListPreference$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
