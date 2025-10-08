package com.tencent.kinda.framework.app;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KindaPayCardManager;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.a;
import com.tencent.mm.wallet_core.h;
import hf4.i;
import hf4.j;

/* loaded from: classes10.dex */
public class KindaPayCardManagerImpl implements KindaPayCardManager {
    @Override // com.tencent.kinda.gen.KindaPayCardManager
    public void addPayCardImpl(final VoidCallback voidCallback, final VoidCallback voidCallback2) {
        Context context = KindaContext.get();
        if (!(context instanceof MMActivity)) {
            m2.e("KindaPayCardManagerImpl", "Fail to start addPayCardImpl due to incompatible context(%s)", context.getClass().getName());
            return;
        }
        Activity activity = (Activity) context;
        activity.getIntent().putExtra("process_id", j.class.hashCode());
        Bundle bundle = new Bundle();
        bundle.putInt("key_bind_scene", 0);
        bundle.putBoolean("is_from_new_cashier", true);
        bundle.putString("start_activity_class", activity.getClass().getName());
        a.j(activity, j.class, bundle, null);
        h hVarG = a.g(activity);
        if (!(hVarG instanceof j)) {
            m2.e("KindaPayCardManagerImpl", "Fail to get correct wallet process in addPayCardImpl, expect BindCardProcess got %s", hVarG.getClass().getName());
        } else {
            ((j) hVarG).f261285d = new i() { // from class: com.tencent.kinda.framework.app.KindaPayCardManagerImpl.1
                @Override // hf4.i
                public void run(int i16) {
                    if (i16 == -1) {
                        voidCallback.call();
                    } else {
                        voidCallback2.call();
                    }
                }
            };
        }
    }
}
