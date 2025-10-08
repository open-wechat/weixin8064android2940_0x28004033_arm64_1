package y62;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedList;
import wq4.ej1;
import wq4.jt1;
import wq4.k91;
import wq4.pp1;
import wq4.v61;
import wq4.w61;
import wq4.xa1;

/* loaded from: classes.dex */
public final class ec extends d72.b implements d72.e {

    /* renamed from: p */
    public static boolean f430524p;

    /* renamed from: m */
    public final String f430525m;

    /* renamed from: n */
    public com.tencent.mm.plugin.finder.live.widget.jb f430526n;

    /* renamed from: o */
    public long f430527o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430525m = "LiveChooseRoleController";
    }

    public final void N3(boolean z16, oh5.l lVar, int i16) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.v1 v1Var;
        Dialog dialog;
        com.tencent.mm.ui.widget.dialog.v1 v1Var2;
        Dialog dialog2;
        if (this.f430526n == null) {
            Context contextB3 = B3();
            tb2.e liveRoomData = getStore().getLiveRoomData();
            jt1 jt1Var = new jt1();
            jt1Var.set(3, Integer.valueOf(i16));
            jt1Var.set(4, Long.valueOf(nt0.kc.a()));
            this.f430526n = new com.tencent.mm.plugin.finder.live.widget.jb(contextB3, liveRoomData, null, jt1Var);
        }
        if (z16) {
            com.tencent.mm.plugin.finder.live.widget.jb jbVar = this.f430526n;
            if (jbVar != null && (v1Var2 = jbVar.B) != null && (dialog2 = v1Var2.f198616d) != null) {
                dialog2.getWindow().setDimAmount(0.0f);
            }
            com.tencent.mm.plugin.finder.live.widget.jb jbVar2 = this.f430526n;
            if (jbVar2 != null) {
                jbVar2.S = new bc(this);
            }
        } else {
            com.tencent.mm.plugin.finder.live.widget.jb jbVar3 = this.f430526n;
            if (jbVar3 != null && (v1Var = jbVar3.B) != null && (dialog = v1Var.f198616d) != null) {
                dialog.getWindow().setDimAmount(1.0f);
            }
            com.tencent.mm.plugin.finder.live.widget.jb jbVar4 = this.f430526n;
            if (jbVar4 != null) {
                jbVar4.S = null;
            }
        }
        com.tencent.mm.plugin.finder.live.widget.jb jbVar5 = this.f430526n;
        if (jbVar5 != null) {
            jbVar5.T = lVar;
            com.tencent.mm.plugin.finder.live.widget.d0.J(jbVar5, null, false, 0, 7, null);
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        String stringExtra2;
        com.tencent.mm.plugin.finder.live.widget.jb jbVar;
        String stringExtra3;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430525m, "requestCode:" + i16 + ",resultCode:" + i17 + ",data:" + intent, null);
            if (i17 == -1) {
                String str = "";
                if (intent == null || (stringExtra = intent.getStringExtra("KEY_ALIAS_VISITOR_NICKNAME")) == null) {
                    stringExtra = "";
                }
                if (intent == null || (stringExtra2 = intent.getStringExtra("KEY_ALIAS_VISITOR_AVATAR")) == null) {
                    stringExtra2 = "";
                }
                if (intent != null && (stringExtra3 = intent.getStringExtra("KEY_ALIAS_VISITOR_USERNAME")) != null) {
                    str = stringExtra3;
                }
                k91 k91Var = new k91();
                k91Var.set(0, stringExtra);
                k91Var.set(1, stringExtra2);
                k91Var.set(3, str);
                k91Var.set(2, 2);
                com.tencent.mm.plugin.finder.live.widget.jb jbVar2 = this.f430526n;
                if ((jbVar2 != null && jbVar2.C()) && (jbVar = this.f430526n) != null) {
                    ah0.v.c0(jbVar.L, new com.tencent.mm.plugin.finder.live.widget.sa(jbVar));
                    jbVar.L.addLast(k91Var);
                    ((com.tencent.mm.plugin.finder.live.widget.va) ((oh5.n) jbVar.W).getValue()).notifyDataSetChanged();
                }
                LinkedList linkedListB = ld2.g2.f297647a.b();
                ah0.v.c0(linkedListB, cc.f430362d);
                linkedListB.addLast(k91Var);
                md2.k4.f304092a.T2(linkedListB);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        w61 w61Var;
        pp1 pp1Var;
        ej1 ej1Var;
        super.onLiveStart(v61Var);
        long j16 = (v61Var == null || (ej1Var = (ej1) v61Var.getCustom(68)) == null) ? 0L : ej1Var.getLong(8);
        this.f430527o = j16;
        if (ah0.v.z(j16, 2L)) {
            if (v61Var != null && (w61Var = (w61) v61Var.getCustom(85)) != null && (pp1Var = (pp1) w61Var.getCustom(4)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430525m, "self_joinlive_msg_ext_info = " + ah0.b0.g(pp1Var), null);
                LinkedList linkedList = new LinkedList();
                xa1 xa1Var = new xa1();
                xa1Var.set(1, 1000068);
                xa1Var.set(4, new com.tencent.mm.protobuf.g(pp1Var.toByteArray()));
                linkedList.add(new qb2.ia(xa1Var));
                ((zd2.t4) business(zd2.t4.class)).f444087h.addAll(linkedList);
                if (f430524p) {
                    ah0.v.T(1000L, new dc(this));
                }
            }
            f430524p = false;
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430526n = null;
    }
}
