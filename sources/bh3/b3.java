package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;

/* loaded from: classes6.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f15950e;

    public b3(MailWebViewUI mailWebViewUI, int i16) {
        this.f15950e = mailWebViewUI;
        this.f15949d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int width;
        int i16;
        MailWebViewUI mailWebViewUI = this.f15950e;
        View view = (View) mailWebViewUI.f145695e.getParent();
        if (view == null || (i16 = this.f15949d) <= (width = view.getWidth())) {
            return;
        }
        float f16 = width / i16;
        int i17 = 10;
        while (f16 < mailWebViewUI.f145695e.getScale() && i17 - 1 > 0) {
            mailWebViewUI.f145695e.zoomOut();
        }
    }
}
