package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.view.View;

/* loaded from: classes12.dex */
public final class a implements pj3.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerDataFragment f147096d;

    public a(MusicPickerDataFragment musicPickerDataFragment) {
        this.f147096d = musicPickerDataFragment;
    }

    @Override // pj3.b
    public void s(View itemView, bk3.g feed, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(feed, "feed");
        pj3.e eVar = this.f147096d.f147056d;
        if (eVar != null) {
            eVar.b(feed.f16837d);
        }
    }
}
