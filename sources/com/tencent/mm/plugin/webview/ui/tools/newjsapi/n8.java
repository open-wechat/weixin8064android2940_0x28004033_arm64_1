package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes6.dex */
public final class n8 implements bw.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f176268a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bw.m1 f176269b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f176270c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176271d;

    public n8(String str, bw.m1 m1Var, Context context, String str2) {
        this.f176268a = str;
        this.f176269b = m1Var;
        this.f176270c = context;
        this.f176271d = str2;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putCharSequence("override_session_id", this.f176268a);
            ((bw.d0) this.f176269b).Ca(this.f176270c, 15, this.f176271d, false, null, bundle);
        }
    }
}
