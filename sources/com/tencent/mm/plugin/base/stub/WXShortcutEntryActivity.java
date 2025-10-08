package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

@p55.d(0)
/* loaded from: classes9.dex */
public class WXShortcutEntryActivity extends AutoLoginActivity {
    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p pVar, Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.WXShortcutEntryActivity", "intent is null", null);
            finish();
            return;
        }
        mq3.h hVar = mq3.h.INSTANCE;
        int iG = c2.g(intent, "type", 0);
        hVar.getClass();
        if (!(iG == 1 || iG == 3) || i9.GlobalAppbrand.k(this, new h1(this))) {
            AppCompatActivity context = getContext();
            mq3.f fVar = (mq3.f) hVar.f306252d.get(iG);
            if (fVar == null) {
                Iterator it = ((zq.e) ((zq.c) zq.g.f(mq3.g.class)).all()).iterator();
                while (it.hasNext()) {
                    zq.q qVar = (zq.q) it.next();
                    if (qVar.hasKey(Integer.valueOf(iG))) {
                        fVar = (mq3.f) qVar.get();
                    }
                }
            }
            if (fVar != null) {
                fVar.b(context, intent);
                fVar.f(context, intent);
                fVar.l(context, intent);
            }
            finish();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
