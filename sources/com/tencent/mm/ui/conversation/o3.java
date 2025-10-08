package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.autogen.mmdata.rpt.LeftSlideOptionStruct;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import java.util.HashMap;
import java.util.Objects;
import wq4.pw2;

/* loaded from: classes7.dex */
public class o3 implements AdapterView.OnItemLongClickListener, View.OnCreateContextMenuListener, PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final r3 f195032d;

    /* renamed from: e, reason: collision with root package name */
    public final ListView f195033e;

    /* renamed from: f, reason: collision with root package name */
    public final Activity f195034f;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f195037i;

    /* renamed from: m, reason: collision with root package name */
    public int f195038m;

    /* renamed from: g, reason: collision with root package name */
    public String f195035g = "";

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.storage.p3 f195036h = null;

    /* renamed from: n, reason: collision with root package name */
    public final tw4.t4 f195039n = new m3(this);

    public o3(r3 r3Var, ListView listView, Activity activity, int[] iArr) {
        this.f195037i = new int[2];
        this.f195032d = r3Var;
        this.f195033e = listView;
        this.f195034f = activity;
        this.f195037i = iArr;
    }

    public static void a(o3 o3Var, String str) {
        if (com.tencent.mm.storage.d3.G3(o3Var.f195035g)) {
            HashMap map = new HashMap();
            map.put("view_id", str);
            map.put("chat_name", o3Var.f195035g);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }

    public static void b(o3 o3Var, boolean z16) {
        o3Var.getClass();
        long j16 = nt0.w1.j();
        long j17 = z16 ? j16 | 8192 : j16 & (-8193);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j17);
        int i16 = z16 ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 82;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLongClickListener", "switch ext change : TXNEWS isTop open = " + z16 + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
    }

    public static void c(o3 o3Var, boolean z16) {
        o3Var.getClass();
        long j16 = nt0.w1.j();
        long j17 = z16 ? j16 | 262144 : j16 & (-262145);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j17);
        int i16 = z16 ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 84;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLongClickListener", "switch ext change : isTop open = " + z16 + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
    }

    public final void d(int i16) {
        LeftSlideOptionStruct leftSlideOptionStruct = new LeftSlideOptionStruct();
        leftSlideOptionStruct.f55722d = i16;
        leftSlideOptionStruct.f55723e = leftSlideOptionStruct.b("SessionName", this.f195035g, true);
        leftSlideOptionStruct.f55724f = this.f195036h.g1();
        leftSlideOptionStruct.f55725g = nt0.e2.b(this.f195035g);
        if (i16 == 13 || i16 == 14) {
            leftSlideOptionStruct.f55726h = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_CONVERSATION_DISMISS_INTRO_BOOLEAN_SYNC, true) ? 1L : 2L;
        }
        leftSlideOptionStruct.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0165  */
    @Override // android.view.View.OnCreateContextMenuListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateContextMenu(android.view.ContextMenu r9, android.view.View r10, android.view.ContextMenu.ContextMenuInfo r11) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o3.onCreateContextMenu(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        r3 r3Var = this.f195032d;
        r3Var.f195176y0 = false;
        r3Var.notifyDataSetChanged();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.storage.p3 p3Var;
        ListView listView = this.f195033e;
        if (i16 < listView.getHeaderViewsCount()) {
            return true;
        }
        this.f195038m = i16 - listView.getHeaderViewsCount();
        int headerViewsCount = i16 - listView.getHeaderViewsCount();
        r3 r3Var = this.f195032d;
        com.tencent.mm.storage.p3 p3Var2 = (com.tencent.mm.storage.p3) r3Var.getItem(headerViewsCount);
        this.f195036h = p3Var2;
        if (p3Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationLongClickListener", "headercount:%d, postion:%d", Integer.valueOf(listView.getHeaderViewsCount()), Integer.valueOf(i16));
            return true;
        }
        if (view.getTag() instanceof b4) {
            b4 b4Var = (b4) view.getTag();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLongClickListener", "[onItemLongClick] position:%s [%s,%s]", Integer.valueOf(i16), this.f195036h.l1(), b4Var.f194566n);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(b4Var.f194566n) && !Objects.equals(this.f195036h.l1(), b4Var.f194566n) && (p3Var = (com.tencent.mm.storage.p3) r3Var.n(b4Var.f194566n)) != null) {
                this.f195036h = p3Var;
            }
        }
        String strL1 = this.f195036h.l1();
        this.f195035g = strL1;
        if (com.tencent.mm.storage.d3.Q3(strL1)) {
            return true;
        }
        o55.r rVar = new o55.r(this.f195034f);
        tw4.t4 t4Var = this.f195039n;
        int[] iArr = this.f195037i;
        rVar.g(view, i16, j16, this, t4Var, iArr[0], iArr[1]);
        rVar.L = this;
        if (com.tencent.mm.storage.d3.E4(this.f195035g)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 1, 0, this.f195035g);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 0, 0, this.f195035g);
        }
        d(100);
        if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
            NoMeasuredTextView noMeasuredTextView = (NoMeasuredTextView) view.findViewById(R.id.kbq);
            noMeasuredTextView.announceForAccessibility(noMeasuredTextView.getText());
        }
        return true;
    }
}
