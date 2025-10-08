package com.tencent.mm.plugin.webview.modeltools;

import android.content.Context;
import android.webkit.GeolocationPermissions;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f173238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f173239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f173240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f173241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f173242h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ GeolocationPermissions.Callback f173243i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f173244m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f173245n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f173246o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, o0 o0Var, String str, String str2, GeolocationPermissions.Callback callback, String str3, int i16, String str4, Continuation continuation) {
        super(2, continuation);
        this.f173239e = context;
        this.f173240f = o0Var;
        this.f173241g = str;
        this.f173242h = str2;
        this.f173243i = callback;
        this.f173244m = str3;
        this.f173245n = i16;
        this.f173246o = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f173239e, this.f173240f, this.f173241g, this.f173242h, this.f173243i, this.f173244m, this.f173245n, this.f173246o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0153  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
