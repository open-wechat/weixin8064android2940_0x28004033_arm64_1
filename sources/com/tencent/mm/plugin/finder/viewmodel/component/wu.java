package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;

/* loaded from: classes9.dex */
public final class wu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ av f128226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(av avVar) {
        super(0);
        this.f128226d = avVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f128226d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI");
        return (FinderPoiRelateListUI) context;
    }
}
