package xd;

import com.tencent.mm.game.liblockstep.LockStepNative;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class t implements LockStepNative.ILockStepListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f422572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f422573b;

    public t(z zVar, WeakReference weakReference) {
        this.f422573b = zVar;
        this.f422572a = weakReference;
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepListener
    public void onCallBack(long j16, String str) {
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) this.f422572a.get()).post(new s(this, str, j16));
    }
}
