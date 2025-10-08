package dk4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserChooseDialogView;
import java.util.List;

/* loaded from: classes6.dex */
public final class b extends a {

    /* renamed from: f */
    public List f212164f;

    /* renamed from: g */
    public BrowserChooseDialogView f212165g;

    /* renamed from: h */
    public ak4.a f212166h;

    /* renamed from: i */
    public boolean f212167i;

    @Override // dk4.a
    public View w() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BrowserChooseDialogView browserChooseDialogView = new BrowserChooseDialogView(context, null);
        this.f212165g = browserChooseDialogView;
        browserChooseDialogView.f173959m = this;
        BrowserChooseDialogView browserChooseDialogView2 = this.f212165g;
        if (browserChooseDialogView2 != null) {
            browserChooseDialogView2.setBrowserClickListener(this.f212166h);
        }
        BrowserChooseDialogView browserChooseDialogView3 = this.f212165g;
        if (browserChooseDialogView3 != null) {
            browserChooseDialogView3.setBrowserList(this.f212164f);
        }
        BrowserChooseDialogView browserChooseDialogView4 = this.f212165g;
        if (browserChooseDialogView4 != null) {
            browserChooseDialogView4.setShowBrowserSettingEntry(this.f212167i);
        }
        BrowserChooseDialogView browserChooseDialogView5 = this.f212165g;
        kotlin.jvm.internal.o.d(browserChooseDialogView5);
        return browserChooseDialogView5;
    }
}
