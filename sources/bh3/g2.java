package bh3;

import android.widget.Button;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class g2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Button f16002d;

    /* renamed from: e */
    public final /* synthetic */ MailAddrsViewControl f16003e;

    public g2(MailAddrsViewControl mailAddrsViewControl, Button button) {
        this.f16003e = mailAddrsViewControl;
        this.f16002d = button;
    }

    @Override // java.lang.Runnable
    public void run() {
        Button button = this.f16002d;
        button.invalidate();
        button.setOnTouchListener(new f2(this));
        MailAddrsViewControl mailAddrsViewControl = this.f16003e;
        mailAddrsViewControl.a();
        mailAddrsViewControl.invalidate();
    }
}
