package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220827d;

    public g(o oVar) {
        this.f220827d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f220827d;
        AudioManager audioManager = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        oVar.f220838d = Boolean.valueOf(audioManager.isBluetoothA2dpOn());
        m2.j(oVar.f220835a, "isBluetoothA2dpOn = " + oVar.f220838d, null);
    }
}
