package ef1;

import android.content.Context;
import android.media.AudioManager;
import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final d f220820e = new d(null);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f220821f = oh5.h.a(c.f220819d);

    /* renamed from: a, reason: collision with root package name */
    public final o f220822a;

    /* renamed from: b, reason: collision with root package name */
    public final w f220823b;

    /* renamed from: c, reason: collision with root package name */
    public final s f220824c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f220825d;

    public e() {
        boolean z16;
        o oVar = new o();
        this.f220822a = oVar;
        w wVar = new w();
        this.f220823b = wVar;
        s sVar = new s();
        this.f220824c = sVar;
        Context context = a3.f181960a;
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        audioManager.addOnCommunicationDeviceChangedListener(a.f220817d, oVar);
        audioManager.addOnModeChangedListener(b.f220818d, sVar);
        try {
            z16 = true;
            context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, wVar);
        } catch (SecurityException e16) {
            m2.e("AudioCache", oh5.a.b(e16), null);
            z16 = false;
        }
        this.f220825d = z16;
        m2.j("AudioCache", "AudioCache is enable, audioVolumeCacheAvailable=" + z16, null);
    }
}
