package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f133295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f133296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(di5.a aVar, Context context) {
        super(0);
        this.f133295d = aVar;
        this.f133296e = context;
    }

    @Override // di5.a
    public Object invoke() {
        this.f133295d.invoke();
        Toast.makeText(this.f133296e, "\u6267\u884c\u5b8c\u6210", 0).show();
        return oh5.f0.f319900a;
    }
}
