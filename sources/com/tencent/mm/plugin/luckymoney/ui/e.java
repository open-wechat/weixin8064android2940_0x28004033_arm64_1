package com.tencent.mm.plugin.luckymoney.ui;

import android.os.CountDownTimer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class e extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f138200a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, long j16, long j17) {
        super(j16, j17);
        this.f138200a = fVar;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        i iVar = this.f138200a.f138252e.f137264i;
        if (iVar != null) {
            LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = (LuckyMoneyAutoScrollView) iVar;
            if (luckyMoneyAutoScrollView.f137282x) {
                return;
            }
            luckyMoneyAutoScrollView.f137282x = true;
            com.tencent.mm.sdk.platformtools.x3.h(new k(luckyMoneyAutoScrollView));
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        LuckyMoneyAutoScrollItem luckyMoneyAutoScrollItem = this.f138200a.f138252e;
        int i16 = luckyMoneyAutoScrollItem.f137262g + 1;
        luckyMoneyAutoScrollItem.f137262g = i16;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyAutoScrollItem, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyAutoScrollItem$1$1", "onTick", "(J)V", "Undefined", "smoothScrollToPosition", "(I)V");
        luckyMoneyAutoScrollItem.smoothScrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(luckyMoneyAutoScrollItem, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyAutoScrollItem$1$1", "onTick", "(J)V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
