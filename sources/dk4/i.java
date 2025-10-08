package dk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserChooseDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import zj4.s;

/* loaded from: classes6.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrowserChooseDialogView f212185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f212186e;

    public i(BrowserChooseDialogView browserChooseDialogView, View view) {
        this.f212185d = browserChooseDialogView;
        this.f212186e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserChooseDialogView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BrowserChooseDialogView browserChooseDialogView = this.f212185d;
        ak4.a aVar = browserChooseDialogView.f173960n;
        if (aVar != null) {
            a aVar2 = browserChooseDialogView.f173959m;
            zj4.d dVar = (zj4.d) aVar;
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(aVar2 != null ? aVar2.hashCode() : 0);
            m2.j("MicroMsg.BrowserChooseController", "BrowserDialog onMoreClick dialog: %s", objArr);
            zj4.p pVar = dVar.f445320a;
            if (aVar2 != null) {
                aVar2.setOnDismissListener(new zj4.c(pVar));
            }
            if (aVar2 != null) {
                aVar2.dismiss();
            }
            s.a(pVar.f445338b, 3, pVar.f445340d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserChooseDialogView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
