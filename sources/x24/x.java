package x24;

import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;
import dv0.q0;
import nt0.n8;
import tw4.e1;

/* loaded from: classes10.dex */
public class x implements com.tencent.mm.ui.widget.dialog.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f419574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f419575b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsBy3rdUI f419576c;

    public x(InviteFriendsBy3rdUI inviteFriendsBy3rdUI, String str, int i16) {
        this.f419576c = inviteFriendsBy3rdUI;
        this.f419574a = str;
        this.f419575b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.h
    public void a(boolean z16) {
        if (z16) {
            InviteFriendsBy3rdUI inviteFriendsBy3rdUI = this.f419576c;
            EditText editText = inviteFriendsBy3rdUI.f162533o;
            String string = editText == null ? this.f419574a : editText.getText().toString();
            inviteFriendsBy3rdUI.getClass();
            q0 q0Var = new q0(this.f419575b, string);
            inviteFriendsBy3rdUI.f162528g = e1.P(inviteFriendsBy3rdUI, inviteFriendsBy3rdUI.getString(R.string.f46545yv), inviteFriendsBy3rdUI.getString(R.string.f46524yb), true, true, new f0(inviteFriendsBy3rdUI, q0Var));
            n8.e().g(q0Var);
        }
    }
}
