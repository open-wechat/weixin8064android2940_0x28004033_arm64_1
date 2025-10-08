package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes10.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelUI f323442d;

    public t3(ContactLabelUI contactLabelUI) {
        this.f323442d = contactLabelUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactLabelUI contactLabelUI = this.f323442d;
        contactLabelUI.f134815n.f();
        contactLabelUI.hideVKB();
    }
}
