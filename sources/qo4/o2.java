package qo4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public abstract class o2 implements j11.z0 {
    public o2(Context context) {
        if (context instanceof Activity) {
            ((Application) a3.f181960a).registerActivityLifecycleCallbacks(new n2(this, context, this));
        }
    }
}
