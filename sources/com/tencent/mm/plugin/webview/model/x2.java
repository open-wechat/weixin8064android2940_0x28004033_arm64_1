package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public final class x2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b3 f173129a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a3 f173130b;

    public x2(b3 b3Var, a3 a3Var) {
        this.f173129a = b3Var;
        this.f173130b = a3Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.x3.h(new w2(i16, i17, oVar, this.f173129a, this.f173130b, str));
    }
}
