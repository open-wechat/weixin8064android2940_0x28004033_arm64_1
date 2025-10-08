package com.tencent.mm.ui.chatting;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class h8 implements rx1.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189589a;

    public h8(ChattingUIFragment chattingUIFragment) {
        this.f189589a = chattingUIFragment;
    }

    @Override // rx1.e
    public void a(View view, int i16, int i17, int i18) {
        ChattingUIFragment chattingUIFragment;
        hx4.w wVar;
        if (view != null && i17 >= 0 && i18 > 0 && (wVar = (chattingUIFragment = this.f189589a).f186639s) != null) {
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            ViewGroup viewGroupD = chattingUIFragment.f186640t.d();
            ux1.m mVar = ux1.m.f376750d;
            ((dz0.a8) i9Var).Ba(viewGroupD, wVar, 0, i17, i18, 2L, "temp_6", 1, false);
        }
    }

    @Override // rx1.e
    public void b(View view, int i16, int i17) {
        ChattingUIFragment chattingUIFragment;
        hx4.w wVar;
        if (view == null || (wVar = (chattingUIFragment = this.f189589a).f186639s) == null) {
            return;
        }
        pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
        ViewGroup viewGroupD = chattingUIFragment.f186640t.d();
        ux1.m mVar = ux1.m.f376750d;
        ((dz0.a8) i9Var).Ba(viewGroupD, wVar, 0, i16, i17, 2L, "temp_6", 1, false);
    }
}
