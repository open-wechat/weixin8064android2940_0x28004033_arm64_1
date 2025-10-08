package jo;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.performance.jectl.JeVersion$JeService;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class k implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281544a = 0;

    static {
        so4.b.b(new k(), "//jeversion");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        a3.f181960a.startService(new Intent(a3.f181960a, (Class<?>) JeVersion$JeService.class));
        return true;
    }
}
