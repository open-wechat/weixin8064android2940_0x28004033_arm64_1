package t81;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class x0 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f362347a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, Handler handler) {
        super(handler);
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f362347a = (AudioManager) systemService;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        m2.j("SettingsContentObserver", "Volume now " + this.f362347a.getStreamVolume(3), null);
    }
}
