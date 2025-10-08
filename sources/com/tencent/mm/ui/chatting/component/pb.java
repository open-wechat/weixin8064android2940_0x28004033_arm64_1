package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupToolsEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatRoomToolPanelOperateLogStruct;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.rl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

@ym.c(exportInterface = hx4.p0.class)
/* loaded from: classes7.dex */
public class pb extends a implements hx4.p0 {
    public static final Long G = 604800000L;
    public final IListener D;
    public final View.OnClickListener E;
    public final Runnable F;

    /* renamed from: e */
    public View f187926e;

    /* renamed from: f */
    public LinearLayout f187927f;

    /* renamed from: g */
    public NestedScrollView f187928g;

    /* renamed from: h */
    public LinearLayout f187929h;

    /* renamed from: i */
    public LinearLayout f187930i;

    /* renamed from: m */
    public RecyclerView f187931m;

    /* renamed from: n */
    public LinearLayout f187932n;

    /* renamed from: o */
    public LinearLayout f187933o;

    /* renamed from: p */
    public RecyclerView f187934p;

    /* renamed from: q */
    public RelativeLayout f187935q;

    /* renamed from: r */
    public ImageView f187936r;

    /* renamed from: s */
    public View f187937s;

    /* renamed from: t */
    public com.tencent.mm.ui.chatting.view.j f187938t;

    /* renamed from: v */
    public ob f187940v;

    /* renamed from: w */
    public ob f187941w;

    /* renamed from: x */
    public Thread f187942x;

    /* renamed from: u */
    public com.tencent.mm.ui.widget.dialog.r3 f187939u = null;

    /* renamed from: y */
    public rm.h f187943y = null;

    /* renamed from: z */
    public final ArrayList f187944z = new ArrayList();
    public boolean A = false;
    public final ib B = new ab(this);
    public final ib C = new bb(this);

