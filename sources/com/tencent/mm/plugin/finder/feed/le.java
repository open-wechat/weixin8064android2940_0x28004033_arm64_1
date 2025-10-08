package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes9.dex */
public final class le implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f101423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rn0.q f101424b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ze f101425c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f101426d;

    public le(String str, rn0.q qVar, ze zeVar, boolean z16) {
        this.f101423a = str;
        this.f101424b = qVar;
        this.f101425c = zeVar;
        this.f101426d = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f101423a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            ((b45.u5) p53.s1.a()).da(str2, null, rn0.q.t(this.f101424b, null, null), null);
            lq4.b.f299301a.a(str2, str, 0);
            ze zeVar = this.f101425c;
            com.tencent.mm.ui.widget.snackbar.j.b("\u5df2\u53d1\u9001", null, zeVar.getActivity(), null, null);
            oe.a(zeVar, str2, this.f101426d);
        }
    }
}
