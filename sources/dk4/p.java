package dk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrowserSettingDialogView f212205d;

    public p(BrowserSettingDialogView browserSettingDialogView) {
        this.f212205d = browserSettingDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BrowserSettingDialogView browserSettingDialogView = this.f212205d;
        ak4.b bVar = browserSettingDialogView.f173969m;
        if (bVar != null) {
            a aVar = browserSettingDialogView.f173968i;
            zj4.g gVar = (zj4.g) bVar;
            m2.j("MicroMsg.BrowserChooseController", "BrowserSettingDialog onCancelClick", null);
            if (aVar != null) {
                aVar.setOnDismissListener(new zj4.e(gVar.f445326c));
            }
            if (aVar != null) {
                aVar.dismiss();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
