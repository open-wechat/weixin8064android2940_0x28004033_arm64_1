package com.tencent.kinda.framework.app;

import android.app.Activity;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KindaFaceRegManager;
import com.tencent.kinda.gen.VoidBoolStringI32StringCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI;
import com.tencent.mm.sdk.platformtools.m2;
import dl.kr;

/* loaded from: classes10.dex */
public class MMKindaFaceRegManagerImpl implements KindaFaceRegManager {
    private static final int FACE_ACTION_REQUEST_CODE = 1;
    private final String TAG = "MMKindaFaceRegManagerImpl";

    @Override // com.tencent.kinda.gen.KindaFaceRegManager
    public void startFaceImpl(int i16, String str, String str2, VoidBoolStringI32StringCallback voidBoolStringI32StringCallback, VoidCallback voidCallback, String str3) {
        startFaceImpl(i16, str, str2, voidBoolStringI32StringCallback, voidCallback, str3, "");
    }

    @Override // com.tencent.kinda.gen.KindaFaceRegManager
    public void startFaceImpl(int i16, String str, String str2, VoidBoolStringI32StringCallback voidBoolStringI32StringCallback, VoidCallback voidCallback, String str3, String str4) {
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity("com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI");
        if (!(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity) && !(topOrUIPageFragmentActivity instanceof WalletBrandUI)) {
            m2.e("MMKindaFaceRegManagerImpl", "startFaceImpl failed due to incompatible context(%s)", topOrUIPageFragmentActivity.getClass().getName());
            return;
        }
        m2.j("MMKindaFaceRegManagerImpl", "siScene:%s\uff0cstrPackage\uff1a%s,strPackageSign:%s,otherVerifyTitle:%s\uff0cfaceVerifyTitle\uff1a%s", Integer.valueOf(i16), str, str2, str3, str4);
        if (!(topOrUIPageFragmentActivity instanceof WalletBrandUI)) {
            UIPageFragmentActivity uIPageFragmentActivity = (UIPageFragmentActivity) topOrUIPageFragmentActivity;
            uIPageFragmentActivity.f64157h = voidBoolStringI32StringCallback;
            uIPageFragmentActivity.f64158i = voidCallback;
            RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
            kr krVar = requestFaceVerifyForPayEvent.f52041g;
            krVar.f213443j = uIPageFragmentActivity;
            krVar.f213434a = i16;
            krVar.f213435b = str;
            krVar.f213436c = str2;
            krVar.f213437d = str3;
            krVar.f213440g = str4;
            krVar.f213441h = 4;
            requestFaceVerifyForPayEvent.e();
            return;
        }
        WalletBrandUI walletBrandUI = (WalletBrandUI) topOrUIPageFragmentActivity;
        walletBrandUI.f171056s = true;
        walletBrandUI.f171054q = voidBoolStringI32StringCallback;
        walletBrandUI.f171055r = voidCallback;
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent2 = new RequestFaceVerifyForPayEvent();
        kr krVar2 = requestFaceVerifyForPayEvent2.f52041g;
        krVar2.f213443j = walletBrandUI;
        krVar2.f213434a = i16;
        krVar2.f213435b = str;
        krVar2.f213436c = str2;
        krVar2.f213437d = str3;
        krVar2.f213440g = str4;
        krVar2.f213441h = 4;
        requestFaceVerifyForPayEvent2.e();
    }
}
