package dk4;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserChooseDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import zj4.r;
import zj4.x;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f212171d;

    /* renamed from: e */
    public final /* synthetic */ BrowserChooseDialogView f212172e;

    /* renamed from: f */
    public final /* synthetic */ int f212173f;

    public d(x xVar, BrowserChooseDialogView browserChooseDialogView, int i16) {
        this.f212171d = xVar;
        this.f212172e = browserChooseDialogView;
        this.f212173f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BrowserChooseDialogView browserChooseDialogView;
        ak4.a aVar;
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserChooseDialogView$BrowserItemAdapter$updateDisplayIcon$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f212171d;
        if (xVar.f445355b != null && (aVar = (browserChooseDialogView = this.f212172e).f173960n) != null) {
            a aVar2 = browserChooseDialogView.f173959m;
            zj4.d dVar = (zj4.d) aVar;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(aVar2 != null ? aVar2.hashCode() : 0);
            ResolveInfo resolveInfo = xVar.f445355b;
            objArr[1] = (resolveInfo == null || (activityInfo2 = resolveInfo.activityInfo) == null) ? null : activityInfo2.packageName;
            objArr[2] = (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) ? null : activityInfo.name;
            m2.j("MicroMsg.BrowserChooseController", "BrowserDialog onBrowserItemClick dialog: %s, packageName: %s, targetActivity: %s", objArr);
            zj4.p pVar = dVar.f445320a;
            if (aVar2 != null) {
                aVar2.setOnDismissListener(new zj4.a(pVar));
            }
            if (aVar2 != null) {
                aVar2.dismiss();
            }
            r.e(((BrowserChooseUI) pVar.f445337a).getContext(), (Intent) ((BrowserChooseUI) pVar.f445337a).getIntent().getParcelableExtra("targetintent"), xVar.f445355b);
            long j16 = pVar.f445338b;
            int i16 = pVar.f445340d;
            ResolveInfo resolveInfo2 = xVar.f445355b;
            if (resolveInfo2 != null) {
                g0 g0Var = g0.INSTANCE;
                Object[] objArr2 = new Object[6];
                objArr2[0] = 2;
                objArr2[1] = Integer.valueOf(this.f212173f);
                objArr2[2] = 0;
                ActivityInfo activityInfo3 = resolveInfo2.activityInfo;
                String str = activityInfo3 != null ? activityInfo3.packageName : null;
                if (str == null) {
                    str = "";
                }
                objArr2[3] = str;
                objArr2[4] = Integer.valueOf(i16);
                objArr2[5] = Long.valueOf(j16);
                g0Var.c(21454, objArr2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserChooseDialogView$BrowserItemAdapter$updateDisplayIcon$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
