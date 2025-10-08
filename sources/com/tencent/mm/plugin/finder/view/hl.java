package com.tencent.mm.plugin.finder.view;

import android.content.Context;

/* loaded from: classes9.dex */
public final class hl implements v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f124322a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f124323b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f124324c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f124325d;

    public hl(Context context, int i16, long j16, w0 w0Var) {
        this.f124322a = context;
        this.f124323b = i16;
        this.f124324c = j16;
        this.f124325d = w0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        xl.f125343a.d(this.f124322a, this.f124323b, false, nt0.kc.c() - this.f124324c);
        this.f124325d.a();
    }
}
