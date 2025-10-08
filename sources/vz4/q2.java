package vz4;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import aw0.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.repairer.config.openway.RepairerConfigMsgMenuOpenDisable;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.mk;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.zi;
import dl.d6;
import nt0.n8;
import nt0.s9;
import tw4.g4;

/* loaded from: classes7.dex */
public class q2 extends com.tencent.mm.ui.chatting.viewitems.a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387740s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzt);
        c3 c3Var = new c3();
        c3Var.a(ziVar, true);
        ziVar.setTag(c3Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        ((mk) ((hx4.d2) cVar.f315255c.a(hx4.d2.class))).j0(menuItem, i8Var);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var) {
        int i16;
        if (n8.b().F()) {
            int iC = ((gt) view.getTag()).c();
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.t2 t2VarG = aw0.m2.ya().g(i8Var.I0());
            g4Var.c(iC, 130, 0, view.getContext().getString(R.string.b3w), R.raw.icons_filled_volume_off);
            if (!s9.w(i8Var) && !s9.x(i8Var) && !s9.z(i8Var)) {
                g4Var.c(iC, 107, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            if (!s9.z(i8Var)) {
                g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            }
            int i17 = bs.x.f17578h0;
            if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMsgMenuOpenDisable()) == 0) && !((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(i8Var)) {
                ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                long msgId = i8Var.getMsgId();
                d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
                d6Var.f212577a = msgId;
                d6Var.f212578b = i8Var.V0();
                exDeviceHaveBindNetworkDeviceEvent.e();
                if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                    g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
                }
            }
            if (t2VarG != null && (((i16 = t2VarG.f9972i) == 199 || i16 == 199) && bu0.z.e() && !this.f387740s.D())) {
                g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
            }
            if (s9.z(i8Var) || s9.K(i8Var)) {
                g4Var.clear();
                g4Var.c(iC, 130, 0, view.getContext().getString(R.string.b3w), R.raw.icons_filled_volume_off);
            }
            h3 h3VarD = (!aw0.b3.s() || t2VarG == null) ? null : h3.f9767h.d(t2VarG.g());
            if (h3VarD != null && h3VarD.f9771b) {
                g4Var.clear();
            }
            if (!this.f387740s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3q), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p pVar) {
        return new p2(i8Var, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c cVar, i8 i8Var, String str) throws Resources.NotFoundException {
        this.f387740s = cVar;
        c3 c3Var = (c3) g0Var;
        c3.c(this, c3Var, i8Var, true, c3Var, cVar, R.drawable.bzt, q(cVar));
        p2 p2Var = (p2) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, c3Var, this, p2Var.f387735f, p2Var.f387736g);
    }
}
