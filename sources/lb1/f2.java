package lb1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;

/* loaded from: classes8.dex */
public final class f2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneNumberManagerUI f297135d;

    public f2(PhoneNumberManagerUI phoneNumberManagerUI) {
        this.f297135d = phoneNumberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f297135d.finish();
        return true;
    }
}
