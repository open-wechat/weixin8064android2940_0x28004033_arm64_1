package com.tencent.mm.plugin.luckymoney.ui;

import android.media.SoundPool;

/* loaded from: classes10.dex */
public final class k9 implements SoundPool.OnLoadCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138479b;

    public k9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138478a = luckyMoneyNewDetailUI;
        this.f138479b = z0Var;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i16, int i17) {
        if (i17 == 0) {
            int[] iArr = this.f138478a.M;
            if (iArr == null) {
                kotlin.jvm.internal.o.o("soundId");
                throw null;
            }
            if (i16 == iArr[0]) {
                soundPool.play(i16, 1.0f, 1.0f, 0, 0, 1.0f);
                return;
            }
            if (iArr == null) {
                kotlin.jvm.internal.o.o("soundId");
                throw null;
            }
            if (i16 != iArr[1] || this.f138479b.f137031q < 19000) {
                return;
            }
            soundPool.play(i16, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }
}
