package od2;

import wq4.sq1;

/* loaded from: classes9.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f318521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f318522e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(y7 y7Var, x4 x4Var, h7 h7Var, sq1 sq1Var) {
        super(0);
        this.f318521d = y7Var;
        this.f318522e = x4Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f318521d.getClass();
        StringBuilder sb6 = new StringBuilder();
        x4 x4Var = this.f318522e;
        sb6.append(x4Var.f318683b);
        sb6.append(' ');
        sb6.append(x4Var.f318682a);
        sb6.append(" isDownloading:");
        sb6.append(x4Var.f318691j);
        sb6.append(", progress ");
        sb6.append(x4Var.f318692k);
        sb6.append(", has requested ");
        sb6.append(x4Var.a());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
