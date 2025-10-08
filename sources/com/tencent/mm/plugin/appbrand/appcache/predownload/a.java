package com.tencent.mm.plugin.appbrand.appcache.predownload;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f71335d;

    /* renamed from: e */
    public Object f71336e;

    /* renamed from: f */
    public Object f71337f;

    /* renamed from: g */
    public Object f71338g;

    /* renamed from: h */
    public int f71339h;

    /* renamed from: i */
    public final /* synthetic */ d f71340i;

    /* renamed from: m */
    public final /* synthetic */ String f71341m;

    /* renamed from: n */
    public final /* synthetic */ o f71342n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, String str, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f71340i = dVar;
        this.f71341m = str;
        this.f71342n = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f71340i, this.f71341m, this.f71342n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0099 -> B:51:0x00a1). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.predownload.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
