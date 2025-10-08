package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class gb0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb0 f106729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(pb0 pb0Var) {
        super(0);
        this.f106729d = pb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3("FinderLiveTopCommentPlugin", new fb0(this.f106729d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
