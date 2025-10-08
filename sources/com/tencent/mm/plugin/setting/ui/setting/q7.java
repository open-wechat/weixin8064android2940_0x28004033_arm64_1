package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes4.dex */
public final class q7 extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public p7 f151925d;

    /* renamed from: e */
    public int f151926e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        lp3.w wVar = new lp3.w(appId, i16, true);
        this.f151926e = wVar.hashCode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthDataUIC", "delUserAuth scene: %d, callbackId: %s", Integer.valueOf(i16), Integer.valueOf(this.f151926e));
        rg0.j1.d().g(wVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(1127, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(1127, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        p7 p7Var;
        p7 p7Var2;
        StringBuilder sb6 = new StringBuilder("delUserAuth onSceneEnd errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(", type: ");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        sb6.append(", callback: ");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthDataUIC", sb6.toString(), null);
        if (i16 == 0 && i17 == 0) {
            if ((n1Var != null && n1Var.getType() == 1127) && n1Var.hashCode() == this.f151926e && (p7Var2 = this.f151925d) != null) {
                p7Var2.onSuccess();
                return;
            }
            return;
        }
        if ((n1Var != null && n1Var.getType() == 1127) && n1Var.hashCode() == this.f151926e && (p7Var = this.f151925d) != null) {
            p7Var.a(i16, i17, str);
        }
    }
}
