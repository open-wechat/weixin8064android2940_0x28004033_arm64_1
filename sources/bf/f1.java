package bf;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f1 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f14906a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context, Handler handler) {
        super(handler);
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("audio");
        this.f14906a = systemService instanceof AudioManager ? (AudioManager) systemService : null;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        AudioManager audioManager = this.f14906a;
        m2.j("MicroMsg.MediaCastHandler", "Volume now " + (audioManager != null ? Integer.valueOf(audioManager.getStreamVolume(3)) : null), null);
    }
}
