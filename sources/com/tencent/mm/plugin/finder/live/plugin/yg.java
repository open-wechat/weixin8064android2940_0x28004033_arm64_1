package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.ConcertTicketTextView;
import com.tencent.mm.ui.MMActivity;
import java.util.regex.Pattern;
import wq4.ox3;

/* loaded from: classes.dex */
public final class yg extends i {

    /* renamed from: p, reason: collision with root package name */
    public final MMActivity f109140p;

    /* renamed from: q, reason: collision with root package name */
    public final View f109141q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcertTicketTextView f109142r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f109143s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(MMActivity context, ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109140p = context;
        View viewFindViewById = root.findViewById(R.id.f40426bz2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109141q = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.ifs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109142r = (ConcertTicketTextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.evw);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109143s = (ImageView) viewFindViewById3;
    }

    public static final void s1(yg ygVar) {
        wq4.h40 h40Var = ((zd2.w0) ygVar.P0(zd2.w0.class)).f444290f;
        if (h40Var != null) {
            String str = ((zd2.v0) ygVar.P0(zd2.v0.class)).f444185n;
            bv4.m mVarC = bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = ygVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s00.x0.Ib((s00.x0) mVarC, context, h40Var, null, str, "2", 4, null);
            ac2.l.f2427a.b(ac2.a.f2360g);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_GOTO_TICKET")) {
            vg vgVar = new vg(this);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(vgVar, j16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        if (tg.f108418a[status.ordinal()] == 1 && ((zd2.w0) P0(zd2.w0.class)).f444291g) {
            t1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1() {
        String string;
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(((zd2.x0) P0(zd2.x0.class)).f444314n);
        long j16 = ((zd2.x0) P0(zd2.x0.class)).f444313m;
        ox3 ox3Var = (ox3) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(47);
        if (ox3Var == null || (string = ox3Var.getString(1)) == null) {
            string = "";
        }
        String str = string;
        long j17 = ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveConcertTicketPlugin", "#tryToShowTicket liveId=" + j17, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        if (qb2.nc.f334689e) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveConcertTicketPlugin", "#tryToShowTicket isAnchor, return.", null);
            K0(8);
        } else if (!((zd2.w0) P0(zd2.w0.class)).f444291g) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveConcertTicketPlugin", "#tryToShowTicket isHopeShowTicketWindowNow not, return.", null);
            K0(8);
        } else if (((zd2.w0) P0(zd2.w0.class)).A3()) {
            ld2.u.e(this, null, null, new xg(str, j16, gVarB, j17, this, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveConcertTicketPlugin", "#tryToShowTicket isConcertLive not, return.", null);
            K0(8);
        }
    }
}
