package nc1;

import android.widget.Button;
import android.widget.CompoundButton;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;

/* loaded from: classes8.dex */
public class b implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ AppBrandIDCardShowFrag f309810a;

    public b(AppBrandIDCardShowFrag appBrandIDCardShowFrag) {
        this.f309810a = appBrandIDCardShowFrag;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        Button button = this.f309810a.f84298o;
        if (button != null) {
            button.setEnabled(z16);
        }
    }
}
