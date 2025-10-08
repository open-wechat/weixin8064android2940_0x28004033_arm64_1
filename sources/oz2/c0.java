package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class c0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323283e;

    public c0(ContactEditLabel contactEditLabel, String str) {
        this.f323282d = contactEditLabel;
        this.f323283e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String username = this.f323283e;
        kotlin.jvm.internal.o.f(username, "$username");
        ContactEditLabel contactEditLabel = this.f323282d;
        com.tencent.mm.sdk.platformtools.m2.j(contactEditLabel.f134716e, "cpan[dealRemoveContact]", null);
        ArrayList arrayList = contactEditLabel.f134726r;
        if (arrayList != null && arrayList.contains(username)) {
            contactEditLabel.f134726r.remove(username);
        }
        ArrayList arrayList2 = contactEditLabel.f134727s;
        if (arrayList2 != null && arrayList2.contains(username)) {
            contactEditLabel.f134730v.add(username);
        }
        HashSet hashSet = contactEditLabel.f134728t;
        if (hashSet != null && hashSet.contains(username)) {
            hashSet.remove(username);
            contactEditLabel.f134729u.remove(username);
        }
        if (!x8.K0(contactEditLabel.f134720i)) {
            contactEditLabel.enableOptionMenu(true);
        }
        q3 q3Var = contactEditLabel.F;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(contactEditLabel.f134718g);
        }
    }
}
