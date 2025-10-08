package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import wq4.jy6;

/* loaded from: classes10.dex */
public final class h1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f220981a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220982b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ jy6 f220983c;

    public h1(com.tencent.mm.ui.widget.dialog.o3 o3Var, WeCoinEncashView weCoinEncashView, jy6 jy6Var) {
        this.f220981a = o3Var;
        this.f220982b = weCoinEncashView;
        this.f220983c = jy6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "click disagree ", null);
        this.f220981a.z();
        WeCoinEncashView weCoinEncashView = this.f220982b;
        String str = weCoinEncashView.f169146u;
        if (str != null) {
            df4.n nVar = weCoinEncashView.f169138m;
            if (nVar != null) {
                nVar.A3(str, this.f220983c.f402752g, 2, weCoinEncashView);
            } else {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
        }
    }
}
