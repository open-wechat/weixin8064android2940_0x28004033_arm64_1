package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.m8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class u0 implements m8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nd3.z f143929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f143930b;

    public u0(a1 a1Var, nd3.z zVar) {
        this.f143930b = a1Var;
        this.f143929a = zVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.m8
    public void a(String str, FavorPayInfo favorPayInfo, boolean z16) {
        a1 a1Var = this.f143930b;
        Activity activity = a1Var.f143781a;
        if (activity instanceof MMActivity) {
            ((MMActivity) activity).hideVKB();
        }
        e eVar = a1Var.f143782b;
        if (eVar != null) {
            nd3.z zVar = this.f143929a;
            ((WalletOfflineCoinPurseUI) eVar).P6(1, zVar.f310370f, str, zVar.f310372h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "launchPwdDialog do pay", null);
    }
}
