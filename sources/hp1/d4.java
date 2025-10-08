package hp1;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;
import wq4.yh5;
import wq4.zh5;

/* loaded from: classes10.dex */
public class d4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout f263894d;

    /* renamed from: e */
    public final /* synthetic */ ep1.a3 f263895e;

    /* renamed from: f */
    public final /* synthetic */ c60 f263896f;

    /* renamed from: g */
    public final /* synthetic */ int f263897g;

    /* renamed from: h */
    public final /* synthetic */ yh5 f263898h;

    /* renamed from: i */
    public final /* synthetic */ zh5 f263899i;

    /* renamed from: m */
    public final /* synthetic */ int f263900m;

    /* renamed from: n */
    public final /* synthetic */ WalletCollectQrCodeUI f263901n;

    public d4(WalletCollectQrCodeUI walletCollectQrCodeUI, LinearLayout linearLayout, ep1.a3 a3Var, c60 c60Var, int i16, yh5 yh5Var, zh5 zh5Var, int i17) {
        this.f263901n = walletCollectQrCodeUI;
        this.f263894d = linearLayout;
        this.f263895e = a3Var;
        this.f263896f = c60Var;
        this.f263897g = i16;
        this.f263898h = yh5Var;
        this.f263899i = zh5Var;
        this.f263900m = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f263894d.postDelayed(new c4(this), 50L);
    }
}
