package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostHelperUI f121681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(FinderLivePostHelperUI finderLivePostHelperUI) {
        super(0);
        this.f121681d = finderLivePostHelperUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.assist.f9 f9Var = com.tencent.mm.plugin.finder.assist.i9.f96777f;
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121681d;
        AppCompatActivity context = finderLivePostHelperUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return com.tencent.mm.plugin.finder.assist.f9.a(f9Var, context, finderLivePostHelperUI.getContext().getResources().getString(R.string.f9y), 500L, null, 8, null);
    }
}
