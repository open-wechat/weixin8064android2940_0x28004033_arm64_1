package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class db extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSecurityUI f104181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(FinderLivePostSecurityUI finderLivePostSecurityUI) {
        super(0);
        this.f104181d = finderLivePostSecurityUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f104181d.findViewById(R.id.iei);
    }
}
