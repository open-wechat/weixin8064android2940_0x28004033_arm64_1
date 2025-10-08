package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import gf5.bc0;
import gf5.w00;
import java.lang.ref.WeakReference;
import urgen.ur_0025.UR_5D5A;

/* loaded from: classes9.dex */
public class dg extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TingChatRoomView f190812b;

    public static void b(a0 a0Var, dg dgVar, com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, String str) {
        if (dgVar == null) {
            return;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        TingChatRoomView tingChatRoomView = dgVar.f190812b;
        tingChatRoomView.getClass();
        tingChatRoomView.b(f94.k.f227549d);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingChatRoomItemHolder", "null == content", null);
            return;
        }
        if (118 == qVarU.f347435i) {
            x74.b bVar = (x74.b) qVarU.x(x74.b.class);
            dgVar.f190812b.setCategoryId(bVar.f421290e);
            dgVar.f190812b.setContainerBackgroundColor(cVar.g().getResources().getColor(R.color.f35335f));
            dgVar.f190812b.c(x74.d.d(cVar.g(), qVarU.f347423f, bVar.f421291f, bVar.f421292g));
            c(dgVar.f190812b, bVar.f421290e);
            dgVar.clickArea.setTag(new gt(i8Var, cVar.B(), dgVar, null));
            dgVar.clickArea.setOnClickListener(a0Var.s(cVar));
            dgVar.clickArea.setOnLongClickListener(a0Var.q(cVar));
            dgVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            dgVar.clickArea.addOnAttachStateChangeListener(new eg(dgVar, bVar));
        }
    }

    public static void c(TingChatRoomView tingChatRoomView, final String categoryId) {
        b94.e2 e2VarO0;
        final WeakReference weakReference = new WeakReference(tingChatRoomView);
        vj.k9 k9Var = (vj.k9) bv4.n0.c(vj.k9.class);
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.chatting.viewitems.dg$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                w00 w00Var = (w00) obj;
                TingChatRoomView tingChatRoomView2 = (TingChatRoomView) weakReference.get();
                if (w00Var == null || tingChatRoomView2 == null) {
                    return null;
                }
                if (!categoryId.equals(tingChatRoomView2.getCategoryId())) {
                    return null;
                }
                tingChatRoomView2.b(w00Var.f245673t ? f94.k.f227550e : f94.k.f227551f);
                return null;
            }
        };
        ((pa0.m4) k9Var).getClass();
        kotlin.jvm.internal.o.g(categoryId, "categoryId");
        b94.v1 v1Var = b94.w1.f13530d;
        b94.u1 u1VarA = v1Var.a();
        bc0 bc0Var = bc0.TingChatRoom;
        b94.c0 c0VarT1 = null;
        b94.n1 n1VarG0 = u1VarA != null ? ((b94.w1) u1VarA).g0(bc0Var) : null;
        if (n1VarG0 == null) {
            b94.u1 u1VarA2 = v1Var.a();
            n1VarG0 = u1VarA2 != null ? ((b94.w1) u1VarA2).j0(bc0Var) : null;
        }
        if (n1VarG0 != null && (e2VarO0 = ((b94.p1) n1VarG0).o0()) != null) {
            c0VarT1 = ((b94.k2) e2VarO0).t1();
        }
        if (c0VarT1 != null) {
            b94.v0 v0Var = new b94.v0();
            v0Var.f13525o = lVar;
            UR_5D5A.UR_7B41(((b94.d0) c0VarT1).getCppPointer(), categoryId, v0Var);
        }
    }

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.f190812b = (TingChatRoomView) view.findViewById(R.id.skp);
        this.clickArea = view.findViewById(R.id.bkg);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        if (!z16) {
        }
        return this;
    }
}
