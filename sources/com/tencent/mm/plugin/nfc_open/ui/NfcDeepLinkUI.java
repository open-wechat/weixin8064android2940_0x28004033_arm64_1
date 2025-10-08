package com.tencent.mm.plugin.nfc_open.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Queue;
import kotlin.Metadata;
import tc3.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/nfc_open/ui/NfcDeepLinkUI;", "Lcom/tencent/mm/plugin/nfc_open/ui/TransparentUI;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class NfcDeepLinkUI extends TransparentUI {
    @Override // com.tencent.mm.plugin.nfc_open.ui.TransparentUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            m2.j("MicroMsg.Nfc.NfcDeepLinkUI", "onCreate, intent is null", null);
            finish();
        } else {
            Queue queue = e.f363599a;
            e.f363600b.a(this, intent);
            finish();
        }
    }
}
