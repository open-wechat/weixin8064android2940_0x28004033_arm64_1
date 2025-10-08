package dk4;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import zj4.x;

/* loaded from: classes6.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrowserSettingDialogView f212206d;

    public q(BrowserSettingDialogView browserSettingDialogView) {
        this.f212206d = browserSettingDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$initConfirmButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BrowserSettingDialogView browserSettingDialogView = this.f212206d;
        ak4.b bVar = browserSettingDialogView.f173969m;
        if (bVar != null) {
            a aVar = browserSettingDialogView.f173968i;
            zj4.g gVar = (zj4.g) bVar;
            Object[] objArr = new Object[2];
            x xVar = gVar.f445324a;
            String str = null;
            int i16 = 0;
            objArr[0] = (xVar == null || (resolveInfo = xVar.f445355b) == null || (activityInfo3 = resolveInfo.activityInfo) == null) ? null : activityInfo3.packageName;
            objArr[1] = xVar != null ? Integer.valueOf(xVar.f445354a) : null;
            m2.j("MicroMsg.BrowserChooseController", "BrowserSettingDialog onConfirmClick selected: %s, itemType: %s", objArr);
            x xVar2 = gVar.f445324a;
            if (xVar2 == null) {
                m2.e("MicroMsg.BrowserChooseController", "BrowserSettingDialog selectedInfo is null", null);
            } else {
                ck4.a aVar2 = ck4.a.f24602a;
                int i17 = xVar2.f445354a;
                if (i17 == 1) {
                    ResolveInfo resolveInfo2 = xVar2.f445355b;
                    String str2 = (resolveInfo2 == null || (activityInfo2 = resolveInfo2.activityInfo) == null) ? null : activityInfo2.packageName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    aVar2.a(str2);
                } else if (i17 == 2) {
                    aVar2.a("");
                }
                zj4.p pVar = gVar.f445326c;
                if (aVar != null) {
                    aVar.setOnDismissListener(new zj4.f(pVar, gVar));
                }
                if (aVar != null) {
                    aVar.dismiss();
                }
                long j16 = pVar.f445338b;
                x xVar3 = gVar.f445324a;
                int i18 = pVar.f445340d;
                int i19 = gVar.f445325b;
                if (xVar3 != null) {
                    int i26 = xVar3.f445354a;
                    if (i26 == 1) {
                        i16 = 1;
                    } else if (i26 == 2) {
                        i16 = 2;
                    }
                    ResolveInfo resolveInfo3 = xVar3.f445355b;
                    if (resolveInfo3 != null && (activityInfo = resolveInfo3.activityInfo) != null) {
                        str = activityInfo.packageName;
                    }
                    g0.INSTANCE.c(21458, 2, Integer.valueOf(i16), str == null ? "" : str, Integer.valueOf(i18), Integer.valueOf(i19), Long.valueOf(j16));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView$initConfirmButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
