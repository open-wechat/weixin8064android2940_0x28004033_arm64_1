package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ii3.r0;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.c0;
import wq4.er0;
import xj3.k;

/* loaded from: classes12.dex */
public final class e implements r0 {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerRecommendFeedFragment f147049a;

    public e(MusicPickerRecommendFeedFragment musicPickerRecommendFeedFragment) {
        this.f147049a = musicPickerRecommendFeedFragment;
    }

    @Override // ii3.r0
    public void a(LinkedList bgmList, boolean z16, boolean z17) throws Resources.NotFoundException {
        o.g(bgmList, "bgmList");
        MusicPickerRecommendFeedFragment musicPickerRecommendFeedFragment = this.f147049a;
        if (musicPickerRecommendFeedFragment.f147037t) {
            m2.j(musicPickerRecommendFeedFragment.f147032o, "EditorView has been destroyed, skip callback", null);
            return;
        }
        oj3.d dVar = musicPickerRecommendFeedFragment.f147035r;
        if (dVar != null) {
            dVar.K0(1);
        }
        musicPickerRecommendFeedFragment.getClass();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : bgmList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            er0 er0Var = (er0) obj;
            AudioCacheInfo audioCacheInfoA = AudioCacheInfo.f146494J.a(er0Var, 1, musicPickerRecommendFeedFragment.f147030m);
            audioCacheInfoA.f146504p = 15;
            audioCacheInfoA.f146511w = 0;
            audioCacheInfoA.f146512x = 0L;
            k.f424294o.a(musicPickerRecommendFeedFragment.getContext(), er0Var, audioCacheInfoA);
            arrayList.add(audioCacheInfoA);
            audioCacheInfoA.e();
            i16 = i17;
        }
        m2.j(musicPickerRecommendFeedFragment.f147032o, "handleResult:audioList size=" + bgmList.size() + ", loadFirstPage=" + z16 + ", hasNextPage=" + z17, null);
        if (z17) {
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146503o = 5;
            arrayList.add(audioCacheInfo);
        }
        if (bgmList.isEmpty()) {
            oj3.d dVar2 = musicPickerRecommendFeedFragment.f147035r;
            if (dVar2 != null && dVar2.f320255J == 1) {
                musicPickerRecommendFeedFragment.Z();
                return;
            }
        }
        musicPickerRecommendFeedFragment.b0();
        if (z16) {
            oj3.d dVar3 = musicPickerRecommendFeedFragment.f147035r;
            if (dVar3 != null) {
                dVar3.N0(arrayList);
                return;
            }
            return;
        }
        oj3.d dVar4 = musicPickerRecommendFeedFragment.f147035r;
        if (dVar4 != null) {
            oj3.c.B0(dVar4, arrayList, false, 2, null);
        }
    }

    @Override // ii3.r0
    public Activity getActivity() {
        return this.f147049a.getActivity();
    }
}
