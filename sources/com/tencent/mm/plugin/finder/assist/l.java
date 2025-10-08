package com.tencent.mm.plugin.finder.assist;

import android.content.Context;

/* loaded from: classes2.dex */
public final class l implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f96849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f96850b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f96851c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f96852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96854f;

    public l(String str, j0 j0Var, Context context, di5.a aVar, String str2, int i16) {
        this.f96849a = str;
        this.f96850b = j0Var;
        this.f96851c = context;
        this.f96852d = aVar;
        this.f96853e = str2;
        this.f96854f = i16;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterChattingUIFromLive] toUsername=" + this.f96849a + " sessionId=" + sessionId, null);
        ah0.v.V(new k(this.f96850b, this.f96851c, i16, i17, str, sessionId, this.f96852d, this.f96853e, this.f96854f, z16));
    }
}
