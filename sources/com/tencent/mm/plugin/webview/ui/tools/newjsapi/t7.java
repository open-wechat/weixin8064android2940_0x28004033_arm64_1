package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f176405d;

    /* renamed from: e, reason: collision with root package name */
    public Object f176406e;

    /* renamed from: f, reason: collision with root package name */
    public int f176407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f176408g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176409h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(JSONObject jSONObject, com.tencent.mm.ipcinvoker.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f176408g = jSONObject;
        this.f176409h = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f176408g, this.f176409h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0303  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.t7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
