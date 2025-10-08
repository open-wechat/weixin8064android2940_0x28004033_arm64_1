package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;

/* loaded from: classes10.dex */
public final class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa3.q f142268f;

    public c4(h4 h4Var, int i16, xa3.q qVar) {
        this.f142266d = h4Var;
        this.f142267e = i16;
        this.f142268f = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h4 h4Var = this.f142266d;
        g3 g3Var = h4Var.f142356r;
        if (g3Var != null) {
            int i16 = MusicMvMakerUI.f142053v;
            MusicMVCardChooseView musicMVCardChooseViewQ6 = ((bb3.c0) g3Var).f14004a.Q6();
            if (musicMVCardChooseViewQ6 != null) {
                musicMVCardChooseViewQ6.k();
            }
        }
        g3 g3Var2 = h4Var.f142356r;
        if (g3Var2 != null) {
            ((bb3.c0) g3Var2).a(this.f142267e, this.f142268f, true, null);
        }
    }
}
