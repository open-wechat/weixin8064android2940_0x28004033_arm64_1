package c53;

import com.tencent.mm.plugin.media.view.MediaGalleryVideoSeekBar;
import hl.e1;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f19669d;

    public k(l lVar) {
        this.f19669d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f19669d;
        e1 e1Var = lVar.f19672u;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MediaGalleryVideoSeekBar mediaGalleryVideoSeekBarB = e1Var.b();
        mediaGalleryVideoSeekBarB.setVideoTotalTime(lVar.f19674w);
        mediaGalleryVideoSeekBarB.a(lVar.f19673v);
    }
}
