package com.tencent.mm.plugin.webview.modeltools;

import android.content.Context;
import android.webkit.PermissionRequest;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f173250d;

    /* renamed from: e, reason: collision with root package name */
    public Object f173251e;

    /* renamed from: f, reason: collision with root package name */
    public Object f173252f;

    /* renamed from: g, reason: collision with root package name */
    public int f173253g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f173254h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String[] f173255i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f173256m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o0 f173257n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f173258o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ PermissionRequest f173259p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f173260q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(kotlin.jvm.internal.h0 h0Var, String[] strArr, Context context, o0 o0Var, kotlin.jvm.internal.h0 h0Var2, PermissionRequest permissionRequest, String str, Continuation continuation) {
        super(2, continuation);
        this.f173254h = h0Var;
        this.f173255i = strArr;
        this.f173256m = context;
        this.f173257n = o0Var;
        this.f173258o = h0Var2;
        this.f173259p = permissionRequest;
        this.f173260q = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f173254h, this.f173255i, this.f173256m, this.f173257n, this.f173258o, this.f173259p, this.f173260q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
