package gh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f247111d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = RoamForegroundService.f87298g;
        if (intent != null) {
            a3.f181960a.stopService(intent);
            RoamForegroundService.f87298g = null;
        }
        return f0.f319900a;
    }
}
