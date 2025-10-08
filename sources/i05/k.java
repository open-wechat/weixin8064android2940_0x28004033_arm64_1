package i05;

import com.tencent.mm.R;
import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public class k implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMgrUIBase f266032d;

    public k(ContactMgrUIBase contactMgrUIBase) {
        this.f266032d = contactMgrUIBase;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        ContactMgrUIBase contactMgrUIBase = this.f266032d;
        g4Var.g(0, contactMgrUIBase.getString(R.string.f45849e7), R.drawable.f38147c14);
        g4Var.g(1, contactMgrUIBase.getString(R.string.hl_), R.drawable.f38147c14);
        g4Var.g(2, contactMgrUIBase.getString(R.string.f45848e6), R.drawable.f38147c14);
    }
}
