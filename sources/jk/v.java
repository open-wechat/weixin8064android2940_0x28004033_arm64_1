package jk;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final v f280481d = new v();

    @Override // java.lang.Runnable
    public final void run() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        ((AudioManager) systemService).clearCommunicationDevice();
    }
}
