package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;

/* loaded from: classes13.dex */
public final class w implements tb4.c0 {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335398d;

    public w(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        this.f335398d = multiVideoFullScreenPluginLayout;
    }

    @Override // tb4.c0
    public void i(long j16, Object obj) {
        k kVar = this.f335398d.f165789w;
        if (kVar != null) {
            kVar.H(j16);
        } else {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
    }

    @Override // tb4.c0
    public void pause() {
        k kVar = this.f335398d.f165789w;
        if (kVar != null) {
            kVar.onPause();
        } else {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
    }

    @Override // tb4.c0
    public void resume() {
        k kVar = this.f335398d.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        if (kVar.f335321r != null) {
            if (kVar != null) {
                kVar.G();
            } else {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
        }
    }
}
