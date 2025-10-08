package com.tencent.mm.ui.chatting;

import android.content.Intent;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public class m5 extends n5 {
    @Override // com.tencent.mm.ui.chatting.n5
    public void a(Intent intent, gt gtVar) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(gtVar.f191166x)) {
            return;
        }
        intent.putExtra("Contact_BIZ_KF_WORKER_ID", gtVar.f191166x);
    }
}
