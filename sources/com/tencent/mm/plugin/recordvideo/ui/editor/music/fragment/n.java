package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class n implements pj3.f {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerRecommendDataFragment f147110a;

    public n(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        this.f147110a = musicPickerRecommendDataFragment;
    }

    @Override // pj3.f
    public void a(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17, int i17, boolean z18) {
        oj3.c cVar;
        oj3.c cVar2;
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this.f147110a;
        if (i17 != musicPickerRecommendDataFragment.O() || audioCacheInfo == null) {
            return;
        }
        int i18 = -1;
        int i19 = 0;
        if (z17 && (cVar2 = musicPickerRecommendDataFragment.f147079s) != null) {
            String strA = audioCacheInfo.a();
            if (!x8.K0(strA)) {
                Iterator it = cVar2.H.iterator();
                int i26 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i26 = -1;
                        break;
                    }
                    c75.c cVar3 = (c75.c) it.next();
                    if ((cVar3 instanceof bk3.g) && kotlin.jvm.internal.o.b(((bk3.g) cVar3).f16837d.a(), strA)) {
                        break;
                    } else {
                        i26++;
                    }
                }
                cVar2.L0(i26);
            }
        }
        musicPickerRecommendDataFragment.getClass();
        if ((musicPickerRecommendDataFragment instanceof MusicPickerSingleVideoEditRecommendFragment) && z16 && (cVar = musicPickerRecommendDataFragment.f147079s) != null) {
            oj3.b bVar = new oj3.b(9);
            Iterator it5 = cVar.H.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((Boolean) bVar.invoke(it5.next())).booleanValue()) {
                    i18 = i19;
                    break;
                }
                i19++;
            }
            cVar.L0(i18);
        }
        oj3.c cVar4 = musicPickerRecommendDataFragment.f147079s;
        if (cVar4 != null) {
            cVar4.C0(ph5.b0.c(audioCacheInfo), true);
        }
        WxRecyclerView wxRecyclerView = musicPickerRecommendDataFragment.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.post(new m(musicPickerRecommendDataFragment));
        }
    }

    @Override // pj3.f
    public void b(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this.f147110a;
        oj3.c cVar = musicPickerRecommendDataFragment.f147079s;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.x.f16861a);
        }
        oj3.c cVar2 = musicPickerRecommendDataFragment.f147079s;
        if (cVar2 == null) {
            return;
        }
        cVar2.M0(musicKey);
    }

    @Override // pj3.f
    public void c(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this.f147110a;
        oj3.c cVar = musicPickerRecommendDataFragment.f147079s;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.v.f16859a);
        }
        oj3.c cVar2 = musicPickerRecommendDataFragment.f147079s;
        if (cVar2 == null) {
            return;
        }
        cVar2.M0("");
    }

    @Override // pj3.f
    public void f(int i16, String musicKey) {
        kotlin.jvm.internal.o.g(musicKey, "musicKey");
        oj3.c cVar = this.f147110a.f147079s;
        if (cVar != null) {
            cVar.O0(musicKey, bk3.w.f16860a);
        }
    }
}
