package dk4;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ph5.n0;
import zj4.x;

/* loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrowserSettingDialogView f212191d;

    /* renamed from: e */
    public final /* synthetic */ n f212192e;

    /* renamed from: f */
    public final /* synthetic */ m f212193f;

    public k(BrowserSettingDialogView browserSettingDialogView, n nVar, m mVar) {
        this.f212191d = browserSettingDialogView;
        this.f212192e = nVar;
        this.f212193f = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo;
        ResolveInfo resolveInfo2;
        ActivityInfo activityInfo2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$BrowserItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f212192e.getAdapterPosition();
        BrowserSettingDialogView browserSettingDialogView = this.f212191d;
        browserSettingDialogView.f173971o = adapterPosition;
        ak4.b bVar = browserSettingDialogView.f173969m;
        m mVar = this.f212193f;
        if (bVar != null) {
            a aVar = browserSettingDialogView.f173968i;
            x xVar = (x) n0.Y(mVar.f212198e, adapterPosition);
            zj4.g gVar = (zj4.g) bVar;
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(aVar != null ? aVar.hashCode() : 0);
            String str = null;
            objArr[1] = xVar != null ? Integer.valueOf(xVar.f445354a) : null;
            objArr[2] = (xVar == null || (resolveInfo2 = xVar.f445355b) == null || (activityInfo2 = resolveInfo2.activityInfo) == null) ? null : activityInfo2.packageName;
            if (xVar != null && (resolveInfo = xVar.f445355b) != null && (activityInfo = resolveInfo.activityInfo) != null) {
                str = activityInfo.name;
            }
            objArr[3] = str;
            m2.j("MicroMsg.BrowserChooseController", "BrowserSettingDialog onBrowserItemClick dialog: %s, itemType: %s, packageName: %s, targetActivity: %s", objArr);
            gVar.f445324a = xVar;
            gVar.f445325b = adapterPosition;
        }
        mVar.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$BrowserItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
