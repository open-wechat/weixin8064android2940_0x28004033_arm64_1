package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerRecommendDataFragment f147111d;

    public o(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        this.f147111d = musicPickerRecommendDataFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ii3.e eVar;
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this.f147111d;
        if (musicPickerRecommendDataFragment.f147078r || (eVar = musicPickerRecommendDataFragment.f147075o) == null) {
            return;
        }
        eVar.f270338v.obtainMessage(eVar.f270319c).sendToTarget();
    }
}
