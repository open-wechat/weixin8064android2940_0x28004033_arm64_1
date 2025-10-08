package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

/* loaded from: classes12.dex */
public final class a0 implements pj3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicPickerTemplateClipRecommendFragment f147097a;

    public a0(MusicPickerTemplateClipRecommendFragment musicPickerTemplateClipRecommendFragment) {
        this.f147097a = musicPickerTemplateClipRecommendFragment;
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerTemplateClipRecommendFragment musicPickerTemplateClipRecommendFragment = this.f147097a;
        oj3.f fVar = musicPickerTemplateClipRecommendFragment.f147094o;
        if (fVar != null) {
            fVar.O0(musicKey, bk3.x.f16861a);
        }
        oj3.f fVar2 = musicPickerTemplateClipRecommendFragment.f147094o;
        if (fVar2 == null) {
            return;
        }
        fVar2.M0(musicKey);
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerTemplateClipRecommendFragment musicPickerTemplateClipRecommendFragment = this.f147097a;
        oj3.f fVar = musicPickerTemplateClipRecommendFragment.f147094o;
        if (fVar != null) {
            fVar.O0(musicKey, bk3.v.f16859a);
        }
        oj3.f fVar2 = musicPickerTemplateClipRecommendFragment.f147094o;
        if (fVar2 == null) {
            return;
        }
        fVar2.M0("");
    }

    @Override // pj3.f
    public void e(int i16, String musicKey, jk3.g mode) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        kotlin.jvm.internal.o.g(mode, "mode");
        oj3.f fVar = this.f147097a.f147094o;
        if (fVar != null) {
            fVar.O0(musicKey, new bk3.t(mode));
        }
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        oj3.f fVar = this.f147097a.f147094o;
        if (fVar != null) {
            fVar.O0(musicKey, bk3.w.f16860a);
        }
    }
}
