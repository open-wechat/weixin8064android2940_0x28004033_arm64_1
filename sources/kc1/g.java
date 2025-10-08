package kc1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import h90.h1;
import i90.x0;

/* loaded from: classes3.dex */
public final class g implements b {
    public void a(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        x0 x0Var = (x0) n0.c(x0.class);
        SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = new SettingsTranslateLanguageRequest();
        settingsTranslateLanguageRequest.f63859e = String.valueOf(i16);
        ((h1) x0Var).Ka(context, settingsTranslateLanguageRequest);
    }
}
