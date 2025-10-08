package p62;

import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;

/* loaded from: classes6.dex */
public final class j9 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f324866a;

    /* renamed from: b */
    public final /* synthetic */ gb f324867b;

    /* renamed from: c */
    public final /* synthetic */ String f324868c;

    public j9(String str, gb gbVar, String str2) {
        this.f324866a = str;
        this.f324867b = gbVar;
        this.f324868c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f324866a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            lq4.b.f299301a.a(str2 == null ? "" : str2, str, 0);
            p53.z0 z0VarA = p53.s1.a();
            gb gbVar = this.f324867b;
            ((b45.u5) z0VarA).Ba(gbVar.getActivity(), this.f324866a, this.f324868c, 0, "", "", null, new ScanCodeInfo(gbVar.E, 1));
            com.tencent.mm.ui.widget.snackbar.j.b("\u5df2\u53d1\u9001", null, gbVar.getActivity(), null, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
        }
    }
}
