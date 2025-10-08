package com.tencent.mm.plugin.subapp.ui.friend;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import nt0.n8;
import o90.e;
import p90.j;
import rg0.a2;
import v24.a;
import yv0.w;

@a2
/* loaded from: classes7.dex */
public class FMessageTransferUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f162277e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("friend_message_transfer_username");
        if (x8.K0(stringExtra)) {
            finish();
        }
        if (w.aa().R0() > 0) {
            ((e) ((j) n0.c(j.class))).getClass();
            h1.M("fmessage", 2);
        }
        w.aa().g1(stringExtra);
        Runnable runnable = w.aa().f183778f;
        x3.l(runnable);
        x3.i(runnable, 500L);
        String action = getIntent().getAction();
        String str = "friend_message_accept_" + stringExtra;
        this.f162277e = (stringExtra.hashCode() & Integer.MAX_VALUE) | 2130706432;
        ((x) n8.f()).f(this.f162277e);
        if (str.equals(action)) {
            a.a(getContext(), null, stringExtra, true);
        }
        finish();
    }
}
