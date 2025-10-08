package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import tw4.t6;

/* loaded from: classes10.dex */
public class r3 implements t6 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323423d;

    public r3(ContactLabelUI contactLabelUI) {
        this.f323423d = contactLabelUI;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public void f(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("");
        ContactLabelUI contactLabelUI = this.f323423d;
        MMLabelPanel mMLabelPanel = contactLabelUI.f134815n;
        if (mMLabelPanel != null) {
            mMLabelPanel.p(str);
        }
        ContactLabelUI.M6(contactLabelUI, str);
        if (contactLabelUI.Q6()) {
            contactLabelUI.enableOptionMenu(true);
        }
        if (contactLabelUI.I.contains(str)) {
            contactLabelUI.I.remove(str);
        }
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // tw4.t6
    public void h(String str) throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("");
        ContactLabelUI contactLabelUI = this.f323423d;
        MMLabelPanel mMLabelPanel = contactLabelUI.f134815n;
        if (mMLabelPanel != null) {
            mMLabelPanel.d(str, true);
        }
        contactLabelUI.P6(str, contactLabelUI.F);
        if (contactLabelUI.Q6()) {
            contactLabelUI.enableOptionMenu(true);
        }
        if (contactLabelUI.I.contains(str)) {
            return;
        }
        contactLabelUI.I.add(str);
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
