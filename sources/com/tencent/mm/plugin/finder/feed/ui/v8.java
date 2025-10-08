package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f104814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104815f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI, int i16, String str) {
        super(0);
        this.f104813d = finderLiveCreateVisitorModeUI;
        this.f104814e = i16;
        this.f104815f = str;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int i16 = FinderLiveCreateVisitorModeUI.P;
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104813d;
        boolean z16 = true;
        finderLiveCreateVisitorModeUI.V6(true);
        if (this.f104814e == -200066) {
            String string = this.f104815f;
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dbk);
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(finderLiveCreateVisitorModeUI.getContext());
            r1Var.g(string);
            String string2 = finderLiveCreateVisitorModeUI.getContext().getResources().getString(R.string.d3z);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            r1Var.n(string2);
            r1Var.l(new h9(finderLiveCreateVisitorModeUI));
            r1Var.o();
        } else {
            tw4.u7.makeText(finderLiveCreateVisitorModeUI, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dbk), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
