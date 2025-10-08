package gh1;

import android.content.Intent;
import android.os.Build;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f247110d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("start: ");
        sb6.append(RoamForegroundService.f87298g == null);
        m2.j("MircoMsg.RoamForegroundService", sb6.toString(), null);
        if (RoamForegroundService.f87298g == null) {
            RoamForegroundService.f87298g = new Intent(a3.f181960a, (Class<?>) RoamForegroundService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                a3.f181960a.startForegroundService(RoamForegroundService.f87298g);
            } else {
                a3.f181960a.startService(RoamForegroundService.f87298g);
            }
        } else {
            m2.s("MircoMsg.RoamForegroundService", "already started", null);
        }
        return f0.f319900a;
    }
}
