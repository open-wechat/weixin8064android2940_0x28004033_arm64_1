package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.FinderGameRedDotEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.kr2;

/* loaded from: classes9.dex */
class FindMoreGameRedLogic$1 extends IListener<FinderGameRedDotEvent> {

    /* renamed from: d */
    public final /* synthetic */ x5 f185096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindMoreGameRedLogic$1(x5 x5Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f185096d = x5Var;
        this.__eventId = -550720006;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        final FinderGameRedDotEvent finderGameRedDotEvent = (FinderGameRedDotEvent) iEvent;
        if (!this.f185096d.b()) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.FindMoreGameRedLogic$1$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.ui.base.preference.h0 h0Var;
                FindMoreGameRedLogic$1 findMoreGameRedLogic$1 = this.f185094d;
                FinderGameRedDotEvent finderGameRedDotEvent2 = finderGameRedDotEvent;
                synchronized (findMoreGameRedLogic$1.f185096d.f199156b) {
                    FindMoreFriendsUI findMoreFriendsUI = findMoreGameRedLogic$1.f185096d.f199155a;
                    if (findMoreFriendsUI != null && (h0Var = findMoreFriendsUI.f185066w) != null) {
                        GameIconViewTipPreference gameIconViewTipPreference = (GameIconViewTipPreference) h0Var.h("more_tab_game_recommend");
                        if (gameIconViewTipPreference == null) {
                            return;
                        }
                        int i16 = finderGameRedDotEvent2.f51626g.f213406a;
                        if (3 == i16 || i16 == 2) {
                            if (3 == i16) {
                                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("Game.Entrance");
                            }
                            gameIconViewTipPreference.i(false);
                        } else if (1 == i16) {
                            kr2 kr2VarG0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("Game.Entrance");
                            if (kr2VarG0 == null) {
                                return;
                            } else {
                                findMoreGameRedLogic$1.f185096d.f199155a.e0(kr2VarG0, gameIconViewTipPreference, false, true, true, null);
                            }
                        }
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreGameRedLogic", "findMoreFriendsUI get screen fail", null);
                }
            }
        });
        return false;
    }
}
