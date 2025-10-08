package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;

/* loaded from: classes7.dex */
public class se extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192390s;

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Z(nx4.c r16, com.tencent.mm.storage.i8 r17) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.se.Z(nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44665x0);
        pe peVar = new pe();
        peVar.a(ziVar, false);
        ziVar.setTag(peVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRemittanceTo", "[onCreateContextMenu] content == null", null);
            return false;
        }
        g4Var.c(iC, 100, 0, this.f192390s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = new WalletQueryRemittanceStatusEvent();
        walletQueryRemittanceStatusEvent.f52312g.f214534a = qVarU.K0;
        walletQueryRemittanceStatusEvent.e();
        int i16 = walletQueryRemittanceStatusEvent.f52313h.f214618a;
        if (i16 <= 0) {
            i16 = qVarU.H0;
        }
        if (i16 != 1 && i16 != 21 && i16 != 7 && i16 != 27) {
            return false;
        }
        if ((i8Var.S0() != 2 && i8Var.S0() != 3 && i8Var.k2() != 1) || !a0.H(i8Var, this.f192390s) || !a0.F(i8Var.V0()) || this.f192390s.y()) {
            return false;
        }
        g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return Z(cVar, i8Var);
    }

    public final void a0(pe peVar) {
        peVar.clickArea.getPaddingLeft();
        peVar.clickArea.getPaddingTop();
        peVar.clickArea.getPaddingRight();
        peVar.clickArea.getPaddingBottom();
        peVar.clickArea.setBackgroundResource(R.drawable.f37885k9);
        peVar.clickArea.setPadding(0, 0, 0, 0);
        if (peVar.f192064e != null) {
            if (com.tencent.mm.ui.oj.C()) {
                peVar.f192061b.setAlpha(0.3f);
                peVar.f192062c.setAlpha(0.3f);
                peVar.f192063d.setAlpha(0.3f);
                peVar.f192066g.setAlpha(0.3f);
                peVar.f192067h.setAlpha(0.3f);
            } else {
                peVar.f192061b.setAlpha(1.0f);
                peVar.f192062c.setAlpha(1.0f);
                peVar.f192063d.setAlpha(1.0f);
                peVar.f192066g.setAlpha(0.8f);
                peVar.f192067h.setAlpha(0.8f);
            }
            peVar.f192064e.setBackgroundResource(R.color.a9e);
            peVar.f192065f.setVisibility(0);
        }
    }

    public final void b0(pe peVar) {
        if (peVar.f192064e != null) {
            if (com.tencent.mm.ui.oj.C()) {
                peVar.f192061b.setAlpha(0.8f);
                peVar.f192062c.setAlpha(0.8f);
                peVar.f192063d.setAlpha(0.8f);
                peVar.f192066g.setAlpha(0.5f);
                peVar.f192067h.setAlpha(0.5f);
            } else {
                peVar.f192061b.setAlpha(1.0f);
                peVar.f192062c.setAlpha(1.0f);
                peVar.f192063d.setAlpha(1.0f);
                peVar.f192066g.setAlpha(0.8f);
                peVar.f192067h.setAlpha(0.8f);
            }
            peVar.f192064e.setBackgroundResource(R.color.a9e);
            peVar.f192065f.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return ue.b(i8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0366  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r24, nx4.c r25, com.tencent.mm.storage.i8 r26, java.lang.String r27) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.se.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
