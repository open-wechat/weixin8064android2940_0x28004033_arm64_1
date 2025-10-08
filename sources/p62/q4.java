package p62;

import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;

/* loaded from: classes6.dex */
public final class q4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f325080a;

    /* renamed from: b */
    public final /* synthetic */ l8 f325081b;

    /* renamed from: c */
    public final /* synthetic */ String f325082c;

    public q4(String str, l8 l8Var, String str2) {
        this.f325080a = str;
        this.f325081b = l8Var;
        this.f325082c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f325080a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            lq4.b.f299301a.a(str2 == null ? "" : str2, str, 0);
            p53.z0 z0VarA = p53.s1.a();
            l8 l8Var = this.f325081b;
            ((b45.u5) z0VarA).Ba(l8Var.getActivity(), this.f325080a, this.f325082c, 0, "", "", null, new ScanCodeInfo(l8Var.f324938t1, 1));
            com.tencent.mm.ui.widget.snackbar.j.b("\u5df2\u53d1\u9001", null, l8Var.getActivity(), null, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
        }
    }
}
