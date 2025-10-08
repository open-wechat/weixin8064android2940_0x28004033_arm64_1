package com.tencent.mm.plugin.forcenotify.ui;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import eo.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.a;
import xr2.l0;
import yr2.c;
import yr2.l;
import yr2.n;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/BaseForceNotifyShowUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class BaseForceNotifyShowUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final String f129131e = "MicroMsg.ForceNotifyShowUI";

    /* renamed from: f, reason: collision with root package name */
    public c f129132f;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(0, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.f34704df, R.anim.f34695d6);
        getWindow().addFlags(6815744);
        super.onCreate(bundle);
        fullScreenNoTitleBar(true);
        if (h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        setBackBtn(new as2.a(this));
        l lVar = n.f438968c;
        if (true ^ lVar.a().f438970a.isEmpty()) {
            this.f129132f = (c) lVar.a().f438970a.poll();
        } else {
            m2.e(this.f129131e, "forceNotify dataList is empty", null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c cVar = this.f129132f;
        if (cVar != null) {
            n nVarA = n.f438968c.a();
            nVarA.getClass();
            String forcePushId = cVar.f438946d;
            o.g(forcePushId, "forcePushId");
            nVarA.f438971b.remove(forcePushId);
        }
        boolean z16 = !n.f438968c.a().f438970a.isEmpty();
        String str = this.f129131e;
        if (z16) {
            m2.j(str, "continue to showNotifyActivity", null);
            ((l0) n0.c(l0.class)).Na(true);
        }
        m2.j(str, "[onDestroy]", null);
    }
}
