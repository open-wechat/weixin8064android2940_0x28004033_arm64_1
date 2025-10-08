package r82;

import od2.x4;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f343217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(x4 x4Var) {
        super(0);
        this.f343217d = x4Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        x4 x4Var = this.f343217d;
        sb6.append(x4Var.f318683b);
        sb6.append(' ');
        sb6.append(x4Var.f318682a);
        sb6.append(" isDownloading:");
        sb6.append(x4Var.f318691j);
        sb6.append(", progress ");
        sb6.append(x4Var.f318692k);
        sb6.append(", has requested ");
        sb6.append(x4Var.a());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
