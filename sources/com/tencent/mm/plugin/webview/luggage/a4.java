package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes6.dex */
public class a4 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f172109a;

    /* renamed from: b */
    public final /* synthetic */ b4 f172110b;

    public a4(b4 b4Var, Activity activity) {
        this.f172110b = b4Var;
        this.f172109a = activity;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        return this.f172110b.f172117k.a(this.f172109a, i16, i17, intent);
    }
}
