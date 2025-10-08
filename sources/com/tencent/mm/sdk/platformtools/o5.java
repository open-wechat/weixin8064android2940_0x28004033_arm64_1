package com.tencent.mm.sdk.platformtools;

import android.media.AudioManager;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class o5 implements AudioManager.OnModeChangedListener {

    /* renamed from: a */
    public final /* synthetic */ p5 f182406a;

    public o5(p5 p5Var, k5 k5Var) {
        this.f182406a = p5Var;
    }

    @Override // android.media.AudioManager.OnModeChangedListener
    public void onModeChanged(int i16) {
        m2.j("MicroMsg.PhoneStatusWatcher", "onModeChanged, mode: %d", Integer.valueOf(i16));
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 0;
            }
        }
        if (((ArrayList) this.f182406a.f182423d).size() > 0) {
            for (l5 l5Var : (l5[]) ((ArrayList) this.f182406a.f182423d).toArray(new l5[((ArrayList) this.f182406a.f182423d).size()])) {
                l5Var.a(i17);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(n5.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((da3.n0) ((n5) ((zq.n) qVar.get()))).b(i17);
            }
        }
    }
}
