package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class sa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f103137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(MMActivity mMActivity) {
        super(0);
        this.f103137d = mMActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f103137d.getResources().getDimension(R.dimen.f36539dj));
    }
}
