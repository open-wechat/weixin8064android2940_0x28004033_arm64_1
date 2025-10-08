package v55;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes11.dex */
public abstract class e {
    public static final void a(Context context, Intent intent, String description, String str, boolean z16, String channelId, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(channelId, "channelId");
        long j16 = z16 ? 0L : 800L;
        final c cVar = new c(eo.h.b(28) || kotlin.jvm.internal.o.b(Build.VERSION.CODENAME, "Q"), context, intent, description, str, channelId, z17);
        x3.i(new Runnable(cVar) { // from class: v55.d

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f378904d;

            {
                kotlin.jvm.internal.o.g(cVar, "function");
                this.f378904d = cVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f378904d.invoke();
            }
        }, j16);
    }
}
