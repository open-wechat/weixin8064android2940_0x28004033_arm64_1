package ti3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f364777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f364778e;

    public f(h hVar, AudioCacheInfo audioCacheInfo) {
        this.f364777d = hVar;
        this.f364778e = audioCacheInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f364777d.b(this.f364778e);
    }
}
