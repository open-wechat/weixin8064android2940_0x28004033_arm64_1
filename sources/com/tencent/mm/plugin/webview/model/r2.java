package com.tencent.mm.plugin.webview.model;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class r2 implements wd1.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f173014a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vi5 f173015b;

    public r2(u2 u2Var, vi5 vi5Var) {
        this.f173014a = u2Var;
        this.f173015b = vi5Var;
    }

    @Override // wd1.j1
    public void a(View v16, wd1.h1 item, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        o55.r rVar = new o55.r(v16.getContext());
        if (i16 == 0) {
            return;
        }
        u2 u2Var = this.f173014a;
        n2 n2Var = new n2(u2Var);
        q2 q2Var = new q2(u2Var, i16, this.f173015b, item);
        int i17 = TouchableLayout.f200170d;
        rVar.g(v16, i16, 0L, n2Var, q2Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
    }
}
