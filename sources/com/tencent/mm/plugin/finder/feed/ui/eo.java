package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class eo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f104241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f104242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectLocalFileRouterUI f104243f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(int i16, int i17, SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104241d = i16;
        this.f104242e = i17;
        this.f104243f = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f104241d;
        if (i16 == 0 || i16 == -21005) {
            i16 = this.f104242e;
        }
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104243f;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = selectLocalFileRouterUI.f103904e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        selectLocalFileRouterUI.f103904e = null;
        selectLocalFileRouterUI.P6(i16);
        return oh5.f0.f319900a;
    }
}
