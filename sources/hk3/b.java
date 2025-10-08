package hk3;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import gk.g0;
import qq4.n;
import s65.q5;
import ul.t;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerEditorContainer f262433d;

    public b(StickerEditorContainer stickerEditorContainer) {
        this.f262433d = stickerEditorContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 currentArtist;
        StickerEditorContainer stickerEditorContainer = this.f262433d;
        q5 q5Var = stickerEditorContainer.f147123f;
        if (q5Var != null) {
            n nVar = (n) q5Var.getPresenter();
            nVar.getClass();
            new qq4.a(nVar).a(q5Var.getTargetFeatureType());
            q5 q5Var2 = stickerEditorContainer.f147123f;
            if (q5Var2 != null) {
                q5Var2.j();
            }
            t currentItemCache = stickerEditorContainer.getCurrentItemCache();
            gf0.n nVarJ = currentItemCache != null ? currentItemCache.j(true) : null;
            if (nVarJ == null || (currentArtist = stickerEditorContainer.getCurrentArtist()) == null) {
                return;
            }
            currentArtist.R();
            currentArtist.P();
            nVarJ.y(true);
            currentArtist.D(false);
            ((ul.g) currentArtist.d()).i(nVarJ);
            currentArtist.O();
            currentArtist.q();
        }
    }
}
