package lb1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;

/* loaded from: classes8.dex */
public final class e2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PhoneNumberManagerUI f297114d;

    public e2(PhoneNumberManagerUI phoneNumberManagerUI) {
        this.f297114d = phoneNumberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = PhoneNumberManagerUI.E;
        PhoneNumberManagerUI phoneNumberManagerUI = this.f297114d;
        phoneNumberManagerUI.L6(true);
        phoneNumberManagerUI.M6();
        return true;
    }
}
