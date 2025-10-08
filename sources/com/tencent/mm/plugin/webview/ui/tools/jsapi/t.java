package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public final class t implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175294b;

    public t(gj4.j jVar, gj4.y2 y2Var) {
        this.f175293a = jVar;
        this.f175294b = y2Var;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) {
        y yVar = y.f175422d;
        gj4.j jVar = this.f175293a;
        gj4.y2 y2Var = this.f175294b;
        kotlin.jvm.internal.o.d(intent);
        y.e(yVar, jVar, y2Var, i16, i17, intent);
    }
}
