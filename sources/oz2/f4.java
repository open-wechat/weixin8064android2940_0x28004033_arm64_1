package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t6;

/* loaded from: classes10.dex */
public class f4 implements t6 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323309d;

    public f4(ContactLabelUI contactLabelUI) {
        this.f323309d = contactLabelUI;
    }

    @Override // tw4.t6
    public void a(String str) {
        ContactLabelUI contactLabelUI = this.f323309d;
        MMLabelPanel mMLabelPanel = contactLabelUI.f134820s;
        if (mMLabelPanel != null) {
            mMLabelPanel.s(str, false);
        }
        ContactLabelUI.M6(contactLabelUI, str);
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("");
        if (x8.K0(str)) {
            return;
        }
        ContactLabelUI contactLabelUI = this.f323309d;
        contactLabelUI.f134815n.d(str, true);
        MMLabelPanel mMLabelPanel = contactLabelUI.f134820s;
        if (mMLabelPanel != null) {
            mMLabelPanel.s(str, true);
        }
        contactLabelUI.P6(str, contactLabelUI.F);
    }

    @Override // tw4.t6
    public void f(String str) {
        ContactLabelUI contactLabelUI = this.f323309d;
        contactLabelUI.f134815n.p(str);
        MMLabelPanel mMLabelPanel = contactLabelUI.f134820s;
        if (mMLabelPanel != null) {
            mMLabelPanel.s(str, false);
        }
        ContactLabelUI.M6(contactLabelUI, str);
        if (contactLabelUI.G.contains(str)) {
            contactLabelUI.G.remove(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e2 A[PHI: r11
  0x00e2: PHI (r11v11 android.database.Cursor) = (r11v10 android.database.Cursor), (r11v12 android.database.Cursor) binds: [B:96:0x00e0, B:75:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // tw4.t6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.lang.String r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oz2.f4.g(java.lang.String):void");
    }

    @Override // tw4.t6
    public void h(String str) {
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("");
        ContactLabelUI contactLabelUI = this.f323309d;
        if (z16) {
            contactLabelUI.enableOptionMenu(false);
            contactLabelUI.f134816o.setVisibility(8);
        } else {
            contactLabelUI.enableOptionMenu(true);
            contactLabelUI.f134816o.setVisibility(8);
        }
    }
}
