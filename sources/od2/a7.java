package od2;

/* loaded from: classes9.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f317986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f317987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(d7 d7Var, x4 x4Var, y6 y6Var) {
        super(0);
        this.f317986d = d7Var;
        this.f317987e = x4Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f317986d.getClass();
        StringBuilder sb6 = new StringBuilder();
        x4 x4Var = this.f317987e;
        sb6.append(x4Var.f318683b);
        sb6.append(' ');
        sb6.append(x4Var.f318682a);
        sb6.append(" isDownloading:");
        sb6.append(x4Var.f318691j);
        sb6.append(", progress ");
        sb6.append(x4Var.f318692k);
        sb6.append(", has requested ");
        sb6.append(x4Var.a());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongListAdapter", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
