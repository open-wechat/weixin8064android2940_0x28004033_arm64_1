package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220828d;

    public h(o oVar) {
        this.f220828d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f220828d;
        AudioManager audioManager = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        oVar.f220837c = Boolean.valueOf(audioManager.isBluetoothScoOn());
        m2.j(oVar.f220835a, "isBluetoothScoOn = " + oVar.f220837c, null);
    }
}
