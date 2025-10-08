package tf2;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import wq4.g81;

/* loaded from: classes2.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.plugin.lite.s a(Context context, g81 liteAppParam, String str, m0 callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liteAppParam, "liteAppParam");
        kotlin.jvm.internal.o.g(callback, "callback");
        Bundle bundle = new Bundle();
        bundle.putString("appId", liteAppParam.getString(0));
        if (str == null || str.length() == 0) {
            str = liteAppParam.getString(2);
        } else {
            String string = liteAppParam.getString(2);
            if (!(string == null || string.length() == 0)) {
                str = liteAppParam.getString(2) + '&' + str;
            }
        }
        bundle.putString("query", str);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, liteAppParam.getString(1));
        bundle.putInt("nextAnimIn", R.anim.i);
        bundle.putInt("currentAnimOut", R.anim.ed);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = callback;
        callback.f364226a = sVar;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Zd(context, bundle, true, false, sVar, null);
        return sVar;
    }
}
