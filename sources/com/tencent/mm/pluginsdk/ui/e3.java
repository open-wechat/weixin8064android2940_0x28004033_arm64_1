package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes3.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f180377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Context context) {
        super(0);
        this.f180377d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf((int) (lk.e(this.f180377d, R.dimen.f36526d7) * 0.9d));
    }
}
