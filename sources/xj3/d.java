package xj3;

import ah0.v;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d implements pj3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pj3.f f424282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f424283b;

    public d(k kVar) throws IllegalArgumentException {
        this.f424283b = kVar;
        if (!pj3.f.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(pj3.f.class.getClassLoader(), new Class[]{pj3.f.class}, v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.music.callback.MusicPickerListStatusChangeListener");
        }
        this.f424282a = (pj3.f) objNewProxyInstance;
    }

    @Override // pj3.f
    public void a(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17, int i17, boolean z18) {
        this.f424282a.a(i16, audioCacheInfo, z16, z17, i17, z18);
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        o.g(musicKey, "musicKey");
        oj3.c cVar = this.f424283b.f424298d;
        if (cVar == null) {
            return;
        }
        cVar.M0(musicKey);
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        o.g(musicKey, "musicKey");
        k kVar = this.f424283b;
        kVar.e(musicKey);
        oj3.c cVar = kVar.f424298d;
        if (cVar == null) {
            return;
        }
        cVar.M0("");
    }

    @Override // pj3.f
    public void d(int i16, String musicKey) {
        o.g(musicKey, "musicKey");
        k kVar = this.f424283b;
        kVar.e(musicKey);
        oj3.c cVar = kVar.f424298d;
        if (cVar == null) {
            return;
        }
        cVar.M0("");
    }

    @Override // pj3.f
    public void e(int i16, String musicKey, jk3.g mode) {
        o.g(musicKey, "musicKey");
        o.g(mode, "mode");
        this.f424282a.e(i16, musicKey, mode);
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        o.g(musicKey, "musicKey");
        this.f424282a.f(i16, musicKey);
    }
}
