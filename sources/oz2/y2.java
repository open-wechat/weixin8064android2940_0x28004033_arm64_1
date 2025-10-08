package oz2;

import android.content.res.Resources;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t6;

/* loaded from: classes10.dex */
public class y2 implements t6 {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323485d;

    public y2(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323485d = contactLabelSelectUI;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("");
    }

    @Override // tw4.t6
    public void f(String str) throws Resources.NotFoundException, NumberFormatException {
        ContactLabelSelectUI contactLabelSelectUI = this.f323485d;
        String str2 = (String) contactLabelSelectUI.I.get(str);
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Label.ContactLabelSelectUI", "onTagUnSelected:get id failed, name=%s", str);
        } else {
            ContactLabelSelectUI.M6(contactLabelSelectUI, str2, true);
        }
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // tw4.t6
    public void h(String str) {
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("");
    }
}
