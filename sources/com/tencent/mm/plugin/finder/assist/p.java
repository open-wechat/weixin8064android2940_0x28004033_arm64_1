package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class p implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f96966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96967b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f96968c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f96969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f96970e;

    public p(String str, Context context, j0 j0Var, Intent intent, int i16) {
        this.f96966a = str;
        this.f96967b = context;
        this.f96968c = j0Var;
        this.f96969d = intent;
        this.f96970e = i16;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterChattingUI] ]username=" + this.f96966a + " sessionId=" + sessionId, null);
        ah0.v.V(new o(this.f96967b, this.f96968c, i16, i17, str, sessionId, this.f96969d, this.f96966a, z16, this.f96970e));
    }
}
