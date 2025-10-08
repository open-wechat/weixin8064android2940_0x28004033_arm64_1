package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f103963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        super(0);
        this.f103963d = finderLiveCreateVisitorModeUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        tw4.u7.makeText(this.f103963d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dbk), 0).show();
        return oh5.f0.f319900a;
    }
}
