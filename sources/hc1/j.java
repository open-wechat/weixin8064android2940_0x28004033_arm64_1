package hc1;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public abstract class j {
    public static final void a(String appId, Parcelable data) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(data, "data");
        if (!a3.q()) {
            throw new IllegalStateException("Main process env is required for notify call".toString());
        }
        s0.f83978h.a().M(new i(appId, data));
    }
}
