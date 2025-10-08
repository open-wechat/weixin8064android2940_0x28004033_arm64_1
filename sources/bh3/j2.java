package bh3;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j2 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f16031d;

    public j2(MailAddrsViewControl mailAddrsViewControl) {
        this.f16031d = mailAddrsViewControl;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        String string;
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$5", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        MailAddrsViewControl mailAddrsViewControl = this.f16031d;
        if (i16 == 67 && keyEvent.getAction() == 0) {
            String string2 = mailAddrsViewControl.f145670f.getEditableText().toString();
            if (string2.length() == 0 && (view2 = mailAddrsViewControl.f145675n) != null && view2.isSelected()) {
                mailAddrsViewControl.f((xg3.u) mailAddrsViewControl.f145675n.getTag());
                mailAddrsViewControl.f145675n = null;
                mailAddrsViewControl.a();
            } else if (string2.length() == 0 && mailAddrsViewControl.f145669e.size() > 0) {
                int size = mailAddrsViewControl.f145669e.size() - 1;
                View childAt = mailAddrsViewControl.getChildAt(size);
                if (childAt.isSelected()) {
                    mailAddrsViewControl.f((xg3.u) mailAddrsViewControl.f145669e.get(size));
                    mailAddrsViewControl.a();
                } else {
                    childAt.setSelected(true);
                }
            }
        } else if (i16 == 66 && keyEvent.getAction() == 0 && (string = mailAddrsViewControl.f145670f.getEditableText().toString()) != null && string.length() > 0) {
            mailAddrsViewControl.e(string, true);
            mailAddrsViewControl.a();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$5", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
