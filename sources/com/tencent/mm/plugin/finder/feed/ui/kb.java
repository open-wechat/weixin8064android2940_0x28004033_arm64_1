package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class kb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSecurityUI f104478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(FinderLivePostSecurityUI finderLivePostSecurityUI) {
        super(0);
        this.f104478d = finderLivePostSecurityUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f104478d.findViewById(R.id.iek);
    }
}
