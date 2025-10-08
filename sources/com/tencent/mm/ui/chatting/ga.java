package com.tencent.mm.ui.chatting;

import android.view.MotionEvent;
import com.tencent.mm.ui.chatting.view.MMChattingListView;

/* loaded from: classes7.dex */
public final class ga extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f188572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(ia iaVar) {
        super(1);
        this.f188572d = iaVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent it = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ia iaVar = this.f188572d;
        boolean zJ3 = false;
        if (iaVar.I3()) {
            if (it.getAction() == 0) {
                iaVar.f189631w = iaVar.a4(iaVar.L3().A, (int) it.getRawX(), (int) it.getRawY());
            }
            if (iaVar.f189631w) {
                iaVar.L3();
                ChattingUIFragment chattingUIFragmentL3 = iaVar.L3();
                MMChattingListView mMChattingListView = chattingUIFragmentL3.A;
                if (mMChattingListView != null && mMChattingListView.E0() && chattingUIFragmentL3.A.getIsTopShowAll()) {
                    zJ3 = true;
                }
            } else {
                zJ3 = iaVar.J3(it);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenChattingUIC", "dialogCanPullDown:   isDownInListViewArea:" + iaVar.f189631w + "  result:" + zJ3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenChattingUIC", "[+] dialogCanPullDown: pull down to dismiss was disabled by " + iaVar.getClass().getName() + '.', null);
        }
        return Boolean.valueOf(zJ3);
    }
}
