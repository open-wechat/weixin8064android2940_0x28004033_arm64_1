package xz0;

import android.database.Cursor;
import com.tencent.mm.autogen.events.GetContactUsernameByMobileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class j0 extends com.tencent.mm.sdk.event.n {
    public j0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetContactUsernameByMobileEvent getContactUsernameByMobileEvent = (GetContactUsernameByMobileEvent) iEvent;
        if (getContactUsernameByMobileEvent instanceof GetContactUsernameByMobileEvent) {
            String str = getContactUsernameByMobileEvent.f51733g.f213764a;
            if (x8.K0(str)) {
                m2.e("MicroMsg.GetUsernameByMobileListener", "hy: mobile number is null", null);
            } else {
                rz0.b bVarAa = nz0.k.aa();
                bVarAa.getClass();
                Cursor cursorA = bVarAa.f350877d.a("select addr_upload2.username from addr_upload2 where addr_upload2.moblie = " + str, null, 2);
                LinkedList linkedList = new LinkedList();
                while (cursorA.moveToNext()) {
                    linkedList.add(cursorA.getString(0));
                }
                cursorA.close();
                String str2 = linkedList.size() == 0 ? "" : (String) linkedList.get(0);
                m2.j("MicroMsg.GetUsernameByMobileListener", "hy: username: %s", str2);
                getContactUsernameByMobileEvent.f51734h.f213833a = str2;
            }
        }
        return false;
    }
}
