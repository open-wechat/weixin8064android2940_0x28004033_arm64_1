package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(c75.s0 s0Var) {
        super(0);
        this.f99372d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f99372d.f20431e;
        tw4.u7.makeText(context, context.getString(R.string.f9b), 0).show();
        return oh5.f0.f319900a;
    }
}
