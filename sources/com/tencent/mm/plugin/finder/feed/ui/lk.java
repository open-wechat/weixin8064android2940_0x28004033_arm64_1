package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class lk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f104515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(FinderTestNumFormat finderTestNumFormat) {
        super(0);
        this.f104515d = finderTestNumFormat;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f104515d.getContext().findViewById(R.id.fn_);
    }
}
