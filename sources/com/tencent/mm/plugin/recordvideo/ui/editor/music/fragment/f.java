package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

/* loaded from: classes12.dex */
public final class f implements pj3.f {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerLikeBgmFragment f147101a;

    public f(MusicPickerLikeBgmFragment musicPickerLikeBgmFragment) {
        this.f147101a = musicPickerLikeBgmFragment;
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerLikeBgmFragment musicPickerLikeBgmFragment = this.f147101a;
        oj3.d dVar = musicPickerLikeBgmFragment.f147066q;
        if (dVar != null) {
            dVar.O0(musicKey, bk3.x.f16861a);
        }
        oj3.d dVar2 = musicPickerLikeBgmFragment.f147066q;
        if (dVar2 == null) {
            return;
        }
        dVar2.M0(musicKey);
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerLikeBgmFragment musicPickerLikeBgmFragment = this.f147101a;
        oj3.d dVar = musicPickerLikeBgmFragment.f147066q;
        if (dVar != null) {
            dVar.O0(musicKey, bk3.v.f16859a);
        }
        oj3.d dVar2 = musicPickerLikeBgmFragment.f147066q;
        if (dVar2 == null) {
            return;
        }
        dVar2.M0("");
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        oj3.d dVar = this.f147101a.f147066q;
        if (dVar != null) {
            dVar.O0(musicKey, bk3.w.f16860a);
        }
    }
}
