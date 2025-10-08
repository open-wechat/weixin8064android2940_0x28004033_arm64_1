package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class ko extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SelectLocalFileRouterUI f104491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104491d = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("deleteCacheFile: curUploadingPath=");
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104491d;
        sb6.append(selectLocalFileRouterUI.f103912p);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", sb6.toString(), null);
        if ((selectLocalFileRouterUI.f103912p.length() > 0) && wk5.n0.A(selectLocalFileRouterUI.f103912p, com.tencent.mm.plugin.finder.assist.j9.f96809j, false, 2, null)) {
            com.tencent.mm.vfs.w6.h(selectLocalFileRouterUI.f103912p);
        }
        return oh5.f0.f319900a;
    }
}
