package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class l2 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f16046d;

    public l2(MailAddrsViewControl mailAddrsViewControl) {
        this.f16046d = mailAddrsViewControl;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        MailAddrsViewControl mailAddrsViewControl = this.f16046d;
        r2 r2Var = mailAddrsViewControl.f145673i;
        if (r2Var != null) {
            q0 q0Var = (q0) r2Var;
            ComposeUI composeUI = q0Var.f16085c;
            composeUI.f145621g.setVisibility(4);
            composeUI.f145626n.setVisibility(4);
            composeUI.f145630q.setVisibility(4);
            q0Var.f16083a.setVisibility(z16 ? 0 : 4);
            int i16 = q0Var.f16084b;
            if ((i16 == 1 || i16 == 2) && !z16) {
                composeUI.f145622h.postDelayed(new p0(q0Var), 10L);
            }
        }
        String string = mailAddrsViewControl.f145670f.getEditableText().toString();
        if (!z16 && string.trim().length() > 0) {
            mailAddrsViewControl.e(string, false);
        }
        View view2 = mailAddrsViewControl.f145675n;
        if (view2 != null && view2.isSelected()) {
            mailAddrsViewControl.f145675n.setSelected(z16);
            mailAddrsViewControl.f145675n = null;
        }
        mailAddrsViewControl.a();
    }
}
