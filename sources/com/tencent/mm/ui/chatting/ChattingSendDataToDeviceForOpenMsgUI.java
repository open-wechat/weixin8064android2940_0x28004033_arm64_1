package com.tencent.mm.ui.chatting;

import android.os.Bundle;
import android.util.Log;
import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/chatting/ChattingSendDataToDeviceForOpenMsgUI;", "Lcom/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ChattingSendDataToDeviceForOpenMsgUI extends ChattingSendDataToDeviceUI {
    @Override // com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI
    public void R6() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingSendDataToDeviceForOpenMsgUI", "showIdleState:" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isFinishing()) {
            return;
        }
        NetworkDeviceInfo networkDeviceInfo = this.f186615u1;
        if (networkDeviceInfo == null || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, this.A1) || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, this.C1)) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s35.a.a(getContentView(), com.tencent.mm.sdk.platformtools.a3.a(R.color.f36325a43), true);
        NetworkDeviceInfo networkDeviceInfo = (NetworkDeviceInfo) getIntent().getParcelableExtra("NetworkDeviceInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingSendDataToDeviceForOpenMsgUI", "onCreate deviceInfo:" + networkDeviceInfo, null);
        if (networkDeviceInfo == null) {
            finish();
        } else {
            getContentView().post(new y6(networkDeviceInfo, this));
            findViewById(R.id.aad).setOnClickListener(new z6(this));
        }
    }
}
