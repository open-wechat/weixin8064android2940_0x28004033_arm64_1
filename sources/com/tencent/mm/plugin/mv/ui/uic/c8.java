package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.i72;

/* loaded from: classes9.dex */
public final class c8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f142272d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvSongInfoUIC f142273e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f142274f;

    /* renamed from: g */
    public final /* synthetic */ xa3.u f142275g;

    /* renamed from: h */
    public final /* synthetic */ n0 f142276h;

    public c8(int i16, MusicMvSongInfoUIC musicMvSongInfoUIC, ViewGroup viewGroup, xa3.u uVar, n0 n0Var) {
        this.f142272d = i16;
        this.f142273e = musicMvSongInfoUIC;
        this.f142274f = viewGroup;
        this.f142275g = uVar;
        this.f142276h = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("song_copyright_ll onClick, position:");
        sb6.append(this.f142272d);
        sb6.append(", snapPositin:");
        com.tencent.mm.plugin.mv.ui.view.i iVar = this.f142273e.f142185e;
        sb6.append(iVar != null ? Integer.valueOf(iVar.f143051m) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", sb6.toString(), null);
        ViewGroup viewGroup = this.f142274f;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i72 i72Var = ((n0) zVar.a((AppCompatActivity) context).a(n0.class)).f142495i;
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) zVar2.a((AppCompatActivity) context2).a(MusicMvMainUIC.class);
        xa3.u uVar = this.f142275g;
        n0 n0Var = this.f142276h;
        int iF3 = musicMvMainUIC.F3(i72Var, new b8(i72Var, uVar, viewGroup, n0Var));
        if (iF3 != 7 && uVar != null) {
            xa3.j0 j0Var = xa3.j0.f421921a;
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            j0Var.f(context3, i72Var, uVar, 2, iF3, 2, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var.D3(), (576 & 256) != 0 ? 1 : n0Var.B3(), (576 & 512) != 0 ? "" : n0Var.C3(), (576 & 1024) != 0 ? 2 : n0Var.E);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
