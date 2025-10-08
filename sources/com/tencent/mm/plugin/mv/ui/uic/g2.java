package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142325d;

    public g2(MusicMvMainUIC musicMvMainUIC) {
        this.f142325d = musicMvMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.h3 h3VarO0;
        MusicMvMainUIC musicMvMainUIC = this.f142325d;
        MusicMvMainUIC.D3(musicMvMainUIC, musicMvMainUIC.f142167o);
        WxRecyclerView wxRecyclerView = musicMvMainUIC.f142161f;
        View view = (wxRecyclerView == null || (h3VarO0 = wxRecyclerView.o0(musicMvMainUIC.f142167o)) == null) ? null : h3VarO0.itemView;
        AppCompatActivity activity = musicMvMainUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        k0 k0Var = (k0) d05.z.f207384a.a(activity).a(k0.class);
        Object obj = musicMvMainUIC.f142162g.get(musicMvMainUIC.f142167o);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        k0Var.C3(view, (db3.e) obj);
    }
}
