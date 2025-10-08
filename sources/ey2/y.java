package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class y implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCheckPwdUI f224605a;

    public y(HoneyPayCheckPwdUI honeyPayCheckPwdUI) {
        this.f224605a = honeyPayCheckPwdUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        if (z16) {
            HoneyPayCheckPwdUI honeyPayCheckPwdUI = this.f224605a;
            int i16 = honeyPayCheckPwdUI.f133846r;
            if (i16 == 1) {
                honeyPayCheckPwdUI.getClass();
                m2.j("MicroMsg.HoneyPayCheckPwdUI", "do get create token sign", null);
                honeyPayCheckPwdUI.showSafeProgress();
                ay2.d dVar = new ay2.d(honeyPayCheckPwdUI.f133842n, honeyPayCheckPwdUI.f133845q);
                dVar.N(honeyPayCheckPwdUI);
                honeyPayCheckPwdUI.doSceneProgress(dVar, false);
            } else if (i16 == 2 || i16 == 3) {
                HoneyPayCheckPwdUI.M6(honeyPayCheckPwdUI);
            } else {
                m2.s("MicroMsg.HoneyPayCheckPwdUI", "unknown scene: %s", Integer.valueOf(i16));
            }
            honeyPayCheckPwdUI.hideTenpayKB();
        }
    }
}
