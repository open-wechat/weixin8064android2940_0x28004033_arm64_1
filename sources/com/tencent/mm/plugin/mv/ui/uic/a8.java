package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.i72;

/* loaded from: classes9.dex */
public final class a8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f142218d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvSongInfoUIC f142219e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f142220f;

    /* renamed from: g */
    public final /* synthetic */ xa3.u f142221g;

    /* renamed from: h */
    public final /* synthetic */ n0 f142222h;

    public a8(int i16, MusicMvSongInfoUIC musicMvSongInfoUIC, ViewGroup viewGroup, xa3.u uVar, n0 n0Var) {
        this.f142218d = i16;
        this.f142219e = musicMvSongInfoUIC;
        this.f142220f = viewGroup;
        this.f142221g = uVar;
        this.f142222h = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick, position:");
        sb6.append(this.f142218d);
        sb6.append(", snapPositin:");
        MusicMvSongInfoUIC musicMvSongInfoUIC = this.f142219e;
        com.tencent.mm.plugin.mv.ui.view.i iVar = musicMvSongInfoUIC.f142185e;
        sb6.append(iVar != null ? Integer.valueOf(iVar.f143051m) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - musicMvSongInfoUIC.f142189i < 2000) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMvSongInfoUIC", "don't click again in 2s", null);
            ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        musicMvSongInfoUIC.f142189i = jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", "do getTicketToQQMusic", null);
        ViewGroup viewGroup = this.f142220f;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) zVar.a((AppCompatActivity) context).a(MusicMvMainUIC.class);
        musicMvMainUIC.getClass();
        iv0.r rVarB = iv0.m.b();
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        kotlin.jvm.internal.o.d(rVarB);
        s1VarD.g(new za3.o(rVarB, musicMvMainUIC.getActivity().hashCode()));
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i72 i72Var = ((n0) zVar2.a((AppCompatActivity) context2).a(n0.class)).f142495i;
        xa3.j0 j0Var = xa3.j0.f421921a;
        Context context3 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        xa3.u uVar = this.f142221g;
        n0 n0Var = this.f142222h;
        j0Var.f(context3, i72Var, uVar, 8, 1, 7, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var.D3(), (576 & 256) != 0 ? 1 : n0Var.B3(), (576 & 512) != 0 ? "" : n0Var.C3(), (576 & 1024) != 0 ? 2 : n0Var.E);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
