package bh3;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class i2 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f16023d;

    public i2(MailAddrsViewControl mailAddrsViewControl) {
        this.f16023d = mailAddrsViewControl;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5) {
            return true;
        }
        MailAddrsViewControl mailAddrsViewControl = this.f16023d;
        String string = mailAddrsViewControl.f145670f.getEditableText().toString();
        if (string == null || string.length() <= 0) {
            return true;
        }
        mailAddrsViewControl.e(string, false);
        mailAddrsViewControl.a();
        return true;
    }
}
