package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126310d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(FinderBulletUIC finderBulletUIC) {
        super(0);
        this.f126310d = finderBulletUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f126310d.I3().findViewById(R.id.g4u);
    }
}
