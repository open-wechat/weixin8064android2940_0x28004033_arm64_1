package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class in extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public final String f191513s = "ChattingItemFinderLiveNotifyTmpl";

    /* renamed from: t, reason: collision with root package name */
    public final HashMap f191514t;

    /* renamed from: u, reason: collision with root package name */
    public nx4.c f191515u;

    public in() {
        HashMap map = new HashMap();
        this.f191514t = map;
        com.tencent.mm.sdk.platformtools.r4 r4Var = uz4.f0.f377207g;
        map.put("TipsTempl_MultiReason_Live", new uz4.f0());
        int i16 = uz4.f.f377205i;
        map.put("TipsTempl_GamePurchaseTeamUp_Live", new uz4.f());
        int i17 = uz4.g.f377214i;
        map.put("TipsTempl_GamePurchaseRefund_Success", new uz4.g());
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) throws Resources.NotFoundException {
        if (view == null || view.getTag() == null) {
            view = new zi(layoutInflater, R.layout.f44588uk);
            en enVar = new en(this.f191514t);
            enVar.f190952c = view.findViewById(R.id.bkn);
            View viewFindViewById = view.findViewById(R.id.bkf);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.CheckBox");
            enVar.checkBox = (CheckBox) viewFindViewById;
            enVar.maskView = view.findViewById(R.id.bpa);
            enVar.f190953d = (ServiceNotifyHeaderView) view.findViewById(R.id.f43713u52);
            enVar.f190954e = view.findViewById(R.id.tkk);
            View viewFindViewById2 = view.findViewById(R.id.f40375br1);
            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            enVar.timeTV = (TextView) viewFindViewById2;
            Set setEntrySet = enVar.f190951b.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                uz4.i iVar = (uz4.i) ((uz4.g0) ((Map.Entry) it.next()).getValue());
                iVar.getClass();
                View viewFindViewById3 = view.findViewById(R.id.odv);
                iVar.f377223a = viewFindViewById3;
                if (viewFindViewById3 != null) {
                    iVar.f377236n = (ImageView) viewFindViewById3.findViewById(R.id.fs7);
                    iVar.f377224b = (ImageView) viewFindViewById3.findViewById(R.id.kgj);
                    iVar.f377225c = (TextView) viewFindViewById3.findViewById(R.id.kgp);
                    iVar.f377226d = (ImageView) viewFindViewById3.findViewById(R.id.kgi);
                    iVar.f377227e = viewFindViewById3.findViewById(R.id.kgo);
                    TextView textView = (TextView) viewFindViewById3.findViewById(R.id.i0j);
                    iVar.f377228f = textView;
                    com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
                    iVar.f377229g = (LinearLayout) viewFindViewById3.findViewById(R.id.kgm);
                    iVar.f377230h = viewFindViewById3.findViewById(R.id.fs5);
                    iVar.f377231i = (TextView) viewFindViewById3.findViewById(R.id.kgs);
                    iVar.f377232j = viewFindViewById3.findViewById(R.id.kgq);
                    iVar.f377233k = (TextView) viewFindViewById3.findViewById(R.id.kgg);
                    iVar.f377234l = (TextView) viewFindViewById3.findViewById(R.id.rac);
                    iVar.f377235m = (LinearLayout) viewFindViewById3.findViewById(R.id.rad);
                    View viewFindViewById4 = viewFindViewById3.findViewById(R.id.kgk);
                    boolean z16 = iVar.f377237o;
                    if (viewFindViewById4 != null) {
                        int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset((z16 || pz4.l0.f331997a.a()) ? R.dimen.f36506cn : R.dimen.f36518cz);
                        viewFindViewById4.setPadding(viewFindViewById4.getPaddingLeft(), dimensionPixelOffset, viewFindViewById4.getPaddingRight(), dimensionPixelOffset);
                    }
                    View view2 = iVar.f377230h;
                    if (view2 != null) {
                        view2.getLayoutParams().width = view.getContext().getResources().getDimensionPixelOffset(z16 ? R.dimen.f36487c6 : R.dimen.f36480c0);
                        view2.getLayoutParams().height = view.getContext().getResources().getDimensionPixelOffset(z16 ? R.dimen.f36499ch : R.dimen.f36493cc);
                        view2.requestLayout();
                    }
                }
            }
            view.setTag(enVar);
        }
        return view;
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
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf == null || numValueOf.intValue() != 111) {
            return false;
        }
        if (!((cVar != null ? cVar.g() : null) instanceof AppCompatActivity)) {
            return true;
        }
        kotlin.jvm.internal.o.d(i8Var);
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        String str = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        long jY = ah0.v.Y(str);
        String str2 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_nonce_id");
        FinderObject finderObjectYg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Yg(jY, str2 == null ? "" : str2, 65, false, true, "", new gn(this, cVar));
        Z(false, i8Var);
        if (finderObjectYg == null) {
            return true;
        }
        a0(cVar, finderObjectYg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.d(view);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        nx4.c cVar = this.f191515u;
        boolean z16 = false;
        if (cVar != null && !cVar.D()) {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.d(i8Var);
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
            String str = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            long jY = ah0.v.Y(str);
            String str2 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
            long jY2 = ah0.v.Y(str2 != null ? str2 : "");
            if (jY == 0 || jY2 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f191513s, "onCreateContextMenu feedId:" + jY + ", liveId:" + jY2, null);
            } else {
                Z(true, i8Var);
                kotlin.jvm.internal.o.d(g4Var);
                nx4.c cVar2 = this.f191515u;
                kotlin.jvm.internal.o.d(cVar2);
                g4Var.c(iC, 111, 0, cVar2.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            kotlin.jvm.internal.o.d(g4Var);
            g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public final void Z(boolean z16, com.tencent.mm.storage.i8 i8Var) {
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var != null ? i8Var.j() : null, "msg", null);
        String str = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
        ((f12.y0) ((m00.i0) bv4.n0.c(m00.i0.class))).aa(z16, ph5.c1.h(new oh5.l("share_scene", "6"), new oh5.l("liveid", str), new oh5.l("feedid", str2 != null ? str2 : "")));
    }

    public final void a0(nx4.c cVar, FinderObject finderObject) {
        pp2.w9 w9Var = (pp2.w9) bv4.n0.c(pp2.w9.class);
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.e(activityG, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((f12.m2) w9Var).fa((AppCompatActivity) activityG, finderObject, null, 1, 6, new hn(finderObject));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        fn fnVar = new fn(i8Var);
        com.tencent.mm.storage.d8 d8Var = i8Var != null ? i8Var.W1 : null;
        if (!(d8Var instanceof com.tencent.mm.storage.s4)) {
            return fnVar;
        }
        ((com.tencent.mm.storage.l9) ((com.tencent.mm.storage.s4) d8Var)).f183613y = fnVar;
        return d8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c4  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r19, nx4.c r20, com.tencent.mm.storage.i8 r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.in.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
