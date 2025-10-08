package bh3;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f15979d;

    public e2(MailAddrsViewControl mailAddrsViewControl) {
        this.f15979d = mailAddrsViewControl;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MailAddrsViewControl mailAddrsViewControl = this.f15979d;
        mailAddrsViewControl.f145670f.requestFocus();
        ((InputMethodManager) mailAddrsViewControl.getContext().getSystemService("input_method")).toggleSoftInput(0, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
