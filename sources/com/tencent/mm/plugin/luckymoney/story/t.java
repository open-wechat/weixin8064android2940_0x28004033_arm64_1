package com.tencent.mm.plugin.luckymoney.story;

import android.view.MotionEvent;
import com.tencent.mm.plugin.luckymoney.ui.HorizontalLayoutManager;
import s65.l3;

/* loaded from: classes10.dex */
public class t implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.scaledLayout.b f137222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HorizontalLayoutManager f137223b;

    public t(EnvelopeAppBarLayout envelopeAppBarLayout, com.tencent.mm.plugin.luckymoney.scaledLayout.b bVar, HorizontalLayoutManager horizontalLayoutManager) {
        this.f137222a = bVar;
        this.f137223b = horizontalLayoutManager;
    }

    @Override // s65.l3
    public void a(MotionEvent motionEvent) {
    }

    @Override // s65.l3
    public boolean b(int i16, MotionEvent motionEvent, boolean z16) {
        if (motionEvent.getAction() == 0) {
            HorizontalLayoutManager horizontalLayoutManager = this.f137223b;
            com.tencent.mm.plugin.luckymoney.scaledLayout.b bVar = this.f137222a;
            bVar.f137060f = bVar.n(horizontalLayoutManager);
        }
        return z16;
    }
}
