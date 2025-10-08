package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerSearchFragment f147116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MusicPickerSearchFragment musicPickerSearchFragment) {
        super(0);
        this.f147116d = musicPickerSearchFragment;
    }

    @Override // di5.a
    public Object invoke() {
        MusicPickerSearchFragment musicPickerSearchFragment = this.f147116d;
        return new xj3.b(musicPickerSearchFragment, musicPickerSearchFragment.c0(), musicPickerSearchFragment.f147060h, ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d) musicPickerSearchFragment.f147086q.getValue()).getVideoDuration());
    }
}
