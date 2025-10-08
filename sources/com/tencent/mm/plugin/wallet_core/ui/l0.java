package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes10.dex */
public class l0 extends e0 {
    @Override // com.tencent.mm.plugin.wallet_core.ui.e0, com.tencent.mm.plugin.wallet_core.ui.r3
    public void a(String str) {
        Intent intent = new Intent();
        intent.putExtra("encrypt_pwd", str);
        WalletCheckPwdNewUI walletCheckPwdNewUI = this.f170211a;
        walletCheckPwdNewUI.setResult(-1, intent);
        walletCheckPwdNewUI.finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.e0, com.tencent.mm.plugin.wallet_core.ui.r3
    public void onCreate() {
        WalletCheckPwdNewUI walletCheckPwdNewUI = this.f170211a;
        String stringExtra = walletCheckPwdNewUI.getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            walletCheckPwdNewUI.f169944f.setText(stringExtra);
        }
        String stringExtra2 = walletCheckPwdNewUI.getIntent().getStringExtra("subtitle");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            return;
        }
        walletCheckPwdNewUI.f169945g.setText(stringExtra2);
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.e0, com.tencent.mm.plugin.wallet_core.ui.r3
    public void onDestroy() {
    }
}
