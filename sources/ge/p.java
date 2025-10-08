package ge;

import android.content.res.Configuration;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import h21.r;

/* loaded from: classes8.dex */
public interface p {
    void init(AppBrandInitConfigLU appBrandInitConfigLU);

    void onAppConfigGot(r rVar);

    void onConfigurationChanged(Configuration configuration);

    void onInitConfigUpdated(AppBrandInitConfigLU appBrandInitConfigLU);
}
