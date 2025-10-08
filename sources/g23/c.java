package g23;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235164d;

    public c(c0 c0Var) {
        this.f235164d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f235164d;
        c0Var.getClass();
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[resetRecommendData]", null);
        c0Var.f235166e.clear();
        c0Var.f235181w = "";
        c0Var.f235178t = "";
        c0Var.f235180v = "";
        c0Var.D3(false);
    }
}
