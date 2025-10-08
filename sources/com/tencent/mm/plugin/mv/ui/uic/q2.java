package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import wq4.i72;

/* loaded from: classes9.dex */
public final class q2 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvSongInfoUIC f142563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142565c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f142566d;

    public q2(MusicMvSongInfoUIC musicMvSongInfoUIC, xa3.u uVar, MusicMvMainUIC musicMvMainUIC, n0 n0Var) {
        this.f142563a = musicMvSongInfoUIC;
        this.f142564b = uVar;
        this.f142565c = musicMvMainUIC;
        this.f142566d = n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        xa3.u uVar;
        int i16 = z16 ? 3 : 1;
        MusicMvSongInfoUIC musicMvSongInfoUIC = this.f142563a;
        i72 i72Var = musicMvSongInfoUIC.f142184d;
        if (i72Var == null || (uVar = this.f142564b) == null) {
            return;
        }
        int i17 = musicMvSongInfoUIC.f142187g ? 1 : 2;
        xa3.j0 j0Var = xa3.j0.f421921a;
        Activity context = this.f142565c.getContext();
        n0 n0Var = this.f142566d;
        j0Var.f(context, i72Var, uVar, 4, i16, 6, i17, n0Var.D3(), n0Var.B3(), n0Var.C3(), n0Var.E);
    }
}
