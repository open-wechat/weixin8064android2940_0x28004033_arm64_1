package com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui;

import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import xk1.d0;
import xk1.j0;
import xk1.l0;
import xk1.m0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/timeline/preload/ui/TmplWebViewToolUI;", "Lcom/tencent/mm/plugin/webview/ui/tools/WebViewUI;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class TmplWebViewToolUI extends WebViewUI {

    /* renamed from: w3, reason: collision with root package name */
    public static final /* synthetic */ int f89075w3 = 0;

    /* renamed from: u3, reason: collision with root package name */
    public d0 f89080u3;

    /* renamed from: q3, reason: collision with root package name */
    public final String f89076q3 = "MicroMsg.TmplWebViewToolUI";

    /* renamed from: r3, reason: collision with root package name */
    public final long f89077r3 = 800;

    /* renamed from: s3, reason: collision with root package name */
    public final g f89078s3 = h.a(new l0(this));

    /* renamed from: t3, reason: collision with root package name */
    public final g f89079t3 = h.a(new j0(this));

    /* renamed from: v3, reason: collision with root package name */
    public final m0 f89081v3 = new m0(this);

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean E8() {
        return !Z8();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public MMWebView T6() {
        d0 d0Var;
        if (!this.D1 && (d0Var = this.f89080u3) != null) {
            o.d(d0Var);
            return d0Var.f171880a;
        }
        return super.T6();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public c3 U6() {
        d0 d0Var = this.f89080u3;
        return d0Var != null ? d0Var : super.U6();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean U8() {
        return false;
    }

    public final boolean Z8() {
        return ((Boolean) ((n) this.f89079t3).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k8() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewToolUI.k8():void");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        d0 d0Var = this.f89080u3;
        if (d0Var != null) {
            d0Var.M0(this.f89081v3);
        }
        super.onDestroy();
    }
}
