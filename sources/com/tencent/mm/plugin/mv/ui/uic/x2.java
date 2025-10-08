package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142709e;

    public x2(MusicMvMainUIC musicMvMainUIC, int i16) {
        this.f142708d = musicMvMainUIC;
        this.f142709e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvMainUIC musicMvMainUIC = this.f142708d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "post smooth scroll", null);
        WxRecyclerView wxRecyclerView = musicMvMainUIC.f142161f;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(this.f142709e));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC$scrollMvToPosition$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC$scrollMvToPosition$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
