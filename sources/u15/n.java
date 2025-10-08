package u15;

import android.app.NotificationManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f368985d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }
}
