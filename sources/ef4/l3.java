package ef4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f221030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221031e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(WeCoinRechargeView weCoinRechargeView, String str) {
        super(0);
        this.f221030d = weCoinRechargeView;
        this.f221031e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean zYc = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc("wxalite4868fef42257e6693a564693bd119376");
        WeCoinRechargeView weCoinRechargeView = this.f221030d;
        if (zYc) {
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb("wxalite4868fef42257e6693a564693bd119376") == null) {
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Db() == null) {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                    com.tencent.mm.plugin.lite.logic.z0.r().h(null);
                }
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia("wxalite4868fef42257e6693a564693bd119376", null);
                zYc = false;
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("appId", "wxalite4868fef42257e6693a564693bd119376");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "open liteapp:wxalite4868fef42257e6693a564693bd119376,page:", null);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(weCoinRechargeView.getContext(), bundle, true, false, null);
            }
        }
        if (!zYc) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", this.f221031e);
            intent.putExtra("showShare", false);
            intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(weCoinRechargeView.getContext(), intent);
        }
        return oh5.f0.f319900a;
    }
}
