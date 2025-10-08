package ge;

import android.content.res.Configuration;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import h21.r;

/* loaded from: classes8.dex */
public final class o implements p {
    @Override // ge.p
    public void init(AppBrandInitConfigLU initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
    }

    @Override // ge.p
    public void onAppConfigGot(r appConfig) {
        kotlin.jvm.internal.o.g(appConfig, "appConfig");
    }

    @Override // ge.p
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    @Override // ge.p
    public void onInitConfigUpdated(AppBrandInitConfigLU initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
    }
}
