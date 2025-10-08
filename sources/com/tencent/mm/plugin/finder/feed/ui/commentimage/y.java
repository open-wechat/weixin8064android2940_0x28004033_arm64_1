package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dl.va;
import java.util.Iterator;
import nt0.kc;
import wq4.gb;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentChangeEvent f104154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderCommentChangeEvent finderCommentChangeEvent, FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(0);
        this.f104154d = finderCommentChangeEvent;
        this.f104155e = finderCommentImageFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentChangeEvent finderCommentChangeEvent = this.f104154d;
        int i16 = finderCommentChangeEvent.f51611g.f214345c;
        int i17 = kd0.X;
        va vaVar = finderCommentChangeEvent.f51611g;
        int i18 = -1;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104155e;
        if (i16 == i17) {
            int i19 = FinderCommentImageFlowUI.R;
            Iterator it = finderCommentImageFlowUI.U6().f104061n.iterator();
            int i26 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((sf2.y0) it.next()).getItemId() == vaVar.f214344b) {
                    i18 = i26;
                    break;
                }
                i26++;
            }
            if (i18 >= 0) {
                Object obj = finderCommentImageFlowUI.U6().f104061n.get(i18);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                sf2.y0 y0Var = (sf2.y0) obj;
                if (j42.i0.C(finderCommentImageFlowUI.U6().B3().getFeedObject())) {
                    ld0 ld0Var = y0Var.f355659d;
                    ld0Var.u1(ld0Var.I0() | 1);
                    FinderCommentInfo finderCommentInfoD0 = y0Var.f355659d.D0();
                    gb gbVar = new gb();
                    gbVar.set(0, Long.valueOf(kc.a() / 1000));
                    finderCommentInfoD0.setAuthor_reaction_info(gbVar);
                }
                WxRecyclerAdapter wxRecyclerAdapter = finderCommentImageFlowUI.f104027u;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyItemChanged(i18, 1);
                }
            }
        } else if (i16 == kd0.Y) {
            int i27 = FinderCommentImageFlowUI.R;
            Iterator it5 = finderCommentImageFlowUI.U6().f104061n.iterator();
            int i28 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((sf2.y0) it5.next()).getItemId() == vaVar.f214344b) {
                    i18 = i28;
                    break;
                }
                i28++;
            }
            if (i18 >= 0) {
                Object obj2 = finderCommentImageFlowUI.U6().f104061n.get(i18);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                sf2.y0 y0Var2 = (sf2.y0) obj2;
                if (j42.i0.C(finderCommentImageFlowUI.U6().B3().getFeedObject())) {
                    ld0 ld0Var2 = y0Var2.f355659d;
                    ld0Var2.u1(ld0Var2.I0() & (-2));
                }
                WxRecyclerAdapter wxRecyclerAdapter2 = finderCommentImageFlowUI.f104027u;
                if (wxRecyclerAdapter2 != null) {
                    wxRecyclerAdapter2.notifyItemChanged(i18, 1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
