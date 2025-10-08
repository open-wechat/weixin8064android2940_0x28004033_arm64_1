package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i60 f106065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b60(i60 i60Var) {
        super(0);
        this.f106065d = i60Var;
    }

    @Override // di5.a
    public Object invoke() {
        i60 i60Var = this.f106065d;
        Context context = i60Var.f106960d;
        i60Var.f106967n = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggd), true, 3, null);
        return oh5.f0.f319900a;
    }
}
