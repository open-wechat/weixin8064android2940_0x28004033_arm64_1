package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.autogen.events.MusicPostSelectEvent;

/* loaded from: classes2.dex */
public final class fo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f104285d;

    /* renamed from: e */
    public final /* synthetic */ SelectLocalFileRouterUI f104286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(String str, SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104285d = str;
        this.f104286e = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        MusicPostSelectEvent musicPostSelectEvent = new MusicPostSelectEvent();
        dl.jk jkVar = musicPostSelectEvent.f51858g;
        jkVar.f213282a = this.f104285d;
        jkVar.f213284c = false;
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104286e;
        jkVar.f213286e = (int) (selectLocalFileRouterUI.f103908i / 1000);
        jkVar.f213287f = (int) selectLocalFileRouterUI.f103909m;
        musicPostSelectEvent.e();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = selectLocalFileRouterUI.f103904e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        selectLocalFileRouterUI.f103904e = null;
        selectLocalFileRouterUI.finish();
        return oh5.f0.f319900a;
    }
}
