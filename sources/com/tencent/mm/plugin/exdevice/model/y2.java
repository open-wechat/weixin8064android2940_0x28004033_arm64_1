package com.tencent.mm.plugin.exdevice.model;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.plugin.exdevice.ui.ExdeviceDeviceProfileUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dl.cf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.b16;
import wq4.fy5;
import wq4.gk5;
import wq4.h6;
import wq4.i70;
import wq4.rw3;
import wq4.s4;
import wq4.tl3;
import wq4.uc4;
import wq4.ul3;

/* loaded from: classes7.dex */
public class y2 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public ProgressDialog f93568d;

    /* renamed from: e, reason: collision with root package name */
    public GetA8KeyRedirectEvent f93569e;

    public y2() {
        super(0);
    }

    public final void b() {
        Runnable runnable;
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = this.f93569e;
        if (getA8KeyRedirectEvent == null || (runnable = getA8KeyRedirectEvent.f181874d) == null) {
            return;
        }
        getA8KeyRedirectEvent.f51722h.f212600a = 1;
        runnable.run();
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WeakReference weakReference;
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = (GetA8KeyRedirectEvent) iEvent;
        if (!(getA8KeyRedirectEvent instanceof GetA8KeyRedirectEvent)) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "mismatched event", null);
            return false;
        }
        this.f93569e = getA8KeyRedirectEvent;
        cf cfVar = getA8KeyRedirectEvent.f51721g;
        String str = cfVar.f212490b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "action = %s, key = %s", Integer.valueOf(cfVar.f212489a), str);
        if (x8.K0(str)) {
            return false;
        }
        cf cfVar2 = this.f93569e.f51721g;
        if (cfVar2.f212489a != 15 || (weakReference = cfVar2.f212491c) == null || !(weakReference.get() instanceof Activity)) {
            return false;
        }
        rg0.j1.n().f345592b.a(TAVPlayer.VIDEO_PLAYER_WIDTH, this);
        n2 n2Var = new n2(str);
        rg0.j1.n().f345592b.g(n2Var);
        this.f93568d = tw4.e1.Q((Context) this.f93569e.f51721g.f212491c.get(), ((Context) this.f93569e.f51721g.f212491c.get()).getString(R.string.f46545yv), ((Context) this.f93569e.f51721g.f212491c.get()).getString(R.string.i_b), true, true, new x2(this, n2Var));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        String str3;
        String str4;
        gk5 gk5Var;
        String str5;
        String str6;
        String str7;
        String str8;
        tl3 tl3Var;
        rw3 rw3Var;
        GetA8KeyRedirectEvent getA8KeyRedirectEvent;
        cf cfVar;
        WeakReference weakReference;
        Runnable runnable;
        Runnable runnable2;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "onSceneEnd errType = " + i16 + ", errCode = " + i17 + ",errMsg = " + str, null);
        ProgressDialog progressDialog = this.f93568d;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f93568d.dismiss();
        }
        if (n1Var == null) {
            b();
            return;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
            b();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() == 540) {
            rg0.j1.n().f345592b.s(TAVPlayer.VIDEO_PLAYER_WIDTH, this);
            com.tencent.mm.modelbase.o oVar = ((n2) n1Var).f93456e;
            gk5 gk5Var2 = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (gk5) fVar;
            if (gk5Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "resp == null", null);
                b();
                return;
            }
            tl3 tl3Var2 = gk5Var2.f400002e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "deviceId = %s, deviceType = %s", tl3Var2.f410857e, tl3Var2.f410856d);
            ul3 ul3Var = gk5Var2.f400003f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "AuthKey = %s, BrandName = %s, CloseStrategy = %s, ConnProto = %s, ConnStrategy = %s, Mac = %s", ul3Var.f411716e, ul3Var.f411715d, Integer.valueOf(ul3Var.f411720i), ul3Var.f411718g, Integer.valueOf(ul3Var.f411719h), ul3Var.f411717f);
            LinkedList linkedList = new LinkedList();
            h6 h6Var = gk5Var2.f400006i;
            if (h6Var != null) {
                str2 = h6Var.f400556d;
                if (str2 == null) {
                    str2 = "";
                }
                str3 = h6Var.f400558f;
                if (str3 == null) {
                    str3 = "";
                }
                LinkedList linkedList2 = h6Var.f400557e;
                if (linkedList2 != null) {
                    linkedList = linkedList2;
                }
            } else {
                str2 = "";
                str3 = str2;
            }
            ArrayList<String> arrayList = new ArrayList<>();
            if (linkedList.size() > 0) {
                for (int i18 = 0; i18 < linkedList.size(); i18++) {
                    b16 b16Var = (b16) linkedList.get(i18);
                    if (b16Var.f395249d.contains(MimeTypes.BASE_TYPE_TEXT)) {
                        arrayList.add(b16Var.f395250e);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "resp.BindTicket = %s", gk5Var2.f400004g);
            if (gk5Var2.f400005h == 1) {
                Intent intent = new Intent();
                intent.putExtra("device_scan_mode", "SCAN_CATALOG");
                boolean z16 = ul3Var.f411718g.contains("3") || ul3Var.f411718g.contains("1");
                boolean zContains = ul3Var.f411718g.contains("4");
                if (z16 && zContains) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "Category connect proto can not be blue&wifi at the same time...", null);
                    return;
                }
                if (z16) {
                    intent.putExtra("device_scan_conn_proto", "blue");
                } else if (zContains) {
                    intent.putExtra("device_scan_conn_proto", "wifi");
                }
                intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, tl3Var2.f410857e);
                intent.putExtra("device_type", tl3Var2.f410856d);
                intent.putExtra("device_title", ul3Var.f411727s);
                intent.putExtra("device_desc", ul3Var.f411728t);
                intent.putExtra("device_icon_url", ul3Var.f411725q);
                intent.putExtra("device_category_id", ul3Var.f411729u);
                intent.putExtra("device_brand_name", ul3Var.f411715d);
                intent.putExtra("bind_ticket", gk5Var2.f400004g);
                intent.putExtra("device_ble_simple_proto", ul3Var.f411732x);
                intent.putExtra("device_airkiss_key", str2);
                intent.putExtra("device_airkiss_title", str3);
                intent.putStringArrayListExtra("device_airkiss_steps", arrayList);
                oq4.l.j((Context) this.f93569e.f51721g.f212491c.get(), "exdevice", ".ui.ExdeviceBindDeviceGuideUI", intent, null);
                GetA8KeyRedirectEvent getA8KeyRedirectEvent2 = this.f93569e;
                if (getA8KeyRedirectEvent2 == null || (runnable2 = getA8KeyRedirectEvent2.f181874d) == null) {
                    return;
                }
                getA8KeyRedirectEvent2.f51722h.f212600a = 2;
                runnable2.run();
                return;
            }
            uc4 uc4Var = gk5Var2.f400001d;
            if (uc4Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "mContact == null", null);
                b();
                return;
            }
            GetA8KeyRedirectEvent getA8KeyRedirectEvent3 = this.f93569e;
            if (getA8KeyRedirectEvent3 != null && (runnable = getA8KeyRedirectEvent3.f181874d) != null) {
                getA8KeyRedirectEvent3.f51722h.f212600a = 2;
                runnable.run();
            }
            String strG = yy0.j1.g(uc4Var.f411507d);
            String str9 = uc4Var.Z;
            boolean z17 = x8.f182599a;
            if (str9 == null) {
                str9 = "";
            }
            if (x8.K0(strG) && x8.K0(str9)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "processModContact user is null user:%s enuser:%s", strG, str9);
                str4 = "bind_ticket";
            } else {
                str4 = "bind_ticket";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "processModContact : %s", strG);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strG, true);
                if (d3VarN == null || !strG.equals(d3VarN.Q0())) {
                    com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(strG);
                    gk5Var = gk5Var2;
                    d3Var.u1(uc4Var.f411506J);
                    str5 = "device_icon_url";
                    d3Var.setType(uc4Var.f411514m & uc4Var.f411515n);
                    long j16 = uc4Var.N1;
                    str6 = "device_title";
                    str7 = TPDownloadProxyEnum.USER_DEVICE_ID;
                    d3Var.b2(uc4Var.O1 & j16);
                    if (!x8.K0(str9)) {
                        d3Var.P1(str9);
                    } else if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                        d3Var.P1(d3VarN.Q0());
                    }
                    d3Var.f61774x2 = d3VarN == null ? 0L : (int) d3VarN.f61774x2;
                    d3Var.U1(yy0.j1.g(uc4Var.f411508e));
                    d3Var.W1(yy0.j1.g(uc4Var.f411509f));
                    d3Var.X1(yy0.j1.g(uc4Var.f411510g));
                    d3Var.g3(uc4Var.f411511h);
                    d3Var.P2(uc4Var.f411524s);
                    d3Var.M1(yy0.j1.g(uc4Var.f411530v));
                    d3Var.M2(uc4Var.f411532w);
                    d3Var.a3(uc4Var.B);
                    d3Var.d3(e9.q(uc4Var.S, uc4Var.f411537y, uc4Var.f411540z));
                    d3Var.h3(uc4Var.A);
                    d3Var.e2(uc4Var.D);
                    d3Var.o3(uc4Var.E);
                    d3Var.j3(uc4Var.G);
                    d3Var.f2(uc4Var.M);
                    d3Var.g2(uc4Var.L);
                    if (nt0.b2.V(uc4Var.H)) {
                        d3Var.p3(uc4Var.H);
                    }
                    d3Var.N2((int) x8.i1());
                    d3Var.y1(yy0.j1.g(uc4Var.f411517p));
                    d3Var.A1(yy0.j1.g(uc4Var.f411522r));
                    d3Var.C1(yy0.j1.g(uc4Var.f411520q));
                    d3Var.e3(uc4Var.f411533w1);
                    d3Var.f3(uc4Var.f411536x1);
                    if (d3VarN != null) {
                        String str10 = d3VarN.f248412s1;
                        if (str10 == null) {
                            str10 = "";
                        }
                        String str11 = uc4Var.f411536x1;
                        if (str11 == null) {
                            str11 = "";
                        }
                        if (!str10.equals(str11)) {
                            w6.h(pv0.o.h().b(strG));
                        }
                    }
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().j(strG);
                    if (x8.K0(d3Var.h1())) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "dkinit dealModContactExtInfo failed invalid contact", null);
                        str8 = "device_desc";
                        tl3Var = tl3Var2;
                    } else {
                        String strH1 = d3Var.h1();
                        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
                        com.tencent.mm.modelavatar.q0 q0VarE = com.tencent.mm.modelavatar.g.e(strH1, uc4Var, d3Var);
                        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                        com.tencent.mm.modelavatar.b1.ma().x0(q0VarE);
                        fy5 fy5Var = uc4Var.R;
                        if (d3Var.h1().endsWith("@chatroom") || fy5Var == null) {
                            str8 = "device_desc";
                            tl3Var = tl3Var2;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "SnsFlag modcontact " + fy5Var.f399500d + " " + uc4Var.f411507d, null);
                            StringBuilder sb6 = new StringBuilder("SnsBg modcontact ");
                            sb6.append(fy5Var.f399501e);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", sb6.toString(), null);
                            StringBuilder sb7 = new StringBuilder("SnsBgId modcontact ");
                            str8 = "device_desc";
                            tl3Var = tl3Var2;
                            sb7.append(fy5Var.f399502f);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", sb7.toString(), null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "SnsBgId modcontact " + fy5Var.f399503g, null);
                            if (cw3.q0.c() != null) {
                                ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).i2(d3Var.h1(), fy5Var);
                            }
                        }
                        String strS = nt0.w1.s();
                        if (strS != null && !strS.equals(strH1)) {
                            gl.f1 f1Var = (gl.f1) ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).da(strH1);
                            f1Var.field_username = strH1;
                            f1Var.field_brandList = uc4Var.V;
                            i70 i70Var = uc4Var.W;
                            if (i70Var != null) {
                                f1Var.field_brandFlag = i70Var.f401386d;
                                f1Var.field_brandInfo = i70Var.f401388f;
                                f1Var.field_brandIconURL = i70Var.f401389g;
                                f1Var.field_extInfo = i70Var.f401387e;
                                f1Var.field_attrSyncVersion = null;
                                f1Var.field_incrementUpdateTime = 0L;
                            }
                            yt.t2 t2Var = (yt.t2) f1Var;
                            if (!((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(t2Var)) {
                                ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).fa(t2Var);
                            }
                            d3Var.G2(f1Var.field_type);
                        }
                    }
                    d3Var.K1(uc4Var.f411531v1);
                    s4 s4Var = uc4Var.f411519p1;
                    if (s4Var != null && (rw3Var = s4Var.f409577d) != null) {
                        d3Var.X2(rw3Var.f409363e);
                        d3Var.Y2(uc4Var.f411519p1.f409577d.f409362d);
                        d3Var.Z2(uc4Var.f411519p1.f409577d.f409364f);
                    }
                    if (nt0.b2.B(strG)) {
                        d3Var.V2();
                    }
                    if (d3Var.o2()) {
                        d3Var.setType(d3Var.getType() & (-65));
                    }
                    if (x8.K0(str9)) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().l0(d3Var);
                    } else {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().p0(str9, d3Var);
                    }
                    if (d3VarN != null && (d3VarN.getType() & 2048) != (d3Var.getType() & 2048)) {
                        if ((d3Var.getType() & 2048) != 0) {
                            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().U(d3Var.h1());
                        } else {
                            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().X(d3Var.h1());
                        }
                    }
                    String strG2 = yy0.j1.g(uc4Var.f411507d);
                    getA8KeyRedirectEvent = this.f93569e;
                    if (getA8KeyRedirectEvent != null || (cfVar = getA8KeyRedirectEvent.f51721g) == null || (weakReference = cfVar.f212491c) == null || weakReference.get() == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "a8KeyRedirectEvent null", null);
                    }
                    com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strG2, true);
                    if (d3VarN2 != null) {
                        if (ul3Var.f411731w == 0) {
                            tl3 tl3Var3 = tl3Var;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "Jump to ContactInfoUI.", null);
                            Intent intent2 = new Intent();
                            intent2.putExtra("Contact_User", strG2);
                            intent2.putExtra("KIsHardDevice", true);
                            intent2.putExtra("KHardDeviceBindTicket", gk5Var.f400004g);
                            intent2.putExtra(str7, tl3Var3.f410857e);
                            intent2.putExtra("device_type", tl3Var3.f410856d);
                            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent2, (Context) this.f93569e.f51721g.f212491c.get());
                            return;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "Jump to DeviceProfileUI.", null);
                        Context context = (Context) this.f93569e.f51721g.f212491c.get();
                        Intent intent3 = new Intent(context, (Class<?>) ExdeviceDeviceProfileUI.class);
                        if (!(context instanceof Activity)) {
                            intent3.addFlags(268435456);
                        }
                        tl3 tl3Var4 = tl3Var;
                        intent3.putExtra(str7, tl3Var4.f410857e);
                        intent3.putExtra("device_type", tl3Var4.f410856d);
                        intent3.putExtra("device_mac", ul3Var.f411717f);
                        intent3.putExtra("device_brand_name", ul3Var.f411715d);
                        intent3.putExtra("device_alias", ul3Var.f411724p);
                        intent3.putExtra(str8, ul3Var.f411728t);
                        intent3.putExtra(str6, ul3Var.f411727s);
                        intent3.putExtra(str5, ul3Var.f411725q);
                        intent3.putExtra("device_jump_url", ul3Var.f411726r);
                        intent3.putExtra(str4, gk5Var.f400004g);
                        intent3.putExtra("device_has_bound", l3.ya().m1(d3VarN2.h1(), tl3Var4.f410857e) != null);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent3);
                        Collections.reverse(arrayList2);
                        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/model/SearchDeviceGetA8KeyRedirectListener", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(context, "com/tencent/mm/plugin/exdevice/model/SearchDeviceGetA8KeyRedirectListener", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "cat's replace user with stranger", null);
            }
            gk5Var = gk5Var2;
            tl3Var = tl3Var2;
            str6 = "device_title";
            str7 = TPDownloadProxyEnum.USER_DEVICE_ID;
            str8 = "device_desc";
            str5 = "device_icon_url";
            String strG22 = yy0.j1.g(uc4Var.f411507d);
            getA8KeyRedirectEvent = this.f93569e;
            if (getA8KeyRedirectEvent != null) {
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SearchDeviceGetA8KeyRedirectListener", "a8KeyRedirectEvent null", null);
        }
    }
}
