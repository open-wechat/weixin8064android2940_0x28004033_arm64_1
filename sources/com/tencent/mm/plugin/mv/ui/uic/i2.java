package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import wq4.i72;

/* loaded from: classes9.dex */
public final class i2 implements jb3.a {

    /* renamed from: a */
    public final /* synthetic */ MusicMvMainUIC f142385a;

    public i2(MusicMvMainUIC musicMvMainUIC) {
        this.f142385a = musicMvMainUIC;
    }

    @Override // jb3.a
    public void a(Long l16, String str, long j16) {
        xa3.u uVarB3;
        if (l16 == null || str == null) {
            uVarB3 = null;
        } else {
            uVarB3 = MusicMvMainUIC.B3(this.f142385a, l16.longValue(), str);
        }
        xa3.u uVar = uVarB3;
        xa3.f0 f0Var = xa3.f0.f421891a;
        i72 i72Var = xa3.f0.f421899i;
        Activity activity = xa3.f0.f421910t;
        if (i72Var == null || activity == null) {
            return;
        }
        xa3.j0.f421921a.d(activity, i72Var, uVar, 6, j16);
    }

    @Override // jb3.a
    public void b(Long l16, String str, long j16) {
        xa3.u uVarB3;
        if (l16 == null || str == null) {
            uVarB3 = null;
        } else {
            uVarB3 = MusicMvMainUIC.B3(this.f142385a, l16.longValue(), str);
        }
        xa3.u uVar = uVarB3;
        xa3.f0 f0Var = xa3.f0.f421891a;
        i72 i72Var = xa3.f0.f421899i;
        Activity activity = xa3.f0.f421910t;
        if (i72Var == null || activity == null) {
            return;
        }
        xa3.j0.f421921a.d(activity, i72Var, uVar, 7, j16);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007f  */
    @Override // jb3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r24, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.i2.c(long, java.lang.String):void");
    }
}
