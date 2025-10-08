package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import xj3.k;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerSearchFeedFragment f147051d;

    public g(MusicPickerSearchFeedFragment musicPickerSearchFeedFragment) {
        this.f147051d = musicPickerSearchFeedFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f147051d.f147042w;
        if (kVar != null) {
            kVar.a(false);
        }
    }
}
