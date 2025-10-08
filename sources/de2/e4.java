package de2;

/* loaded from: classes3.dex */
public final class e4 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f210378b;

    public e4(k4 k4Var, String str) {
        this.f210377a = k4Var;
        this.f210378b = str;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        k4 k4Var = this.f210377a;
        String str = k4Var.f210430f;
        StringBuilder sb6 = new StringBuilder("setFocusMicSetting set mic setting success focusUserId:");
        String str2 = this.f210378b;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ((zd2.d4) k4Var.c(zd2.d4.class)).T.f405537f = str2;
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f210377a.f210430f, "setFocusMicSetting set mic setting fail, errType:" + i16 + " errCode:" + i17, null);
    }
}
