package lb1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;

/* loaded from: classes8.dex */
public final class d2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneNumberManagerUI f297108d;

    public d2(PhoneNumberManagerUI phoneNumberManagerUI) {
        this.f297108d = phoneNumberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = PhoneNumberManagerUI.E;
        PhoneNumberManagerUI phoneNumberManagerUI = this.f297108d;
        phoneNumberManagerUI.L6(false);
        phoneNumberManagerUI.M6();
        return true;
    }
}
