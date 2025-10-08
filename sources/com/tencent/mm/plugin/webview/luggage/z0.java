package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f172684d;

    /* renamed from: e */
    public final /* synthetic */ String f172685e;

    /* renamed from: f */
    public final /* synthetic */ int f172686f;

    /* renamed from: g */
    public final /* synthetic */ int f172687g;

    /* renamed from: h */
    public final /* synthetic */ a1 f172688h;

    public z0(a1 a1Var, int i16, String str, int i17, int i18, String str2) {
        this.f172688h = a1Var;
        this.f172684d = i16;
        this.f172685e = str;
        this.f172686f = i17;
        this.f172687g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f172688h.f172106a;
        e0Var.getClass();
        int i16 = this.f172684d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "onError, reason = %d, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(this.f172686f), Integer.valueOf(this.f172687g));
        if ((i16 == 0 || i16 == 2 || i16 == 8 || i16 == 9) && !e0Var.y(this.f172685e)) {
            e0Var.f172161x.setVisibility(0);
            e0Var.w();
        }
    }
}
