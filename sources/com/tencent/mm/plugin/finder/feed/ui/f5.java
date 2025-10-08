package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGameSelectUI f104250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(FinderGameSelectUI finderGameSelectUI) {
        super(0);
        this.f104250d = finderGameSelectUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f104250d.findViewById(R.id.gop);
    }
}
