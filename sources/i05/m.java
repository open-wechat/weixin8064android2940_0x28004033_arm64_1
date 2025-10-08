package i05;

import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMgrUIBase f266036d;

    public m(ContactMgrUIBase contactMgrUIBase) {
        this.f266036d = contactMgrUIBase;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactMgrUIBase contactMgrUIBase = this.f266036d;
        contactMgrUIBase.f194162h.s();
        contactMgrUIBase.Z6();
        contactMgrUIBase.V6();
        contactMgrUIBase.Y6();
    }
}
