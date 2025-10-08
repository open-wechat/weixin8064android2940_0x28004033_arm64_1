package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class s implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175261e;

    public s(gj4.j jVar, gj4.y2 y2Var) {
        this.f175260d = jVar;
        this.f175261e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        y yVar = y.f175422d;
        gj4.j jVar = this.f175260d;
        gj4.y2 y2Var = this.f175261e;
        kotlin.jvm.internal.o.d(intent);
        y.e(yVar, jVar, y2Var, i16, i17, intent);
    }
}
