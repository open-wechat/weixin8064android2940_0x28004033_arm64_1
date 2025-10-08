package lb1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberAddUI;

/* loaded from: classes8.dex */
public final class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneNumberAddUI f297103d;

    public c1(PhoneNumberAddUI phoneNumberAddUI) {
        this.f297103d = phoneNumberAddUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f297103d.finish();
        return true;
    }
}
