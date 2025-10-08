package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import wq4.rt4;

/* loaded from: classes7.dex */
public class ge extends a0 implements tz4.a {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44563tt);
        oe oeVar = new oe();
        oeVar.a(ziVar);
        ziVar.setTag(oeVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0110 A[Catch: Exception -> 0x0245, TRY_ENTER, TryCatch #2 {Exception -> 0x0245, blocks: (B:11:0x00e6, B:22:0x0110, B:25:0x0167, B:26:0x0176, B:29:0x0193, B:31:0x019c, B:33:0x01a5, B:36:0x01af, B:38:0x01b8, B:23:0x013e), top: B:75:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0167 A[Catch: Exception -> 0x0245, TryCatch #2 {Exception -> 0x0245, blocks: (B:11:0x00e6, B:22:0x0110, B:25:0x0167, B:26:0x0176, B:29:0x0193, B:31:0x019c, B:33:0x01a5, B:36:0x01af, B:38:0x01b8, B:23:0x013e), top: B:75:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0201 A[Catch: Exception -> 0x0243, TryCatch #3 {Exception -> 0x0243, blocks: (B:40:0x01cb, B:43:0x01f8, B:45:0x0201, B:46:0x0205, B:48:0x020b, B:50:0x021d, B:52:0x0222, B:51:0x0220), top: B:77:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0335 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z(nx4.c r22, com.tencent.mm.storage.i8 r23, wq4.rt4 r24, int r25, com.tencent.mm.ui.chatting.viewitems.oe r26) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 875
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ge.Z(nx4.c, com.tencent.mm.storage.i8, wq4.rt4, int, com.tencent.mm.ui.chatting.viewitems.oe):void");
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return new ne(cVar, i8Var);
    }

    @Override // tz4.a
    public void d(final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var, String str, tz4.w0 w0Var) {
        String strJ = i8Var.j();
        ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).getClass();
        final rt4 rt4VarE = v55.s0.e(strJ);
        int size = rt4VarE.f409277e.size();
        boolean zPa = ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).Pa(i8Var.getMsgId(), i8Var.V0());
        com.tencent.mm.ui.chatting.component.j8 j8Var = (com.tencent.mm.ui.chatting.component.j8) ((hx4.h0) cVar.f315255c.a(hx4.h0.class));
        j8Var.getClass();
        boolean z16 = j8Var.f187577g;
        HashMap map = j8Var.f187581n;
        if (zPa || z16) {
            map.put(Long.valueOf(i8Var.getMsgId()), Integer.valueOf(size));
        } else {
            map.put(Long.valueOf(i8Var.getMsgId()), Integer.valueOf(size - 1));
            com.tencent.mm.storage.i8 i8Var2 = j8Var.f187582o;
            if (i8Var.getMsgId() > (i8Var2 != null ? i8Var2.getMsgId() : 0L)) {
                j8Var.f187582o = i8Var;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgPat", "content:%s, talker:%s, recordNum:%d", com.tencent.mm.sdk.platformtools.x8.G1(strJ), rt4VarE.f409276d, Integer.valueOf(size));
        if (size > 0) {
            com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(str);
            boolean z17 = false;
            if (size < 5 || i8VarB6.getMsgId() == i8Var.getMsgId()) {
                zPa = false;
            }
            final com.tencent.mm.ui.chatting.component.ed edVar = (com.tencent.mm.ui.chatting.component.ed) cVar.f315255c.a(com.tencent.mm.ui.chatting.component.ed.class);
            if (edVar != null) {
                if (((HashSet) ((com.tencent.mm.ui.chatting.component.h5) edVar).f187474e).contains(Long.valueOf(i8Var.getMsgId()))) {
                    z17 = true;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgPat", "need fold %s, hasExpanded %s", Boolean.valueOf(zPa), Boolean.valueOf(z17));
            final boolean z18 = zPa & (true ^ z17);
            final int i16 = z18 ? 3 : size;
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.ge$$a
                @Override // tz4.r0
                public final void a(g0 g0Var) throws Exception {
                    ge geVar = this.f191090a;
                    nx4.c cVar2 = cVar;
                    com.tencent.mm.storage.i8 i8Var3 = i8Var;
                    oe oeVar = (oe) g0Var;
                    geVar.Z(cVar2, i8Var3, rt4VarE, i16, oeVar);
                    oeVar.f191985c.setTag(new gt(i8Var3, (String) null));
                    if (!z18) {
                        oeVar.f191985c.setVisibility(8);
                    } else {
                        oeVar.f191985c.setVisibility(0);
                        oeVar.f191985c.setOnClickListener(new he(geVar, cVar2, edVar, oeVar));
                    }
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        d(cVar, i8Var, str, tz4.w0.a((oe) g0Var));
    }
}
