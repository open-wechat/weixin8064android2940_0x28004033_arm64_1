package i05;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.ContactMgrOnlyChatUI;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class i extends y {

    /* renamed from: s */
    public final /* synthetic */ ContactMgrOnlyChatUI f266028s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ContactMgrOnlyChatUI contactMgrOnlyChatUI, k4 k4Var) {
        super(contactMgrOnlyChatUI, k4Var);
        this.f266028s = contactMgrOnlyChatUI;
    }

    @Override // i05.y, com.tencent.mm.ui.contact.z4
    public void s() {
        super.s();
        j1.i();
        Cursor cursorU = ((u1) ((i3) j1.s(i3.class))).fa().U(null, this.f266068q, "@social.black.android", "", this.f194328m);
        ContactMgrOnlyChatUI contactMgrOnlyChatUI = this.f266028s;
        contactMgrOnlyChatUI.f194159e.clear();
        if (cursorU != null) {
            for (int i16 = 0; cursorU.moveToPosition(i16); i16++) {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorU);
                contactMgrOnlyChatUI.f194159e.add(d3Var.h1());
            }
        }
        cursorU.close();
    }

    @Override // i05.y
    public String v() {
        return "@social.black.android";
    }
}
