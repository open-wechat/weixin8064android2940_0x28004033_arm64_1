package qb2;

import android.content.Intent;

/* loaded from: classes.dex */
public final class s8 {
    public s8(kotlin.jvm.internal.i iVar) {
    }

    public final t8 a(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("KEY_PARAMS_CONFIG_MORE_OPTION_UI_BUBBLE_KEY");
        if (stringExtra == null) {
            stringExtra = "";
        }
        s8 s8Var = t8.f334955b;
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveScrollSquareBundle", "getFromIntent " + intent.hashCode() + ", key:" + stringExtra, new Object[0]);
        return (t8) t8.f334956c.get(stringExtra);
    }
}
