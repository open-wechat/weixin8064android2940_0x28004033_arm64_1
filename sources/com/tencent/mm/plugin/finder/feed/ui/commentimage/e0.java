package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dl.va;
import fk2.f3;
import java.util.ArrayList;
import jm2.m1;
import nt0.kc;
import pp2.k9;
import sf2.c2;
import wq4.al2;
import wq4.gb;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(1);
        this.f104081d = finderCommentImageFlowUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = FinderCommentImageFlowUI.R;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104081d;
        b1 b1VarU6 = finderCommentImageFlowUI.U6();
        b1VarU6.getClass();
        ArrayList arrayList = b1VarU6.f104061n;
        if (iIntValue >= 0 && iIntValue < arrayList.size()) {
            Object obj2 = arrayList.get(iIntValue);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            sf2.y0 y0Var = (sf2.y0) obj2;
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            c0Var.f292771d = m1.f281151h.i(b1VarU6.B3().getId(), y0Var.f355659d, b1VarU6.f104056f);
            m2.j("FinderCommentImageFlowViewModel", "[onLikeComment] position=" + iIntValue + " isLike=" + c0Var.f292771d + " commentObj=" + y0Var.f355659d, null);
            c0Var.f292771d = c0Var.f292771d ^ true;
            d05.z zVar = d05.z.f207384a;
            al2 al2VarJ3 = ((jz) zVar.a(finderCommentImageFlowUI).a(jz.class)).J3();
            boolean zC = j42.i0.C(b1VarU6.B3().getFeedObject());
            if (zC) {
                if (c0Var.f292771d) {
                    ld0 ld0Var = y0Var.f355659d;
                    ld0Var.u1(ld0Var.I0() | 1);
                    FinderCommentInfo finderCommentInfoD0 = y0Var.f355659d.D0();
                    gb gbVar = new gb();
                    gbVar.set(0, Long.valueOf(kc.a() / 1000));
                    finderCommentInfoD0.setAuthor_reaction_info(gbVar);
                } else {
                    ld0 ld0Var2 = y0Var.f355659d;
                    ld0Var2.u1(ld0Var2.I0() & (-2));
                }
            }
            c2.a(c2.f355287a, al2VarJ3, b1VarU6.B3().getId(), b1VarU6.B3().getObjectNonceId(), y0Var.f355659d, c0Var.f292771d, b1VarU6.f104056f, zC, null, 0, FinderMsgContract.f115902a.d(null, 0, y0Var.D, y0Var.f355659d.F0(), y0Var.f355670r, y0Var.f355659d.Q0()), new v0(new y0(b1VarU6, y0Var, c0Var)), 384, null);
            Object objA = zVar.a(finderCommentImageFlowUI).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            g42.d dVarR = k9.R((k9) objA, 0, 1, null);
            if (dVarR != null) {
                long id6 = b1VarU6.B3().getId();
                boolean z16 = c0Var.f292771d;
                dVarR.a(new g42.a(15, id6));
                if (z16) {
                    dVarR.a(new g42.a(27, id6));
                } else {
                    dVarR.a(new g42.a(28, id6));
                }
            }
            long id7 = b1VarU6.B3().getId();
            long itemId = y0Var.getItemId();
            boolean z17 = c0Var.f292771d;
            FinderCommentChangeEvent finderCommentChangeEvent = new FinderCommentChangeEvent();
            va vaVar = finderCommentChangeEvent.f51611g;
            vaVar.f214343a = id7;
            vaVar.f214344b = itemId;
            vaVar.f214345c = z17 ? kd0.X : kd0.Y;
            finderCommentChangeEvent.e();
            ((f3) bv4.n0.c(f3.class)).ke(c0Var.f292771d, y0Var.f355659d.y0());
        } else {
            m2.j("FinderCommentImageFlowViewModel", "onLikeComment position: " + iIntValue, null);
        }
        return oh5.f0.f319900a;
    }
}
