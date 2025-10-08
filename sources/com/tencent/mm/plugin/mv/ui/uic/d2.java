package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class d2 implements com.tencent.mm.plugin.mv.ui.view.b {

    /* renamed from: a */
    public final /* synthetic */ MusicMvMainUIC f142280a;

    public d2(MusicMvMainUIC musicMvMainUIC) {
        this.f142280a = musicMvMainUIC;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.b
    public void a(int i16) {
        xa3.u uVar;
        androidx.recyclerview.widget.h3 h3VarO0;
        MusicMvMainUIC musicMvMainUIC = this.f142280a;
        View view = null;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onPageSettle:" + i16 + ", lastPos:" + musicMvMainUIC.f142167o, null);
        if (musicMvMainUIC.f142167o == i16) {
            return;
        }
        if (musicMvMainUIC.f142175w) {
            vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(musicMvMainUIC.getContext(), 7, vh4.class);
            if (vh4Var != null) {
                vh4Var.f412524d = 13;
            }
        }
        musicMvMainUIC.f142175w = false;
        WxRecyclerView wxRecyclerView = musicMvMainUIC.f142161f;
        if (wxRecyclerView != null && (h3VarO0 = wxRecyclerView.o0(i16)) != null) {
            view = h3VarO0.itemView;
        }
        AppCompatActivity activity = musicMvMainUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        s1 s1Var = (s1) zVar.a(activity).a(s1.class);
        ArrayList arrayList = musicMvMainUIC.f142162g;
        s1Var.I3(view, ((db3.e) arrayList.get(i16)).f209781d);
        AppCompatActivity activity2 = musicMvMainUIC.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        k0 k0Var = (k0) zVar.a(activity2).a(k0.class);
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        k0Var.C3(view, (db3.e) obj);
        MusicMvMainUIC.D3(musicMvMainUIC, i16);
        musicMvMainUIC.f142167o = i16;
        musicMvMainUIC.Q3(i16);
        db3.e eVar = (db3.e) ph5.n0.Y(arrayList, i16);
        if (eVar == null || (uVar = eVar.f209781d) == null) {
            return;
        }
        uVar.f421986w = 0L;
        uVar.f421987x = 0L;
    }
}
