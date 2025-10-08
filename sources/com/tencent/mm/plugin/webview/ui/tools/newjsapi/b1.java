package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(gj4.j jVar) {
        super(0);
        this.f175886d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f175886d.f247396a;
        co.a.makeText(context, context.getString(R.string.lau), 0).show();
        return oh5.f0.f319900a;
    }
}
