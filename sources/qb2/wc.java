package qb2;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class wc {
    public wc(kotlin.jvm.internal.i iVar) {
    }

    public final xc a(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("KEY_PARAMS_CONFIG_THEME_SPECIAL_BUBBLE_KEY");
        if (stringExtra == null) {
            stringExtra = "";
        }
        wc wcVar = xc.f335132j;
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveScrollSquareBundle", "getFromIntent " + intent.hashCode() + ", key:" + stringExtra, new Object[0]);
        return (xc) xc.f335133k.get(stringExtra);
    }

    public final void b(Intent intent, xc xcVar) {
        if (intent == null || xcVar == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(nt0.kc.c());
        sb6.append('_');
        sb6.append(xcVar.hashCode());
        String string = sb6.toString();
        xc.f335133k.put(string, xcVar);
        intent.putExtra("KEY_PARAMS_CONFIG_THEME_SPECIAL_BUBBLE_KEY", string);
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveScrollSquareBundle", "saveToIntent " + intent.hashCode() + ", " + xcVar.hashCode() + ", key:" + string, new Object[0]);
    }
}
