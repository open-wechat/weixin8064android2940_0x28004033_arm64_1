package fl3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.c96;

/* loaded from: classes7.dex */
public final class i4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c96 f231388b;

    public i4(RepairerPatchDemoUI repairerPatchDemoUI, c96 c96Var) {
        this.f231387a = repairerPatchDemoUI;
        this.f231388b = c96Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231387a;
        com.tencent.mm.sdk.platformtools.m2.j(repairerPatchDemoUI.e, "onDialogClick %s", Boolean.valueOf(z16));
        if (z16) {
            int i16 = this.f231388b.f396256s;
            repairerPatchDemoUI.getClass();
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49159k42, com.tencent.mm.sdk.platformtools.k2.d(), Integer.valueOf(i16), 1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 28L, 1L, false);
        }
    }
}
