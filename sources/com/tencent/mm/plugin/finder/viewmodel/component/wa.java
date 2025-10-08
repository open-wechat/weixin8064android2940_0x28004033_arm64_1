package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class wa extends uz2.k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(Context context, BaseFinderFeed baseFinderFeed) {
        super((AppCompatActivity) context, baseFinderFeed);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
    }

    @Override // w65.d
    public void a(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView nullListener onDrawerTranslation percent:" + f16, null);
    }

    @Override // uz2.k0, w65.d
    public void b() {
        super.b();
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView nullListener onDrawerDetach", null);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView nullListener onDrawerOpen isOpen:" + z16 + " isBegin:" + z17, null);
    }
}
