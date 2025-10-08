package b72;

import b45.u5;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import p53.s1;
import ph5.c0;

/* loaded from: classes.dex */
public final class f implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12882c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f12883d;

    public f(String str, AnchorMilestoneShareView anchorMilestoneShareView, String str2, di5.p pVar) {
        this.f12880a = str;
        this.f12881b = anchorMilestoneShareView;
        this.f12882c = str2;
        this.f12883d = pVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f12880a;
            if (x8.K0(str2)) {
                return;
            }
            lq4.b.f299301a.a(str2 == null ? "" : str2, str, 0);
            ((u5) s1.a()).ya(this.f12881b.getContext(), this.f12880a, this.f12882c, 0, "", "", null);
            ((PluginMessengerFoundation) n0.c(PluginMessengerFoundation.class)).da().g(str2);
            if (str2 != null) {
                this.f12883d.invoke(0, c0.d(str2));
            }
        }
    }
}
