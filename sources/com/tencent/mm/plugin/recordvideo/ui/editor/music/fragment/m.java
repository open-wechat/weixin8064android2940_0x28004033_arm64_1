package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerRecommendDataFragment f147109d;

    public m(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        this.f147109d = musicPickerRecommendDataFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerView wxRecyclerView = this.f147109d.f147057e;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment$initListeners$2$onMusicNewCome$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment$initListeners$2$onMusicNewCome$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
