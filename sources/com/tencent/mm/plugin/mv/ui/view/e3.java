package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes13.dex */
public final class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143014d;

    public e3(MusicMvLyricView musicMvLyricView) {
        this.f143014d = musicMvLyricView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        androidx.recyclerview.widget.h3 h3VarO0;
        int i17;
        androidx.recyclerview.widget.h3 h3VarO02;
        MusicMvLyricView musicMvLyricView = this.f143014d;
        int i18 = musicMvLyricView.f142883u;
        LinearLayoutManager linearLayoutManager = musicMvLyricView.f142871f;
        Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.w()) : null;
        kotlin.jvm.internal.o.e(numValueOf, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = numValueOf.intValue();
        int i19 = 0;
        if (iIntValue >= 0 && (i17 = i18 - iIntValue) > 0) {
            int i26 = i18 - 1;
            int i27 = 0;
            while (iIntValue < i26) {
                WxRecyclerView wxRecyclerView = musicMvLyricView.lyricRv;
                i27++;
                musicMvLyricView.d((wxRecyclerView == null || (h3VarO02 = wxRecyclerView.o0(iIntValue)) == null) ? null : h3VarO02.itemView, i27 / i17);
                iIntValue++;
            }
        }
        LinearLayoutManager linearLayoutManager2 = musicMvLyricView.f142871f;
        Integer numValueOf2 = linearLayoutManager2 != null ? Integer.valueOf(linearLayoutManager2.w()) : null;
        kotlin.jvm.internal.o.e(numValueOf2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = numValueOf2.intValue();
        if (iIntValue2 < 0 || (i16 = iIntValue2 - i18) <= 0) {
            return;
        }
        while (true) {
            i18++;
            if (i18 >= iIntValue2) {
                return;
            }
            WxRecyclerView wxRecyclerView2 = musicMvLyricView.lyricRv;
            i19++;
            float f16 = i16;
            musicMvLyricView.d((wxRecyclerView2 == null || (h3VarO0 = wxRecyclerView2.o0(i18)) == null) ? null : h3VarO0.itemView, (f16 - i19) / f16);
        }
    }
}
