package bh3;

import android.text.Editable;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes6.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f16072d;

    public p0(q0 q0Var) {
        this.f16072d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f16072d;
        if (q0Var.f16085c.f145625m.f145670f.isFocused()) {
            return;
        }
        ComposeUI composeUI = q0Var.f16085c;
        if (!composeUI.f145628p.f145670f.isFocused() && composeUI.f145625m.getMailAddrs().size() == 0 && composeUI.f145628p.getMailAddrs().size() == 0) {
            Editable text = composeUI.f145625m.f145670f.getText();
            boolean z16 = true;
            if (text == null || text.toString().length() <= 0) {
                Editable text2 = composeUI.f145628p.f145670f.getText();
                if (text2 != null && text2.toString().length() > 0) {
                    z16 = false;
                }
                if (z16) {
                    composeUI.f145622h.setVisibility(0);
                    composeUI.f145623i.setVisibility(8);
                    composeUI.f145627o.setVisibility(8);
                }
            }
        }
    }
}
