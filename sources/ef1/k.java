package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class k extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220831d;

    public k(o oVar) {
        this.f220831d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f220831d;
        AudioManager audioManager = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        oVar.f220839e = Boolean.valueOf(audioManager.isWiredHeadsetOn());
        m2.j(oVar.f220835a, "isWiredHeadsetOn = " + oVar.f220839e, null);
    }
}
