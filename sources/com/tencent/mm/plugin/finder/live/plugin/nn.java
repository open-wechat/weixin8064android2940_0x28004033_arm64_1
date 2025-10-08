package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Vibrator;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftSendBtn;

/* loaded from: classes3.dex */
public final class nn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f107590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ld2.j f107591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn(no noVar, int i16, ld2.j jVar) {
        super(0);
        this.f107590d = noVar;
        this.f107591e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        no noVar = this.f107590d;
        noVar.getClass();
        qb2.w6.f335063a.h(noVar.f107597r, false);
        if (noVar.f107597r != null) {
            Object obj = noVar.f107596q;
            if (obj instanceof Vibrator) {
                ((Vibrator) obj).vibrate(50L);
            }
            FinderLiveGiftSendBtn finderLiveGiftSendBtn = noVar.f107593J;
            ah0.v.B(finderLiveGiftSendBtn.singleClickPagTask);
            finderLiveGiftSendBtn.c(this.f107591e == ld2.j.f297683g);
        }
        return oh5.f0.f319900a;
    }
}
