package ke;

import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes11.dex */
public class j1 extends Resources {
    public j1(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        Configuration configuration = super.getConfiguration();
        configuration.fontScale = 1.0f;
        return configuration;
    }
}
