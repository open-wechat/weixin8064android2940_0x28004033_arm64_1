package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;
import wq4.v64;

/* loaded from: classes12.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerRecommendDataFragment f147107d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        super(1);
        this.f147107d = musicPickerRecommendDataFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ii3.v vVar;
        LinkedList it = (LinkedList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this.f147107d;
        boolean z16 = musicPickerRecommendDataFragment.f147076p;
        String str = musicPickerRecommendDataFragment.f147074n;
        if (z16) {
            m2.j(str, "EditorView has been destroyed, skip callback", null);
        } else {
            musicPickerRecommendDataFragment.f147078r = !it.isEmpty();
            oj3.c cVar = musicPickerRecommendDataFragment.f147079s;
            if (cVar != null) {
                cVar.K0(1);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it5 = it.iterator();
            int i16 = 0;
            while (true) {
                if (it5.hasNext()) {
                    Object next = it5.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        c0.p();
                        throw null;
                    }
                    AudioCacheInfo audioCacheInfoC = AudioCacheInfo.f146494J.c((v64) next, 1);
                    audioCacheInfoC.e();
                    audioCacheInfoC.f146504p = 9;
                    audioCacheInfoC.f146511w = i16;
                    ii3.e eVar = musicPickerRecommendDataFragment.f147075o;
                    if (eVar != null) {
                        j = eVar.f270324h;
                    }
                    audioCacheInfoC.f146512x = j;
                    arrayList.add(audioCacheInfoC);
                    i16 = i17;
                } else {
                    StringBuilder sb6 = new StringBuilder("handleResult:audioList size=");
                    sb6.append(it.size());
                    sb6.append(", mAdapter oldItemCount=");
                    oj3.c cVar2 = musicPickerRecommendDataFragment.f147079s;
                    sb6.append(cVar2 != null ? Integer.valueOf(cVar2.getItemCount()) : null);
                    m2.j(str, sb6.toString(), null);
                    oj3.c cVar3 = musicPickerRecommendDataFragment.f147079s;
                    if ((cVar3 != null && cVar3.getItemCount() == 0) && arrayList.isEmpty()) {
                        musicPickerRecommendDataFragment.Z();
                    } else {
                        musicPickerRecommendDataFragment.b0();
                        oj3.c cVar4 = musicPickerRecommendDataFragment.f147079s;
                        if (cVar4 != null) {
                            oj3.c.B0(cVar4, arrayList, false, 2, null);
                        }
                        if (musicPickerRecommendDataFragment.f147080t) {
                            oj3.c cVar5 = musicPickerRecommendDataFragment.f147079s;
                            if (cVar5 != null && cVar5.f320255J == 1) {
                                if (kotlin.jvm.internal.o.b(cVar5 != null ? cVar5.I : null, "")) {
                                    musicPickerRecommendDataFragment.q0();
                                }
                            }
                        }
                    }
                    if (musicPickerRecommendDataFragment.f147078r && (vVar = ii3.v.f270415i) != null) {
                        ii3.e eVar2 = musicPickerRecommendDataFragment.f147075o;
                        vVar.f270420d = eVar2 != null ? eVar2.f270324h : -1L;
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
