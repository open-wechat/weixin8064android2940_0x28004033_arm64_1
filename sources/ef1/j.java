package ef1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220830d;

    public j(o oVar) {
        this.f220830d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f220830d;
        AudioManager audioManager = oVar.f220841g;
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        oVar.f220836b = Boolean.valueOf(audioManager.isSpeakerphoneOn());
        m2.j(oVar.f220835a, "isSpeakerphoneOn = " + oVar.f220836b, null);
    }
}