    public pb() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.D = new IListener<NotifyGroupToolsEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.GroupToolsComponet$3
            {
                this.__eventId = -1721696603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyGroupToolsEvent notifyGroupToolsEvent = (NotifyGroupToolsEvent) iEvent;
                if (notifyGroupToolsEvent != null) {
                    Object[] objArr = new Object[1];
                    rl rlVar = notifyGroupToolsEvent.f51892g;
                    String str = rlVar.f213997a;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    objArr[0] = str;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "NotifyGroupToolsEvent %s", objArr);
                    pb pbVar = this.f186921d;
                    if (com.tencent.mm.sdk.platformtools.x8.D0(pbVar.f186947d.v(), rlVar.f213997a)) {
                        com.tencent.mm.ui.chatting.view.j jVar = pbVar.f187938t;
                        if (jVar != null) {
                            jVar.b();
                        }
                        pbVar.m0(true);
                    }
                }
                return true;
            }
        };
        this.E = new cb(this);
        this.F = new wa(this);
    }

    public static void i0(pb pbVar) {
        if (com.tencent.mm.storage.d3.e4(pbVar.f186947d.v())) {
            tw4.e1.D(pbVar.f186947d.g(), pbVar.f186947d.g().getString(R.string.ftc), "", pbVar.f186947d.g().getString(R.string.l_e), false, new xa(pbVar));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(pbVar.f186947d.g(), "com.tencent.mm.plugin.aa.ui.LaunchAAUI");
        intent.putExtra("enter_scene", 7);
        intent.putExtra("chatroom_name", pbVar.f186947d.v());
        Activity activityG = pbVar.f186947d.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupToolsComponet", "gotoAAPay", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/component/GroupToolsComponet", "gotoAAPay", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void j0(pb pbVar) {
        pbVar.getClass();
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "exit in teen mode", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(pbVar.f186947d.g());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "gotoRoomLiveEntrance", null);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activityG = pbVar.f186947d.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.CAMERA", 25, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), pbVar.f186947d.g());
        if (zA) {
            h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
            Activity activityG2 = pbVar.f186947d.g();
            ((g70.f) jVar2).getClass();
            boolean zA2 = pp4.u.a(activityG2, "android.permission.RECORD_AUDIO", 25, "", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", Boolean.valueOf(zA2), new com.tencent.mm.sdk.platformtools.c4(), pbVar.f186947d.g());
            if (!zA2 || gp.b.g(pbVar.f186947d.g()) || gp.b.C(pbVar.f186947d.g()) || gp.b.v(pbVar.f186947d.g()) || gp.b.e(pbVar.f186947d.g()) || rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LIVE_MODE_INT_SYNC, 0) != 1) {
                return;
            }
            Activity activityG3 = pbVar.f186947d.g();
            LayoutInflater.from(activityG3);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) activityG3, 1, false);
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            ya yaVar = new ya(pbVar, activityG3);
            za zaVar = new za(pbVar);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList.clear();
            tw4.g4 g4Var = new tw4.g4(activityG3);
            yaVar.onCreateMMMenu(g4Var);
            if (g4Var.z()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                return;
            }
            i1Var.f198461i = yaVar;
            i1Var.f198469q = zaVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
    }

    public static void k0(pb pbVar, GroupToolItem groupToolItem, String str, boolean z16) {
        pbVar.getClass();
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = groupToolItem.f60756d;
        if (z16) {
            w0Var.f275960f = groupToolItem.f60757e;
        } else {
            w0Var.f275960f = "";
        }
        w0Var.f275967k = a71.a.CTRL_INDEX;
        w0Var.f275976t = pbVar.f186947d.v();
        w0Var.f275977u = pbVar.f186947d.v();
        w0Var.f275968l = str;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(pbVar.f186947d.g(), w0Var);
    }

    public static void l0(pb pbVar, GroupToolItem groupToolItem, boolean z16) {
        String string;
        pbVar.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomaa@app.origin")) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ftd);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomlive@app.origin")) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ty);
        } else {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(groupToolItem.f60756d);
            string = b5VarDa == null ? "" : b5VarDa.field_nickname;
        }
        String strV = pbVar.f186947d.v();
        String str = groupToolItem.f60756d;
        int i16 = nt0.b2.R(strV) ? 2 : nt0.b2.T(strV) ? 1 : 0;
        ChatRoomToolPanelOperateLogStruct chatRoomToolPanelOperateLogStruct = new ChatRoomToolPanelOperateLogStruct();
        chatRoomToolPanelOperateLogStruct.f52934d = chatRoomToolPanelOperateLogStruct.b("roomusrname", strV, true);
        chatRoomToolPanelOperateLogStruct.f52935e = 2L;
        chatRoomToolPanelOperateLogStruct.f52938h = i16;
        chatRoomToolPanelOperateLogStruct.f52939i = chatRoomToolPanelOperateLogStruct.b("appid", str, true);
        chatRoomToolPanelOperateLogStruct.f52940j = chatRoomToolPanelOperateLogStruct.b("appname", string, true);
        chatRoomToolPanelOperateLogStruct.f52941k = z16 ? 1L : 0L;
        chatRoomToolPanelOperateLogStruct.k();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        String strV = this.f186947d.v();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            this.A = false;
        } else if (com.tencent.mm.storage.d3.A4(strV) && nt0.b2.T(strV)) {
            this.A = true;
        } else {
            this.A = false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        View view = this.f187926e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupToolsComponet", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GroupToolsComponet", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "onChattingExitAnimStart", null);
        this.D.dead();
    }

    public final void m0(boolean z16) {
        rm.h hVarX0 = ((nm.j) bv4.n0.c(nm.j.class)).ga().x0(this.f186947d.v());
        this.f187943y = hVarX0;
        if (hVarX0 == null) {
            rm.h hVar = new rm.h();
            hVar.field_chatroomname = this.f186947d.v();
            boolean zInsert = ((nm.j) bv4.n0.c(nm.j.class)).ga().insert(hVar);
            if (zInsert) {
                this.f187943y = ((nm.j) bv4.n0.c(nm.j.class)).ga().x0(this.f186947d.v());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "getGroupTools insert GroupTools: result(%s)", Boolean.valueOf(zInsert));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "getGroupTools start:%s queryRecentUse:%s state:%s", this.f186947d.v(), Boolean.valueOf(z16), Integer.valueOf(this.f187943y.field_queryState));
        if (z16) {
            if (this.f187943y.field_queryState == 1) {
                ArrayList arrayList = this.f187944z;
                arrayList.clear();
                arrayList.addAll(this.f187943y.f346927u);
                Collections.sort(arrayList, new ra(this));
                n0();
                return;
            }
            com.tencent.mm.sdk.platformtools.x3.i(new sa(this), 5000L);
            Thread thread = new Thread(this.F);
            this.f187942x = thread;
            thread.start();
            com.tencent.mm.sdk.platformtools.x3.i(new ta(this), 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n0() {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.pb.n0():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "onChattingResume", null);
        this.D.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "onChattingPause", null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "onChattingEnterAnimStart: user %s hashCode:%s", this.f186947d.v(), Integer.valueOf(hashCode()));
    }
}
