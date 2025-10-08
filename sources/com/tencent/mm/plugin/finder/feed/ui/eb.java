package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostSecurityUI f104209d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(FinderLivePostSecurityUI finderLivePostSecurityUI) {
        super(0);
        this.f104209d = finderLivePostSecurityUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f104209d.findViewById(R.id.ieg);
    }
}
