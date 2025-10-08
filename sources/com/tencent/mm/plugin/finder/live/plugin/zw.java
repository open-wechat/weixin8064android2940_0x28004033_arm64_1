package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class zw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fx f109336d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw(fx fxVar) {
        super(0);
        this.f109336d = fxVar;
    }

    @Override // di5.a
    public Object invoke() {
        fx fxVar = this.f109336d;
        Context context = fxVar.f106670d;
        fxVar.f106677n = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggd), true, 3, null);
        return oh5.f0.f319900a;
    }
}
