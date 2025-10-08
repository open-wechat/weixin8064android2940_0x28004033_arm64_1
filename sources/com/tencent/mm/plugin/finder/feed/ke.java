package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;

/* loaded from: classes9.dex */
public final class ke implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f101320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ze f101321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f101322c;

    public ke(String str, ze zeVar, boolean z16) {
        this.f101320a = str;
        this.f101321b = zeVar;
        this.f101322c = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f101320a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            float f16 = ze.f105389u1;
            ze zeVar = this.f101321b;
            zeVar.S3();
            ((b45.u5) p53.s1.a()).ya(zeVar.getActivity(), this.f101320a, zeVar.V, 0, "", "", null);
            lq4.b.f299301a.a(str2, str, 0);
            com.tencent.mm.ui.widget.snackbar.j.b("\u5df2\u53d1\u9001", null, zeVar.getActivity(), null, null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
            oe.a(zeVar, str2, this.f101322c);
        }
    }
}
