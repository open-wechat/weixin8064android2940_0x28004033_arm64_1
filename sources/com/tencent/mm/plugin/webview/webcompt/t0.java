package com.tencent.mm.plugin.webview.webcompt;

import kotlin.coroutines.Continuation;
import qo4.i2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f177724d;

    /* renamed from: e, reason: collision with root package name */
    public Object f177725e;

    /* renamed from: f, reason: collision with root package name */
    public Object f177726f;

    /* renamed from: g, reason: collision with root package name */
    public Object f177727g;

    /* renamed from: h, reason: collision with root package name */
    public Object f177728h;

    /* renamed from: i, reason: collision with root package name */
    public int f177729i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f177730m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f177731n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f1 f177732o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i2 f177733p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ zr3 f177734q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f177735r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f177736s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f177737t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f177738u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(boolean z16, f1 f1Var, i2 i2Var, zr3 zr3Var, String str, String str2, String str3, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f177731n = z16;
        this.f177732o = f1Var;
        this.f177733p = i2Var;
        this.f177734q = zr3Var;
        this.f177735r = str;
        this.f177736s = str2;
        this.f177737t = str3;
        this.f177738u = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t0 t0Var = new t0(this.f177731n, this.f177732o, this.f177733p, this.f177734q, this.f177735r, this.f177736s, this.f177737t, this.f177738u, continuation);
        t0Var.f177730m = obj;
        return t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04ff A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.webcompt.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
