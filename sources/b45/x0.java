package b45;

import android.view.MenuItem;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class x0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMCreateChatroomUI f12456d;

    public x0(MMCreateChatroomUI mMCreateChatroomUI) {
        this.f12456d = mMCreateChatroomUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16;
        MMCreateChatroomUI mMCreateChatroomUI = this.f12456d;
        if (!mMCreateChatroomUI.f197578J) {
            mMCreateChatroomUI.f197578J = true;
            List listT = mMCreateChatroomUI.G.t();
            Iterator it = ((ArrayList) listT).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                }
                if (com.tencent.mm.storage.d3.d4((String) it.next())) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                mMCreateChatroomUI.n7(((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@chatroom").l("", listT));
            } else {
                mMCreateChatroomUI.n7(((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@im.chatroom").l("", listT));
            }
            if (mMCreateChatroomUI.F == 3) {
                mMCreateChatroomUI.I = true;
                Set set = com.tencent.mm.plugin.fts.ui.m2.f129808a;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13970, 1);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCreateChatroomUI", "Create the chatroom", null);
        return true;
    }
}
