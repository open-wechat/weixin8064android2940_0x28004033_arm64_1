package ey2;

import android.util.Base64;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPaySelectCardTypeUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.fl4;
import wq4.gy;

/* loaded from: classes4.dex */
public class p1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.b f224568a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPaySelectCardTypeUI f224569b;

    public p1(HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI, ay2.b bVar) {
        this.f224569b = honeyPaySelectCardTypeUI;
        this.f224568a = bVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ay2.b bVar = this.f224568a;
        try {
            fl4 fl4Var = bVar.f10312r.f400373o;
            String strEncodeToString = fl4Var != null ? Base64.encodeToString(fl4Var.toByteArray(), 2) : "";
            HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI = this.f224569b;
            gy gyVar = bVar.f10312r;
            HoneyPaySelectCardTypeUI.M6(honeyPaySelectCardTypeUI, gyVar.f400368g, gyVar.f400367f, gyVar.f400369h, gyVar.f400370i, bVar.f10313s, gyVar.f400371m, gyVar.f400372n, strEncodeToString);
        } catch (IOException e16) {
            m2.n("MicroMsg.HoneyPaySelectCardTypeUI", e16, "", new Object[0]);
        }
    }
}
