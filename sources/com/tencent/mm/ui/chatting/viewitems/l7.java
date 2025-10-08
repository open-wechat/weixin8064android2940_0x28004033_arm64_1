package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class l7 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191703s;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View B(android.view.LayoutInflater r3, android.view.View r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L8
            java.lang.Object r0 = r4.getTag()
            if (r0 != 0) goto L30
        L8:
            com.tencent.mm.ui.chatting.viewitems.zi r4 = new com.tencent.mm.ui.chatting.viewitems.zi
            java.lang.Class<m00.k0> r0 = m00.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            m00.k0 r0 = (m00.k0) r0
            dz0.a7 r0 = (dz0.a7) r0
            int r0 = r0.sa()
            r1 = 1
            if (r0 != r1) goto L1f
            r0 = 2131493795(0x7f0c03a3, float:1.861108E38)
            goto L22
        L1f:
            r0 = 2131493794(0x7f0c03a2, float:1.8611078E38)
        L22:
            r4.<init>(r3, r0)
            com.tencent.mm.ui.chatting.viewitems.h7 r3 = new com.tencent.mm.ui.chatting.viewitems.h7
            r3.<init>()
            r3.a(r4, r1)
            r4.setTag(r3)
        L30:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.l7.B(android.view.LayoutInflater, android.view.View):android.view.View");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        m7.b(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f191703s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            if (!nt0.s9.z(i8Var)) {
                g4Var.c(iC, 116, 0, this.f191703s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
            }
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191703s) && a0.F(i8Var.V0()) && !this.f191703s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pp2.i iVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null) {
            Intent intent = new Intent();
            if ((iVar.f329481b.getInteger(25) & 4) > 0) {
                intent.putExtra("member_username", iVar.f329481b.getString(1));
            }
            intent.putExtra("feed_object_id", ah0.v.Y(iVar.f329481b.getString(0)));
            intent.putExtra("feed_object_nonceId", iVar.f329481b.getString(8));
            intent.putExtra("business_type", 0);
            intent.putExtra("finder_user_name", iVar.f329481b.getString(1));
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                intent.putExtra("report_scene", 2);
            } else {
                intent.putExtra("report_scene", 1);
            }
            intent.putExtra("from_user", i8Var.V0());
            intent.putExtra("key_from_user_name", xc0.a.a(i8Var));
            intent.putExtra("key_ec_source", iVar.f329481b.getString(24));
            intent.putExtra("key_source_comment_scene", iVar.f329481b.getInteger(29));
            if (iVar.f329481b.getByteString(26) != null) {
                intent.putExtra("key_share_byp_data", iVar.f329481b.getByteString(26).f181696a);
            }
            intent.putExtra("key_to_user_name", xc0.a.b(i8Var));
            intent.putExtra("tab_type", 6);
            if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Qe()) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(26, 2, 162, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.q(cVar.g(), intent);
            } else {
                m7.c(view, cVar, iVar, intent, true, com.tencent.mm.storage.d3.E4(i8Var.V0()), i8Var);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0463  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r35, nx4.c r36, com.tencent.mm.storage.i8 r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.l7.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
