package com.tencent.mm.plugin.finder.ui.at;

import android.content.Context;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f121215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(0);
        this.f121215d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f121215d);
    }
}
