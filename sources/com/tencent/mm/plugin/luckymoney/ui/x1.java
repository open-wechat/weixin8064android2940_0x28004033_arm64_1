package com.tencent.mm.plugin.luckymoney.ui;

import android.media.SoundPool;

/* loaded from: classes10.dex */
public class x1 implements SoundPool.OnLoadCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f139001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f139002b;

    public x1(LuckyMoneyDetailUI luckyMoneyDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f139002b = luckyMoneyDetailUI;
        this.f139001a = z0Var;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(SoundPool soundPool, int i16, int i17) {
        if (i17 == 0) {
            int[] iArr = this.f139002b.M;
            if (i16 == iArr[0]) {
                soundPool.play(i16, 1.0f, 1.0f, 0, 0, 1.0f);
            } else {
                if (i16 != iArr[1] || this.f139001a.f137031q < 19000) {
                    return;
                }
                soundPool.play(i16, 1.0f, 1.0f, 0, 0, 1.0f);
            }
        }
    }
}
