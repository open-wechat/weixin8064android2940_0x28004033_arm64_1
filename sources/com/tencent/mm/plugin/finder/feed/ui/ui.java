package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class ui extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(FinderSharePostUI finderSharePostUI) {
        super(0);
        this.f104794d = finderSharePostUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f104794d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = finderSharePostUI.f103801r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        finderSharePostUI.finish();
        return oh5.f0.f319900a;
    }
}
