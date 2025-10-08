package com.tencent.kinda.framework.app;

import android.app.Activity;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KJumpRemindInfo;
import com.tencent.kinda.gen.KRedirectUrl;
import com.tencent.kinda.gen.KindaJumpRemindManager;
import com.tencent.kinda.gen.VoidBoolStringCallback;
import com.tencent.mm.wallet_core.model.p0;
import com.tencent.mm.wallet_core.model.r;
import wq4.bb5;
import wq4.nt3;

/* loaded from: classes10.dex */
public class KindaJumpRemindManagerImpl implements KindaJumpRemindManager {
    private p0 jumpRemind = new p0();

    @Override // com.tencent.kinda.gen.KindaJumpRemindManager
    public void jumpRemindImpl(KJumpRemindInfo kJumpRemindInfo, int i16, int i17, final VoidBoolStringCallback voidBoolStringCallback, final VoidBoolStringCallback voidBoolStringCallback2) {
        nt3 nt3Var = new nt3();
        nt3Var.f405986d = kJumpRemindInfo.mJumpType;
        nt3Var.f405987e = kJumpRemindInfo.mIsPopUpWindows;
        nt3Var.f405988f = kJumpRemindInfo.mWording;
        nt3Var.f405989g = kJumpRemindInfo.mLeftButtonWording;
        nt3Var.f405990h = kJumpRemindInfo.mRightButtonWording;
        bb5 bb5Var = new bb5();
        KRedirectUrl kRedirectUrl = kJumpRemindInfo.mUrl;
        bb5Var.f395436d = kRedirectUrl.mType;
        bb5Var.f395437e = kRedirectUrl.mAppid;
        bb5Var.f395438f = kRedirectUrl.mAppVersion;
        bb5Var.f395439g = kRedirectUrl.mPath;
        bb5Var.f395440h = kRedirectUrl.mBtnName;
        nt3Var.f405991i = bb5Var;
        nt3Var.f405992m = kJumpRemindInfo.mTitle;
        p0 p0VarD = p0.d(nt3Var);
        this.jumpRemind = p0VarD;
        p0VarD.f200617m = true;
        p0VarD.a();
        this.jumpRemind.i((Activity) KindaContext.get(), new r() { // from class: com.tencent.kinda.framework.app.KindaJumpRemindManagerImpl.1
            @Override // com.tencent.mm.wallet_core.model.r
            public void onCancel() {
                if (KindaJumpRemindManagerImpl.this.jumpRemind.b()) {
                    VoidBoolStringCallback voidBoolStringCallback3 = voidBoolStringCallback2;
                    if (voidBoolStringCallback3 != null) {
                        voidBoolStringCallback3.call(false, null);
                    }
                } else {
                    VoidBoolStringCallback voidBoolStringCallback4 = voidBoolStringCallback;
                    if (voidBoolStringCallback4 != null) {
                        voidBoolStringCallback4.call(false, null);
                    }
                }
                KindaJumpRemindManagerImpl.this.jumpRemind.f();
            }

            @Override // com.tencent.mm.wallet_core.model.r
            public void onEnter() {
            }

            @Override // com.tencent.mm.wallet_core.model.r
            public void onUrlCancel() {
                if (KindaJumpRemindManagerImpl.this.jumpRemind.b()) {
                    VoidBoolStringCallback voidBoolStringCallback3 = voidBoolStringCallback2;
                    if (voidBoolStringCallback3 != null) {
                        voidBoolStringCallback3.call(false, null);
                    }
                } else {
                    VoidBoolStringCallback voidBoolStringCallback4 = voidBoolStringCallback;
                    if (voidBoolStringCallback4 != null) {
                        voidBoolStringCallback4.call(false, null);
                    }
                }
                KindaJumpRemindManagerImpl.this.jumpRemind.f();
            }

            @Override // com.tencent.mm.wallet_core.model.r
            public void onUrlOk() {
                if (KindaJumpRemindManagerImpl.this.jumpRemind.b()) {
                    VoidBoolStringCallback voidBoolStringCallback3 = voidBoolStringCallback2;
                    if (voidBoolStringCallback3 != null) {
                        voidBoolStringCallback3.call(true, null);
                    }
                } else {
                    VoidBoolStringCallback voidBoolStringCallback4 = voidBoolStringCallback;
                    if (voidBoolStringCallback4 != null) {
                        voidBoolStringCallback4.call(true, null);
                    }
                }
                KindaJumpRemindManagerImpl.this.jumpRemind.f();
            }
        });
    }

    @Override // com.tencent.kinda.gen.KindaJumpRemindManager
    public void onDestroyJumpRemindManager() {
        p0 p0Var = this.jumpRemind;
        if (p0Var != null) {
            p0Var.f();
        }
    }
}
