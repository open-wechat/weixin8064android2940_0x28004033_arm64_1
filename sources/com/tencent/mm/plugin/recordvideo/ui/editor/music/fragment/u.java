package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

/* loaded from: classes12.dex */
public final class u implements pj3.f {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerSearchFragment f147115a;

    public u(MusicPickerSearchFragment musicPickerSearchFragment) {
        this.f147115a = musicPickerSearchFragment;
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerSearchFragment musicPickerSearchFragment = this.f147115a;
        oj3.c cVar = musicPickerSearchFragment.f147090u;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.x.f16861a);
        }
        oj3.c cVar2 = musicPickerSearchFragment.f147090u;
        if (cVar2 == null) {
            return;
        }
        cVar2.M0(musicKey);
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerSearchFragment musicPickerSearchFragment = this.f147115a;
        oj3.c cVar = musicPickerSearchFragment.f147090u;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.v.f16859a);
        }
        oj3.c cVar2 = musicPickerSearchFragment.f147090u;
        if (cVar2 == null) {
            return;
        }
        cVar2.M0("");
    }

    @Override // pj3.f
    public void e(int i16, String musicKey, jk3.g mode) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        kotlin.jvm.internal.o.g(mode, "mode");
        oj3.c cVar = this.f147115a.f147090u;
        if (cVar != null) {
            cVar.O0(musicKey, new bk3.t(mode));
        }
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        oj3.c cVar = this.f147115a.f147090u;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.w.f16860a);
        }
    }
}
