package m44;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;

@cv4.b
/* loaded from: classes6.dex */
public final class q1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final Uri f302547d = Settings.Secure.getUriFor("minors_mode_enabled");

    /* renamed from: e, reason: collision with root package name */
    public final ContentObserver f302548e = new p1();

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePushService", "onCreate registerContentObserver", null);
        context.getContentResolver().registerContentObserver(this.f302547d, false, this.f302548e);
    }
}
