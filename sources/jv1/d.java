package jv1;

import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import com.tencent.mm.plugin.mmsight.ui.u;

/* loaded from: classes10.dex */
public final class d implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284334a;

    public d(StickerPreviewView stickerPreviewView) {
        this.f284334a = stickerPreviewView;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void a() {
        this.f284334a.D.p(true, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void b() {
        this.f284334a.D.p(false, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void c(float f16, float f17) {
        StickerPreviewView stickerPreviewView = this.f284334a;
        stickerPreviewView.D.c(f16, f17, stickerPreviewView.f93251w.getWidth(), stickerPreviewView.f93251w.getHeight(), 400L);
        stickerPreviewView.f93253y.a(f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void d() {
        StickerPreviewView stickerPreviewView = this.f284334a;
        dn0.j jVar = stickerPreviewView.D;
        if (jVar.f215053l == 0) {
            jVar.f215043b.p();
        }
        stickerPreviewView.I = stickerPreviewView.D.m(false);
    }
}
