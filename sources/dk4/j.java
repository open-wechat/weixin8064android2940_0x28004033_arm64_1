package dk4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import java.util.List;

/* loaded from: classes6.dex */
public final class j extends a {

    /* renamed from: f */
    public BrowserSettingDialogView f212187f;

    /* renamed from: g */
    public ak4.b f212188g;

    /* renamed from: h */
    public List f212189h;

    /* renamed from: i */
    public int f212190i;

    public j(Context context) {
        super(context);
        this.f212190i = -1;
    }

    @Override // dk4.a
    public View w() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BrowserSettingDialogView browserSettingDialogView = new BrowserSettingDialogView(context, null);
        this.f212187f = browserSettingDialogView;
        browserSettingDialogView.f173968i = this;
        BrowserSettingDialogView browserSettingDialogView2 = this.f212187f;
        if (browserSettingDialogView2 != null) {
            browserSettingDialogView2.setBrowserList(this.f212189h);
        }
        BrowserSettingDialogView browserSettingDialogView3 = this.f212187f;
        if (browserSettingDialogView3 != null) {
            browserSettingDialogView3.setSelectedBrowser(this.f212190i);
        }
        BrowserSettingDialogView browserSettingDialogView4 = this.f212187f;
        if (browserSettingDialogView4 != null) {
            browserSettingDialogView4.setBrowserSettingDialogClickListener(this.f212188g);
        }
        BrowserSettingDialogView browserSettingDialogView5 = this.f212187f;
        kotlin.jvm.internal.o.d(browserSettingDialogView5);
        return browserSettingDialogView5;
    }
}
