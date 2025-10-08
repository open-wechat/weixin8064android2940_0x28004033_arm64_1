package qb2;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes3.dex */
public final class j4 {
    public j4(kotlin.jvm.internal.i iVar) {
    }

    public final k4 a(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("KEY_PARAMS_CONFIG_KEY");
        if (stringExtra == null) {
            stringExtra = "";
        }
        j4 j4Var = k4.A;
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveBundle", "getFromIntent " + intent.hashCode() + ", key:" + stringExtra, new Object[0]);
        return (k4) k4.B.get(stringExtra);
    }

    public final void b(Bundle bundle, k4 k4Var) {
        if (bundle == null || k4Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(nt0.kc.c());
        sb6.append('_');
        sb6.append(k4Var.hashCode());
        String string = sb6.toString();
        k4.B.put(string, k4Var);
        bundle.putString("KEY_PARAMS_CONFIG_KEY", string);
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveBundle", "saveToBundle " + bundle.hashCode() + ", " + k4Var.hashCode() + ", key:" + string, new Object[0]);
    }

    public final void c(Intent intent, k4 k4Var) {
        if (intent == null || k4Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(nt0.kc.c());
        sb6.append('_');
        sb6.append(k4Var.hashCode());
        String string = sb6.toString();
        k4.B.put(string, k4Var);
        intent.putExtra("KEY_PARAMS_CONFIG_KEY", string);
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveBundle", "saveToIntent " + intent.hashCode() + ", " + k4Var.hashCode() + ", key:" + string, new Object[0]);
    }
}
