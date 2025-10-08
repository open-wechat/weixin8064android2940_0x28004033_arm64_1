package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OnWxaOptionsChangedEvent;
import com.tencent.mm.autogen.mmdata.rpt.BrandTmplExposeReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeGamePluginReportStruct;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.ft6;
import wq4.gt6;

/* loaded from: classes7.dex */
public class ChattingItemDyeingTemplate extends a0 {

    /* renamed from: r1 */
    public static final String f190406r1;

    /* renamed from: s1 */
    public static Integer f190407s1;

    /* renamed from: t1 */
    public static Integer f190408t1;

    /* renamed from: u1 */
    public static Integer f190409u1;

    /* renamed from: v1 */
    public static int f190410v1;

    /* renamed from: w1 */
    public static int f190411w1;

    /* renamed from: x1 */
    public static final int f190412x1;

    /* renamed from: y1 */
    public static final int f190413y1;
    public com.tencent.mm.pluginsdk.ui.span.x0 A;
    public com.tencent.mm.pluginsdk.ui.span.x0 B;
    public final IListener C;
    public final ym.l D;
    public final View.OnClickListener E;
    public final wu0.g F;
    public String H;
    public String I;
    public int K;
    public final mw0.i L;
    public final mw0.i M;
    public final int V;

    /* renamed from: l1 */
    public com.tencent.mm.ui.widget.dialog.r3 f190415l1;

    /* renamed from: p1 */
    public dm f190417p1;

    /* renamed from: q1 */
    public hm f190418q1;

    /* renamed from: s */
    public nx4.c f190419s;

    /* renamed from: t */
    public com.tencent.mm.ui.widget.dialog.r3 f190420t;

    /* renamed from: u */
    public View.OnClickListener f190421u;

    /* renamed from: v */
    public final am f190422v;

    /* renamed from: w */
    public final View.OnClickListener f190423w;

    /* renamed from: x */
    public final View.OnClickListener f190424x;

    /* renamed from: y */
    public final View.OnClickListener f190426y;

    /* renamed from: z */
    public final View.OnClickListener f190428z;
    public mw0.h G = new mw0.h(true, false);

    /* renamed from: J */
    public int f190414J = 0;
    public String N = "";
    public int P = -1;
    public String Q = "";
    public boolean R = false;
    public boolean S = false;
    public int T = -1;
    public int U = -1;
    public boolean W = false;
    public final rw0.c X = new rw0.c();
    public com.tencent.mm.ui.widget.dialog.i1 Y = null;
    public boolean Z = false;

    /* renamed from: p0 */
    public final WeakReference f190416p0 = new WeakReference(this);

    /* renamed from: x0 */
    public final boolean f190425x0 = pz4.l0.f331997a.a();

    /* renamed from: y0 */
    public final boolean f190427y0 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_pay_receipt_msg_table_reddot_open, false);

    /* renamed from: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$3 */
    public class AnonymousClass3 extends IListener<OnWxaOptionsChangedEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 495598387;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            nx4.c cVar = ChattingItemDyeingTemplate.this.f190419s;
            if (cVar == null) {
                return true;
            }
            cVar.g().runOnUiThread(new zj(this));
            return true;
        }
    }

    static {
        com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9);
        com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9);
        f190406r1 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/infringement?from=8&username=%s&template_id=%s&template_msg_id=%s1&screenshot_localId=%s#wechat_redirect";
        f190407s1 = null;
        f190408t1 = null;
        f190409u1 = null;
        f190410v1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.jj);
        f190411w1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.jj);
        f190412x1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.vo);
        f190413y1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_1);
    }

    public ChattingItemDyeingTemplate() {
        this.V = 0;
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417289j = 132;
        fVar.f417290k = 132;
        fVar.f417294o = R.drawable.bgo;
        this.F = fVar.a();
        this.V = is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a);
        mw0.l lVar = mw0.l.f307374a;
        this.L = lVar.a("name_biz");
        this.M = lVar.a("name_wxa");
        this.f190422v = new am(this, null);
        this.E = new nj(this);
        this.f190423w = new yj(this);
        this.C = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);
        this.D = new al(this);
        this.f190424x = new pl(this);
        this.f190426y = new rl(this);
        this.f190428z = new sl(this);
    }

    public static int O0(Map map) {
        return com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_header.business_type"), 0);
    }

    public static int P0(String str) {
        int iIntValue;
        if (str == null) {
            str = "-1";
        }
        try {
            iIntValue = Integer.valueOf(str).intValue();
        } catch (NumberFormatException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", e16.getMessage(), null);
            iIntValue = -1;
        }
        return com.tencent.mm.sdk.platformtools.x8.o1(Integer.valueOf(iIntValue), -1);
    }

    public static int Q0(Map map) {
        return P0((String) map.get(".msg.appmsg.mmreader.template_detail.new_tmpl_type"));
    }

    public static int Z(String str) {
        return (str == null || !str.startsWith("SUBSCRIPTION")) ? 1014 : 1107;
    }

    public static void a0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, gt gtVar, Map map) {
        chattingItemDyeingTemplate.getClass();
        if (map == null || map.size() == 0) {
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.is_top_msg"), 0);
        String str = (String) map.get(".msg.appmsg.mmreader.template_detail.top_msg_content");
        if (str == null) {
            str = "";
        }
        chattingItemDyeingTemplate.r0(gtVar, iO, str);
        if (gtVar == null || !com.tencent.mm.storage.i1.d(gtVar.f180291a)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("conv_template_msg", "view_clk", new ql(chattingItemDyeingTemplate, gtVar), 12, false);
    }

    public static int a1(Map map, String str, int i16) {
        if (map == null || com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0((String) map.get(str))) {
            return i16;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 == null) {
                str2 = "";
            }
            return Color.parseColor(str2);
        } catch (Exception unused) {
            return i16;
        }
    }

    public static boolean b0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map) {
        chattingItemDyeingTemplate.getClass();
        return chattingItemDyeingTemplate.W0(Q0(map));
    }

    public static void c0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, com.tencent.mm.storage.i8 i8Var) {
        nx4.c cVar = chattingItemDyeingTemplate.f190419s;
        if (cVar == null) {
            return;
        }
        if (((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) cVar.f315255c.a(hx4.d0.class))).o0()) {
            ((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.d0.class))).p0(i16, i8Var);
        } else {
            ((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.a0.class))).q0(i16, i8Var);
        }
    }

    public static void d0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, String str, int i17, int i18) {
        if (chattingItemDyeingTemplate.Z) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21825, Integer.valueOf(i16), str, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), null, chattingItemDyeingTemplate.H, Integer.valueOf(i17), Integer.valueOf(i18), 0, Integer.valueOf(pi.c(str)), pz4.o0.f332003b);
        }
    }

    public static void e0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Context context, String str, long j16) {
        chattingItemDyeingTemplate.getClass();
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] username is null", null);
            return;
        }
        com.tencent.mm.storage.i8 i8VarH2 = j16 > 0 ? ((com.tencent.mm.storage.k8) nt0.n8.b().v()).H2(str, j16) : null;
        if (i8VarH2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] msg is null", null);
        }
        long msgId = i8VarH2 == null ? -1L : i8VarH2.getMsgId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] msgLocalId:%s", Long.valueOf(msgId));
        if (!com.tencent.mm.storage.d3.E4(str)) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
            if (d3VarN == null || !d3VarN.u2()) {
                if (d3VarN == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] contact is null! username:%s", str);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] isContact not ! username:%s", str);
                }
                tw4.e1.s(context, context.getString(R.string.hy6), context.getString(R.string.jz9), null);
                return;
            }
        } else if (((com.tencent.mm.storage.f2) nt0.n8.b().m()).G0(str) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "[gotoChattingUIWithPosition] member is null! username:%s", str);
            tw4.e1.s(context, context.getString(R.string.hy6), context.getString(R.string.jz9), null);
            return;
        }
        Intent intentPutExtra = new Intent().putExtra("Chat_User", str).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("need_hight_item", true).putExtra("msg_local_id", msgId);
        intentPutExtra.setClass(context, ChattingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "gotoChattingUIWithPosition", "(Landroid/content/Context;Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "gotoChattingUIWithPosition", "(Landroid/content/Context;Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void f0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, long j16, long j17, String str, int i16, String str2) {
        chattingItemDyeingTemplate.getClass();
        ((com.tencent.mm.feature.finder.live.c) ((s00.p0) bv4.n0.c(s00.p0.class))).getClass();
        yc2.m1 m1Var = yc2.m1.f434097d;
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f("temp_7");
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).cb(j16, j17, str, i16, 0L, yc2.u1.f434591n, "temp_7", "", 0, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0.f4((y00.w0) mVarC, yc2.n4.f434176i, str, j17, 0, "", str2, 1L, "", "", "", "", "", "", 0L, 0, null, 57344, null);
    }

    public static void g0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, WeakReference weakReference, View view, com.tencent.mm.storage.i8 i8Var, Map map, String str) {
        chattingItemDyeingTemplate.getClass();
        BrandTmplExposeReportStruct brandTmplExposeReportStruct = new BrandTmplExposeReportStruct();
        brandTmplExposeReportStruct.f52740d = 2L;
        brandTmplExposeReportStruct.f52741e = System.currentTimeMillis();
        brandTmplExposeReportStruct.f52742f = brandTmplExposeReportStruct.b(gl.d4.COL_USERNAME, str, true);
        brandTmplExposeReportStruct.f52743g = brandTmplExposeReportStruct.b("templateId", chattingItemDyeingTemplate.H, true);
        brandTmplExposeReportStruct.f52744h = brandTmplExposeReportStruct.b("templateTitle", chattingItemDyeingTemplate.N, true);
        brandTmplExposeReportStruct.f52745i = brandTmplExposeReportStruct.b("templateContent", chattingItemDyeingTemplate.X.f350274f, true);
        brandTmplExposeReportStruct.f52747k = brandTmplExposeReportStruct.b("objectType", pi.b(str), true);
        brandTmplExposeReportStruct.k();
        chattingItemDyeingTemplate.g1(5, i8Var.V0(), str);
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, i8Var, map, 5);
        }
        nt0.n8.e().a(1198, new lj(chattingItemDyeingTemplate, view, i8Var, map, weakReference));
        vt0.h0 h0Var = (vt0.h0) bv4.n0.c(vt0.h0.class);
        String strJ = i8Var.j();
        ((vt0.a) h0Var).getClass();
        vt0.u0 u0Var = new vt0.u0(strJ);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190420t;
        if (r3Var != null && r3Var.isShowing()) {
            chattingItemDyeingTemplate.f190420t.dismiss();
        }
        chattingItemDyeingTemplate.f190420t = tw4.e1.P(view.getContext(), view.getResources().getString(R.string.yv), view.getResources().getString(R.string.zq), true, true, new mj(chattingItemDyeingTemplate, u0Var));
        nt0.n8.e().g(u0Var);
    }

    public static boolean h0(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        chattingItemDyeingTemplate.getClass();
        int iO = rg0.j1.d().o();
        boolean z16 = iO == 6 || iO == 4;
        if (!z16) {
            co.a.makeText(chattingItemDyeingTemplate.f190419s.g(), chattingItemDyeingTemplate.f190419s.q().getString(R.string.wu), 0).show();
        }
        return z16;
    }

    public static void i0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map, boolean z16, boolean z17, rt rtVar, String str, boolean z18) {
        chattingItemDyeingTemplate.getClass();
        boolean z19 = false;
        chattingItemDyeingTemplate.i1(rtVar, z16 ? 0 : 8, map);
        int iP0 = P0((String) map.get(".msg.appmsg.mmreader.template_detail.new_tmpl_type"));
        mw0.h hVar = chattingItemDyeingTemplate.G;
        boolean z26 = !z16;
        hVar.f307367a = z26;
        SubscribeMsgTmpItem subscribeMsgTmpItem = new SubscribeMsgTmpItem(chattingItemDyeingTemplate.H, iP0, z26 ? 1 : 0, z17);
        mw0.h hVar2 = chattingItemDyeingTemplate.G;
        subscribeMsgTmpItem.f67695u = hVar2.f307370d;
        subscribeMsgTmpItem.f67694t = hVar2.f307369c;
        subscribeMsgTmpItem.f67697w = hVar2.f307371e;
        if (hVar2.f307372f && !z16) {
            z19 = true;
        }
        subscribeMsgTmpItem.f67698x = z19;
        subscribeMsgTmpItem.f67699y = O0(map);
        mw0.i iVar = z18 ? chattingItemDyeingTemplate.M : chattingItemDyeingTemplate.L;
        tw4.u7.m(chattingItemDyeingTemplate.f190419s.g(), z16 ? chattingItemDyeingTemplate.f190419s.q().getString(R.string.hdh) : chattingItemDyeingTemplate.f190419s.q().getString(R.string.hde));
        iVar.a(str, subscribeMsgTmpItem, new qk(chattingItemDyeingTemplate));
    }

    public static void j0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, boolean z16, String str, rt rtVar) {
        tw4.e1.B(chattingItemDyeingTemplate.f190419s.g(), z16 ? chattingItemDyeingTemplate.f190419s.g().getString(R.string.hcb) : chattingItemDyeingTemplate.f190419s.g().getString(R.string.hdb), z16 ? chattingItemDyeingTemplate.f190419s.g().getString(R.string.hcc) : chattingItemDyeingTemplate.f190419s.g().getString(R.string.hdc), chattingItemDyeingTemplate.f190419s.g().getString(R.string.hdf), chattingItemDyeingTemplate.f190419s.g().getString(R.string.sg), true, new mk(chattingItemDyeingTemplate, str, z16), null).setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k0(com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate r10, com.tencent.mm.ui.chatting.viewitems.xs r11, com.tencent.mm.ui.chatting.viewitems.gt r12, int r13) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.k0(com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate, com.tencent.mm.ui.chatting.viewitems.xs, com.tencent.mm.ui.chatting.viewitems.gt, int):void");
    }

    public static void l0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str) {
        chattingItemDyeingTemplate.getClass();
        try {
            ((hy.e) ((np.m) bv4.n0.c(np.m.class))).aa(new np.a(chattingItemDyeingTemplate.f190419s.g()), new gf5.x5().parseFrom(Base64.decode(str, 0)), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "ecsJump %d", Integer.valueOf(str.length()));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "parse jumpInfo error: %s", e16);
        }
    }

    public static void m0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, zs zsVar, Map map, com.tencent.mm.storage.i8 i8Var, String str) {
        chattingItemDyeingTemplate.getClass();
        Object tag = zsVar.f193232i.getTag();
        chattingItemDyeingTemplate.B0(zsVar, map, i8Var, str, tag instanceof gt ? ((gt) tag).f191146d : null);
    }

    public static void n0(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, Map map, String str) {
        chattingItemDyeingTemplate.getClass();
        if (bu0.z.l(str) && chattingItemDyeingTemplate.V0(map)) {
            rw0.e.b(i16, chattingItemDyeingTemplate.X, O0(map), pz4.o0.f332003b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A0(com.tencent.mm.ui.chatting.viewitems.xs r24, java.util.Map r25, com.tencent.mm.storage.i8 r26, com.tencent.mm.ui.chatting.adapter.q r27, int r28, int r29) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.A0(com.tencent.mm.ui.chatting.viewitems.xs, java.util.Map, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.adapter.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0008  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View B(android.view.LayoutInflater r8, android.view.View r9) {
        /*
            r7 = this;
            if (r9 == 0) goto L8
            java.lang.Object r0 = r9.getTag()
            if (r0 != 0) goto Lac
        L8:
            com.tencent.mm.ui.chatting.viewitems.zi r9 = new com.tencent.mm.ui.chatting.viewitems.zi
            int r0 = r7.N0()
            r9.<init>(r8, r0)
            boolean r8 = r7.f190425x0
            if (r8 == 0) goto L9c
            android.content.Context r8 = r9.getContext()
            r0 = 2131299958(0x7f090e76, float:1.8217932E38)
            android.view.View r0 = r9.findViewById(r0)
            r1 = 3
            r2 = 2131300259(0x7f090fa3, float:1.8218543E38)
            if (r0 == 0) goto L37
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            boolean r4 = r3 instanceof android.widget.RelativeLayout.LayoutParams
            if (r4 == 0) goto L37
            r4 = r3
            android.widget.RelativeLayout$LayoutParams r4 = (android.widget.RelativeLayout.LayoutParams) r4
            r4.addRule(r1, r2)
            r0.setLayoutParams(r3)
        L37:
            com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView r0 = new com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView
            r3 = 0
            r4 = 2131820873(0x7f110149, float:1.9274473E38)
            r0.<init>(r8, r3, r4)
            r0.setId(r2)
            r2 = 8
            r0.setVisibility(r2)
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r3 = 2131165484(0x7f07012c, float:1.7945186E38)
            int r3 = is4.a.h(r8, r3)
            r4 = -1
            r2.<init>(r4, r3)
            r3 = 2131300264(0x7f090fa8, float:1.8218553E38)
            r2.addRule(r1, r3)
            android.content.res.Resources r1 = r8.getResources()
            r3 = 2131165465(0x7f070119, float:1.7945148E38)
            int r1 = r1.getDimensionPixelSize(r3)
            android.content.res.Resources r4 = r8.getResources()
            int r3 = r4.getDimensionPixelSize(r3)
            r4 = 0
            r2.setMargins(r1, r4, r3, r4)
            android.content.res.Resources r1 = r8.getResources()
            r3 = 2131165448(0x7f070108, float:1.7945113E38)
            int r1 = r1.getDimensionPixelSize(r3)
            android.content.res.Resources r5 = r8.getResources()
            r6 = 2131165388(0x7f0700cc, float:1.7944992E38)
            int r5 = r5.getDimensionPixelSize(r6)
            android.content.res.Resources r8 = r8.getResources()
            int r8 = r8.getDimensionPixelSize(r3)
            r0.setPadding(r1, r5, r8, r4)
            r8 = 16
            r0.setGravity(r8)
            r9.addView(r0, r2)
            goto La1
        L9c:
            com.tencent.mm.ui.chatting.viewitems.uo r8 = new com.tencent.mm.ui.chatting.viewitems.uo
            r8.<init>(r9)
        La1:
            com.tencent.mm.ui.chatting.viewitems.xs r8 = new com.tencent.mm.ui.chatting.viewitems.xs
            r8.<init>()
            r8.a(r9)
            r9.setTag(r8)
        Lac:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.B(android.view.LayoutInflater, android.view.View):android.view.View");
    }

    public final void B0(zs zsVar, Map map, com.tencent.mm.storage.i8 i8Var, String str, com.tencent.mm.ui.chatting.adapter.q qVar) {
        if (!(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_footer"), 0) == 1) || !(true ^ (zsVar.f193227d.f192319a.getVisibility() == 0 && (zsVar.f193227d.f192341p.getVisibility() == 0 || zsVar.f193227d.f192335j.getVisibility() == 0)))) {
            zsVar.f193232i.setText((CharSequence) null);
            zsVar.f193232i.setVisibility(8);
            return;
        }
        String str2 = (String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.footer_wording");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.footer_action_wording");
        String str4 = str3 != null ? str3 : "";
        String str5 = String.format("%s%s", str2, str4);
        SpannableString spannableString = new SpannableString(str5);
        int iIndexOf = str5.indexOf(str4);
        int length = str4.length() + iIndexOf;
        gt gtVar = new gt(i8Var, str);
        gtVar.f191146d = qVar;
        zsVar.f193232i.setTag(gtVar);
        this.A = new cj(this, f190412x1, f190413y1, zsVar);
        zsVar.f193232i.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this.f190419s.g()));
        spannableString.setSpan(this.A, iIndexOf, length, 17);
        zsVar.f193232i.setText(spannableString);
        zsVar.f193232i.setVisibility(0);
        f1(false, i8Var, map, str);
    }

    public void C0(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException, UnsupportedEncodingException {
        int i16;
        rt rtVar;
        String str2;
        rw0.c cVar2;
        at atVar;
        this.f190419s = cVar;
        if (f190407s1 == null) {
            f190407s1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.dv));
            f190408t1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.cn));
            f190409u1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.d7));
        }
        f190410v1 = cVar.g().getResources().getColor(R.color.jj);
        f190411w1 = cVar.g().getResources().getColor(R.color.jj);
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        this.Z = ((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) iVar.a(hx4.d0.class))).n0();
        zs zsVar = (zs) g0Var;
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "filling fail, values is empty", null);
            zsVar.f193225b.setVisibility(8);
            return;
        }
        zsVar.f193225b.setVisibility(0);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.template_op_type"), 0);
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.is_pay_recepit"), 0);
        String str3 = (String) mapC.get(".msg.appmsg.template_id");
        if (str3 == null) {
            str3 = "";
        }
        this.H = str3;
        this.P = Q0(mapC);
        this.K = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.pay_style"), 0);
        String str4 = (String) mapC.get(".msg.appmsg.mmreader.template_header.transaction_id");
        if (str4 == null) {
            str4 = "";
        }
        this.Q = str4;
        String str5 = this.H;
        rw0.c cVar3 = this.X;
        cVar3.getClass();
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        cVar3.f350271c = str5;
        cVar3.f350272d = this.P;
        cVar3.f350280l = ah0.v.t(i8Var.P0());
        String str6 = (String) mapC.get(".msg.appmsg.template_unique_msgid");
        if (str6 == null) {
            str6 = "";
        }
        cVar3.f350285q = str6;
        cVar3.f350286r = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.template_sub_type"), 0);
        cVar3.f350281m = iO2;
        this.C.dead();
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) iVar.a(ym.j.class))).c(this.D);
        if (zsVar instanceof xs) {
            xs xsVar = (xs) zsVar;
            xsVar.f193070k.setVisibility(8);
            hx4.d0 d0Var = (hx4.d0) iVar.a(hx4.d0.class);
            ys ysVar = xsVar.f193073n;
            at atVar2 = xsVar.f193072m;
            if (d0Var != null) {
                i16 = iO;
                long msgId = i8Var.getMsgId();
                com.tencent.mm.ui.chatting.component.d7 d7Var = (com.tencent.mm.ui.chatting.component.d7) d0Var;
                if (d7Var.m0(msgId)) {
                    long jJ0 = d7Var.j0(msgId);
                    if (jJ0 < 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "filling content of group, id: %d", Long.valueOf(msgId));
                        xsVar.f193225b.setVisibility(8);
                        xsVar.timeTV.setVisibility(8);
                        atVar2.f190620a.setVisibility(8);
                        ysVar.f193156a.setVisibility(8);
                        return;
                    }
                    int size = d7Var.l0(jJ0) == null ? 0 : d7Var.l0(jJ0).size();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "filling end of group, id: %d, head id: %d, group size: %d", Long.valueOf(msgId), Long.valueOf(jJ0), Integer.valueOf(size));
                    gt gtVar = new gt(i8Var, str);
                    gtVar.f191146d = zsVar;
                    xsVar.f193070k.setVisibility(0);
                    TextView textView = xsVar.f193070k;
                    textView.setText(textView.getContext().getString(R.string.b66, Integer.valueOf(size)));
                    xsVar.f193070k.setTag(gtVar);
                    ysVar.f193156a.setTag(gtVar);
                    xsVar.f193070k.setOnClickListener(new xl(this, xsVar));
                    ysVar.f193156a.setOnBackgroundCardClickListener(new aj(this, xsVar));
                    xsVar.timeTV.setVisibility(0);
                    xsVar.timeTV.setText(qp4.m1.f(zsVar.timeTV.getContext(), i8Var.getCreateTime(), false));
                    atVar2.f190620a.setVisibility(8);
                    A0(xsVar, mapC, i8Var, zsVar, size, i16);
                    ysVar.f193156a.setVisibility(0);
                    return;
                }
                atVar = atVar2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "normal msg, id: %d", Long.valueOf(msgId));
            } else {
                atVar = atVar2;
                i16 = iO;
            }
            atVar.f190620a.setVisibility(0);
            ysVar.f193156a.setVisibility(8);
        } else {
            i16 = iO;
        }
        rt rtVar2 = zsVar.f193230g;
        zsVar.f193227d = rtVar2;
        dt dtVar = zsVar.f193226c;
        et etVar = zsVar.f193229f;
        rt rtVar3 = zsVar.f193228e;
        if (i16 != 0) {
            View view = dtVar.f190836a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (iO3 == 1) {
                View view2 = zsVar.f193227d.f192319a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = rtVar3.f192319a;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                zsVar.f193227d = rtVar3;
            } else {
                View view4 = zsVar.f193227d.f192319a;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = rtVar3.f192319a;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = etVar.f190962a;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rtVar = rtVar3;
            str2 = "";
            cVar2 = cVar3;
            G0(zsVar, mapC, i8Var, zsVar, i16);
            View view7 = zsVar.f193227d.f192319a;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            rtVar = rtVar3;
            str2 = "";
            cVar2 = cVar3;
            View view8 = rtVar2.f192319a;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = rtVar.f192319a;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = etVar.f190962a;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            H0(zsVar, mapC, i8Var, zsVar);
            View view11 = dtVar.f190836a;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L0(zsVar);
        if (com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold"), 0) == 1) {
            View view12 = zsVar.f193227d.f192319a;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view13 = rtVar.f192319a;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view14 = dtVar.f190836a;
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view15 = etVar.f190962a;
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(0);
            Collections.reverse(arrayList15);
            ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingForWCPay", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z0(zsVar, mapC, i8Var, str);
        }
        if (com.tencent.mm.storage.d3.C4(i8Var.V0())) {
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId());
            if (!((i8VarCh.F & 16384) != 0)) {
                String str7 = cm.a(mapC).f190734b;
                WeGamePluginReportStruct weGamePluginReportStruct = new WeGamePluginReportStruct();
                weGamePluginReportStruct.f60004d = 1L;
                weGamePluginReportStruct.f60005e = 2L;
                weGamePluginReportStruct.f60006f = weGamePluginReportStruct.b("BizContent", str7, true);
                weGamePluginReportStruct.k();
                i8VarCh.t1(i8VarCh.F | 16384);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8VarCh, true);
            }
        }
        long msgId2 = i8Var.getMsgId();
        hx4.a0 a0Var = (hx4.a0) iVar.a(hx4.a0.class);
        if (a0Var == null) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[12];
            objArr[0] = this.H;
            String str8 = (String) mapC.get(".msg.fromusername");
            if (str8 == null) {
                str8 = str2;
            }
            objArr[1] = str8;
            objArr[2] = 111111;
            objArr[3] = Integer.valueOf(this.P);
            objArr[4] = this.N;
            objArr[5] = Integer.valueOf(O0(mapC));
            objArr[6] = Integer.valueOf(M0());
            objArr[7] = cVar2.f350274f;
            objArr[8] = Integer.valueOf(s1(cVar2.f350275g));
            objArr[9] = cVar2.f350276h;
            objArr[10] = str2;
            objArr[11] = 0;
            g0Var2.c(11608, objArr);
            return;
        }
        com.tencent.mm.ui.chatting.component.l6 l6Var = (com.tencent.mm.ui.chatting.component.l6) a0Var;
        if (((HashSet) l6Var.f187723q).contains(Long.valueOf(msgId2))) {
            return;
        }
        ((HashSet) l6Var.f187723q).add(Long.valueOf(msgId2));
        int i17 = l6Var.f187722p;
        com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[12];
        objArr2[0] = this.H;
        String str9 = (String) mapC.get(".msg.fromusername");
        if (str9 == null) {
            str9 = str2;
        }
        objArr2[1] = str9;
        objArr2[2] = 111111;
        objArr2[3] = Integer.valueOf(this.P);
        objArr2[4] = this.N;
        objArr2[5] = Integer.valueOf(O0(mapC));
        objArr2[6] = Integer.valueOf(M0());
        objArr2[7] = cVar2.f350274f;
        objArr2[8] = Integer.valueOf(s1(cVar2.f350275g));
        objArr2[9] = cVar2.f350276h;
        objArr2[10] = str2;
        objArr2[11] = Integer.valueOf(i17);
        g0Var3.c(11608, objArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    public final void D0(rt rtVar, Map map) throws UnsupportedEncodingException {
        View view;
        ArrayList arrayList;
        int i16;
        ArrayList arrayList2 = new ArrayList();
        ?? r46 = 0;
        int i17 = 0;
        int iRound = 0;
        while (true) {
            if (i17 >= 100) {
                break;
            }
            String str = ".msg.appmsg.mmreader.template_detail.line_content.lines.line";
            if (i17 != 0) {
                str = ".msg.appmsg.mmreader.template_detail.line_content.lines.line" + i17;
            }
            String str2 = (String) map.get(str + ".value.word");
            String str3 = (String) map.get(str + ".key.word");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingLines: lines count=%d", Integer.valueOf(i17));
                break;
            }
            String str4 = (String) map.get(str + ".value.strikethrough_word");
            pt ptVar = new pt();
            ptVar.f192117b = str2;
            ptVar.f192118c = str4;
            ptVar.f192116a = str3 != null ? str3 : "";
            if (com.tencent.mm.ui.oj.C()) {
                ptVar.f192119d = a1(map, str + ".key.wxcolors.wxcolor1", a1(map, str + ".key.wxcolors.wxcolor", a1(map, str + ".key.color", f190410v1)));
                int iA1 = a1(map, str + ".value.wxcolors.wxcolor1", a1(map, str + ".value.wxcolors.wxcolor", a1(map, str + ".value.color", this.f190419s.g().getResources().getColor(R.color.a0c))));
                ptVar.f192120e = iA1;
                ptVar.f192120e = com.tencent.mm.ui.oj.d(iA1);
            } else {
                ptVar.f192119d = a1(map, str + ".key.wxcolors.wxcolor", a1(map, str + ".key.color", f190410v1));
                ptVar.f192120e = a1(map, str + ".value.wxcolors.wxcolor", a1(map, str + ".value.color", this.f190419s.g().getResources().getColor(R.color.a0c)));
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".key.hide");
            ptVar.f192121f = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(sb6.toString()), 0) != 0;
            String str5 = ptVar.f192116a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                i16 = 0;
            } else {
                int i18 = 0;
                i16 = 0;
                while (i18 < str5.length()) {
                    int i19 = i18 + 1;
                    i16 = str5.substring(i18, i19).matches("[\u0391-\uffe5]") ? i16 + 2 : i16 + 1;
                    i18 = i19;
                }
            }
            int i26 = (i16 + 1) / 2;
            if (i26 > iRound) {
                iRound = i26;
            }
            arrayList2.add(ptVar);
            i17++;
        }
        float fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (iRound > 8 || (iRound >= 7 && fQ > 1.12f)) {
            iRound = Math.round((Math.min(8, iRound) * 1.0f) / Math.max(1.0f, fQ));
        }
        LinearLayout linearLayout = rtVar.f192350y;
        linearLayout.setVisibility(0);
        View viewFindViewById = ((ViewGroup) rtVar.f192350y.getParent()).findViewById(R.id.cpm);
        if (viewFindViewById != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (linearLayout.getChildCount() > arrayList2.size()) {
            if (arrayList2.size() == 0) {
                linearLayout.removeAllViews();
            } else {
                linearLayout.removeViews(arrayList2.size(), linearLayout.getChildCount() - arrayList2.size());
            }
        }
        StringBuilder sb7 = new StringBuilder();
        int childCount = linearLayout.getChildCount();
        int i27 = 0;
        while (i27 < arrayList2.size()) {
            pt ptVar2 = (pt) arrayList2.get(i27);
            if (i27 < childCount) {
                view = (LinearLayout) linearLayout.getChildAt(i27);
            } else {
                View view2 = (LinearLayout) LayoutInflater.from(this.f190419s.g()).inflate(R.layout.t4, (ViewGroup) null, (boolean) r46);
                qt qtVar = new qt();
                qtVar.f192208a = (TextView) view2.findViewById(R.id.i28);
                qtVar.f192209b = (TextView) view2.findViewById(R.id.i2h);
                view2.setTag(qtVar);
                view2.setImportantForAccessibility(1);
                linearLayout.addView(view2);
                view = view2;
            }
            if (i27 == 0) {
                arrayList = arrayList2;
                view.setPadding(view.getPaddingLeft(), r46, view.getPaddingRight(), view.getPaddingBottom());
            } else {
                arrayList = arrayList2;
            }
            qt qtVar2 = (qt) view.getTag();
            if (ptVar2.f192121f) {
                qtVar2.f192208a.setVisibility(8);
            } else {
                qtVar2.f192208a.setVisibility(r46);
                qtVar2.f192208a.setEms(iRound);
                qtVar2.f192208a.setTextColor(com.tencent.mm.ui.oj.d(ptVar2.f192119d));
                qtVar2.f192208a.setText(ptVar2.f192116a);
            }
            boolean z16 = (qtVar2.f192209b.getPaint().getFlags() & 16) != 0 ? true : r46;
            if (com.tencent.mm.sdk.platformtools.x8.K0(ptVar2.f192118c)) {
                qtVar2.f192209b.setText(ptVar2.f192117b);
                if (z16) {
                    qtVar2.f192209b.getPaint().setFlags(qtVar2.f192209b.getPaintFlags() & (-17));
                }
            } else {
                qtVar2.f192209b.setText(ptVar2.f192118c);
                if (!z16) {
                    qtVar2.f192209b.getPaint().setFlags(qtVar2.f192209b.getPaintFlags() | 16);
                }
            }
            qtVar2.f192209b.setTextColor(com.tencent.mm.ui.oj.d(ptVar2.f192120e));
            qtVar2.f192208a.setImportantForAccessibility(2);
            qtVar2.f192209b.setImportantForAccessibility(2);
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1);
            if (((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) this.f190419s.f315255c.a(hx4.a0.class))).p0() && q1(iO)) {
                View view3 = rtVar.f192319a;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.ri);
                }
                qtVar2.f192209b.setBackgroundResource(R.drawable.n7);
                qtVar2.f192209b.setTag(new im(ptVar2.f192116a, ptVar2.f192117b, ptVar2.f192121f));
                qtVar2.f192209b.setLongClickable(true);
                qtVar2.f192209b.setClickable(true);
                TextView textView = qtVar2.f192209b;
                nx4.c cVar = this.f190419s;
                if (this.f190418q1 == null) {
                    this.f190418q1 = new hm(cVar);
                }
                textView.setOnLongClickListener(this.f190418q1);
                TextView textView2 = qtVar2.f192209b;
                if (this.f190417p1 == null) {
                    this.f190417p1 = new dm(null);
                }
                textView2.setOnClickListener(this.f190417p1);
            } else {
                View view4 = rtVar.f192319a;
                if (view4 != null) {
                    view4.setBackgroundResource(R.drawable.rl);
                }
                qtVar2.f192209b.setTag(null);
                qtVar2.f192209b.setLongClickable(false);
                qtVar2.f192209b.setClickable(false);
                if (eo.h.c(16)) {
                    qtVar2.f192209b.setBackground(null);
                } else {
                    qtVar2.f192209b.setBackgroundDrawable(null);
                }
            }
            String str6 = ptVar2.f192116a;
            if (str6 == null) {
                str6 = "";
            }
            sb7.append(str6);
            sb7.append(":");
            String str7 = ptVar2.f192117b;
            if (str7 == null) {
                str7 = "";
            }
            sb7.append(str7);
            sb7.append("\n");
            i27++;
            arrayList2 = arrayList;
            r46 = 0;
        }
        String string = sb7.toString();
        try {
            string = URLEncoder.encode(string, ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", e16.toString(), null);
        }
        rw0.c cVar2 = this.X;
        cVar2.getClass();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        cVar2.f350274f = string;
        if (linearLayout.getChildCount() == 0) {
            View view5 = rtVar.f192349x;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(8);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.line_content.topline.key.hide_dash_line"), 0) != 0) {
            View view6 = rtVar.f192349x;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view7 = rtVar.f192349x;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingLines", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        linearLayout.setVisibility(0);
    }

    public final void E0(rt rtVar, Map map, com.tencent.mm.storage.i8 i8Var) {
        String str = (String) map.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        boolean zFa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str);
        if (this.Z && rtVar.f192337l.getTag(R.id.k8v) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingMoreVNew handled by app single talker chat", null);
            rtVar.f192338m.setTag(R.id.k8v, i8Var);
            rtVar.f192338m.setOnClickListener(this.f190421u);
            View view = rtVar.f192338m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = rtVar.f192337l;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = rtVar.f192343r;
            view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), view3.getPaddingRight(), this.f190425x0 ? view3.getPaddingBottom() : 0);
            return;
        }
        if (zFa && "notifymessage".equals(i8Var.V0())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingMoreVNew handled by app brand", null);
            rtVar.f192338m.setTag(null);
            View view4 = rtVar.f192338m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (com.tencent.mm.storage.d3.a4(i8Var.V0()) && bu0.z.l(str) && W0(Q0(map))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingMoreVNew handled by biz subscribe msg", null);
            rtVar.f192338m.setTag(null);
            View view5 = rtVar.f192338m;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_header.show_complaint_button"), 0) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingMoreVNew showMoreV false", null);
            rtVar.f192337l.setTag(null);
            rtVar.f192338m.setTag(null);
            View view6 = rtVar.f192337l;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = rtVar.f192338m;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        am amVar = this.f190422v;
        amVar.f190606d = rtVar;
        if (rtVar.f192329f.getVisibility() == 0) {
            rtVar.f192337l.setTag(i8Var);
            rtVar.f192337l.setOnClickListener(amVar);
            View view8 = rtVar.f192337l;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = rtVar.f192338m;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (rtVar.f192343r.getVisibility() == 0) {
            rtVar.f192338m.setTag(i8Var);
            rtVar.f192338m.setOnClickListener(amVar);
            View view10 = rtVar.f192338m;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view11 = rtVar.f192337l;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            rtVar.f192337l.setTag(null);
            rtVar.f192338m.setTag(null);
            View view12 = rtVar.f192337l;
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view12, arrayList11.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view13 = rtVar.f192338m;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(view13, arrayList12.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) this.f190419s.f315255c.a(hx4.p.class))).f187876m) {
            View view14 = rtVar.f192337l;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(view14, arrayList13.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view15 = rtVar.f192338m;
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(view15, arrayList14.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVNew", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void F0(dt dtVar, Map map, com.tencent.mm.storage.i8 i8Var) {
        if (!(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.category.item.show_complaint_button"), 0) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "fillingMoreVNew showMoreV false", null);
            dtVar.f190838c.setTag(null);
            dtVar.f190839d.setTag(null);
            View view = dtVar.f190838c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = dtVar.f190839d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int visibility = dtVar.f190837b.getVisibility();
        am amVar = this.f190422v;
        if (visibility == 0) {
            dtVar.f190838c.setTag(i8Var);
            dtVar.f190838c.setOnClickListener(amVar);
            View view3 = dtVar.f190838c;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = dtVar.f190839d;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            dtVar.f190839d.setTag(i8Var);
            dtVar.f190839d.setOnClickListener(amVar);
            View view5 = dtVar.f190839d;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = dtVar.f190838c;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) this.f190419s.f315255c.a(hx4.p.class))).f187876m) {
            View view7 = dtVar.f190838c;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = dtVar.f190839d;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingMoreVOld", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingTopSlot;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:485:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0b66  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0c7f  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0ca2  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0cdf  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x0ce1  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0cff  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0d47  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G0(com.tencent.mm.ui.chatting.viewitems.zs r50, java.util.Map r51, com.tencent.mm.storage.i8 r52, com.tencent.mm.ui.chatting.adapter.q r53, int r54) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 3418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.G0(com.tencent.mm.ui.chatting.viewitems.zs, java.util.Map, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.adapter.q, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0b87 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0b6c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H0(com.tencent.mm.ui.chatting.viewitems.zs r39, java.util.Map r40, com.tencent.mm.storage.i8 r41, com.tencent.mm.ui.chatting.adapter.q r42) {
        /*
            Method dump skipped, instructions count: 3097
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.H0(com.tencent.mm.ui.chatting.viewitems.zs, java.util.Map, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.adapter.q):void");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    public final void I0(ImageView imageView, com.tencent.mm.storage.i8 i8Var, Map map) {
        String str = (String) map.get(".msg.appmsg.mmreader.category.item.right_cover_url");
        if (imageView != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                imageView.setVisibility(8);
            } else {
                vu0.a.b().m(str, imageView, new fl(this, imageView));
            }
        }
    }

    public final void J0(rt rtVar, Map map) throws Resources.NotFoundException {
        LinearLayout linearLayout;
        String str = (String) map.get(".msg.appmsg.mmreader.template_detail.line_content.topline.key.word");
        String str2 = (String) map.get(".msg.appmsg.mmreader.template_detail.line_content.topline.value.word");
        String str3 = (String) map.get(".msg.appmsg.mmreader.template_detail.line_content.topline.value.strikethrough_word");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            rtVar.f192344s.setVisibility(8);
            return;
        }
        int color = this.f190419s.g().getResources().getColor(R.color.a0c);
        int iD = com.tencent.mm.ui.oj.d(!com.tencent.mm.ui.oj.C() ? a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.key.wxcolors.wxcolor", a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.key.color", color)) : a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.key.wxcolors.wxcolor1", a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.key.wxcolors.wxcolor", a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.key.color", color))));
        int iD2 = com.tencent.mm.ui.oj.d(a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.value.color", this.f190419s.g().getResources().getColor(R.color.a0c)));
        int iD3 = com.tencent.mm.ui.oj.d(a1(map, ".msg.appmsg.mmreader.template_detail.line_content.topline.value.strikethrough_word_color", this.f190419s.g().getResources().getColor(R.color.t_)));
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.line_content.topline.value.small_text_count"), 0);
        rtVar.f192345t.setTextColor(iD);
        rtVar.f192347v.setTextColor(iD2);
        rtVar.f192348w.setTextColor(iD3);
        rtVar.f192348w.getPaint().setFlags(16);
        rtVar.f192348w.getPaint().setAntiAlias(true);
        rtVar.f192348w.setTextSize(0, is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.ca));
        rtVar.f192345t.setText(str);
        if (iO <= 0 || iO >= str2.length()) {
            rtVar.f192346u.setTypeface(Typeface.DEFAULT);
            rtVar.f192346u.setVisibility(8);
            if (str2.contains("\uffe5") || str2.contains("\u00a5") || str2.contains("$") || str2.contains("\uff04")) {
                TextView textView = rtVar.f192347v;
                qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
                Activity activityG = this.f190419s.g();
                ((pb0.s3) g0Var).getClass();
                textView.setTypeface(com.tencent.mm.wallet_core.ui.r1.H(activityG, 0));
                rtVar.f192347v.setTextSize(1, 40.0f);
                rtVar.f192347v.setIncludeFontPadding(true);
            } else {
                rtVar.f192347v.setTypeface(Typeface.DEFAULT);
                com.tencent.mm.ui.oj.o0(rtVar.f192347v.getPaint(), 0.8f);
                rtVar.f192347v.setTextSize(1, 32.0f);
                rtVar.f192347v.setIncludeFontPadding(false);
            }
            rtVar.f192347v.setText(str2);
        } else {
            rtVar.f192346u.setVisibility(0);
            rtVar.f192346u.setText(str2.substring(0, iO));
            rtVar.f192346u.setTextColor(iD2);
            TextView textView2 = rtVar.f192346u;
            qb0.g0 g0Var2 = (qb0.g0) bv4.n0.c(qb0.g0.class);
            Activity activityG2 = this.f190419s.g();
            ((pb0.s3) g0Var2).getClass();
            textView2.setTypeface(com.tencent.mm.wallet_core.ui.r1.H(activityG2, 0));
            TextView textView3 = rtVar.f192347v;
            qb0.g0 g0Var3 = (qb0.g0) bv4.n0.c(qb0.g0.class);
            Activity activityG3 = this.f190419s.g();
            ((pb0.s3) g0Var3).getClass();
            textView3.setTypeface(com.tencent.mm.wallet_core.ui.r1.H(activityG3, 0));
            rtVar.f192347v.setTextSize(1, 40.0f);
            rtVar.f192346u.setTextSize(1, 40.0f);
            rtVar.f192347v.setIncludeFontPadding(true);
            rtVar.f192347v.setText(str2.substring(iO));
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str3);
        boolean z16 = rtVar.f192320a0;
        if (zK0) {
            rtVar.f192348w.setVisibility(8);
        } else {
            rtVar.f192348w.setText(str3);
            if (z16) {
                TextView textView4 = rtVar.f192348w;
                qb0.g0 g0Var4 = (qb0.g0) bv4.n0.c(qb0.g0.class);
                Activity activityG4 = this.f190419s.g();
                ((pb0.s3) g0Var4).getClass();
                textView4.setTypeface(com.tencent.mm.wallet_core.ui.r1.H(activityG4, 7));
            } else {
                rtVar.f192348w.setTypeface(Typeface.DEFAULT);
            }
            rtVar.f192348w.setVisibility(0);
        }
        StringBuilder sb6 = new StringBuilder();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            sb6.append(str);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            sb6.append(str2);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            sb6.append(" ");
            sb6.append(this.f190419s.q().getString(R.string.b3d));
            sb6.append(str3);
        }
        String str4 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_middle_tips_word");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            sb6.append(str4);
        }
        String str5 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail_word");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            sb6.append(str5);
        }
        rtVar.f192344s.setContentDescription(sb6.toString());
        rtVar.f192344s.setVisibility(0);
        if (z16 && this.f190425x0 && (linearLayout = rtVar.f192344s) != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var != null && menuItem.getItemId() == 102) {
            vn0.c cVarA = vn0.c.a(i8Var.j());
            if ((((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) cVar.f315255c.a(hx4.a0.class))).p0() || ((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) cVar.f315255c.a(hx4.h.class))).j0() || i8Var.E2()) && q1(cVarA.f384992a)) {
                int i16 = cVarA.f384997f;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(cVarA.f384994c);
                sb6.append("\n");
                if (i16 != 0) {
                    List list = cVarA.f385000i;
                    if (list != null) {
                        ArrayList arrayList = (ArrayList) list;
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                vn0.b bVar = (vn0.b) it.next();
                                sb6.append(bVar.f384990a);
                                sb6.append(":");
                                sb6.append(bVar.f384991b);
                                sb6.append("\n");
                            }
                            if (sb6.length() > 0) {
                                sb6.setLength(sb6.length() - 1);
                            }
                            String string = sb6.toString();
                            com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, string, string, null);
                            co.a.makeText(cVar.g(), R.string.st, 0).show();
                        }
                    }
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(cVarA.f384999h)) {
                    sb6.append(cVarA.f384999h);
                    String string2 = sb6.toString();
                    com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, string2, string2, null);
                    co.a.makeText(cVar.g(), R.string.st, 0).show();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:362|(3:573|363|364)|(8:571|365|(1:367)|372|(1:374)(1:375)|376|377|(2:384|(1:386))(2:381|(2:383|386)))|(1:407)(3:397|(1:405)(2:402|(1:404))|406)|408|(1:410)(3:411|(1:413)(1:414)|415)|416|(3:418|(3:420|(1:422)(1:423)|424)|425)(1:426)|427|(3:429|(4:431|(3:433|(1:435)(1:436)|437)|438|(5:440|(1:442)|(1:444)|(1:446)|(2:448|(1:452)(1:451))(1:453))(1:454))(1:455)|456)(1:457)|458|(1:460)(1:461)|462|(1:464)(1:465)|466|577|467|468|471|(1:473)|474|(6:476|(1:478)(1:479)|480|(1:482)(1:483)|484|(1:486)(1:487))(1:488)|489|(1:491)(3:492|(2:501|(1:503)(2:504|(1:(1:507))(6:509|(8:583|511|512|569|513|(1:515)(1:516)|517|(4:519|520|579|521)(1:525))(2:533|(1:535)(2:536|(5:575|538|(1:540)|541|(1:543)(1:544))(2:548|(5:581|550|(1:552)|553|(1:555)(1:556))(4:560|(1:562)(1:563)|564|587))))|532|(0)(0)|564|587)))(3:496|(1:499)|500)|508)|526|(0)(0)|564|587) */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0714, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0715, code lost:
    
        r25 = r25;
        r22 = r3;
        com.tencent.mm.sdk.platformtools.m2.n(r7, r0, r1, new java.lang.Object[0]);
        r3 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:374:0x03dd A[Catch: Exception -> 0x042e, TryCatch #2 {Exception -> 0x042e, blocks: (B:365:0x03b5, B:367:0x03b9, B:372:0x03c8, B:374:0x03dd, B:376:0x03e1, B:381:0x03f3, B:384:0x0410), top: B:571:0x03b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0410 A[Catch: Exception -> 0x042e, TRY_LEAVE, TryCatch #2 {Exception -> 0x042e, blocks: (B:365:0x03b5, B:367:0x03b9, B:372:0x03c8, B:374:0x03dd, B:376:0x03e1, B:381:0x03f3, B:384:0x0410), top: B:571:0x03b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x09f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K0(com.tencent.mm.ui.chatting.viewitems.rt r35, com.tencent.mm.storage.i8 r36, java.util.Map r37) {
        /*
            Method dump skipped, instructions count: 2571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.K0(com.tencent.mm.ui.chatting.viewitems.rt, com.tencent.mm.storage.i8, java.util.Map):void");
    }

    public final void L0(zs zsVar) {
        boolean z16;
        com.tencent.mm.storage.i8 item;
        Map mapC;
        TextView textView = zsVar.timeTV;
        if (textView == null) {
            return;
        }
        if (textView.getVisibility() == 0) {
            LinearLayout linearLayout = zsVar.f193225b;
            linearLayout.setPadding(linearLayout.getPaddingLeft(), 0, zsVar.f193225b.getPaddingRight(), zsVar.f193225b.getPaddingBottom());
            return;
        }
        int adapterPosition = zsVar.getAdapterPosition() - 1;
        if (adapterPosition < 0 || (item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f190419s.f315255c.a(hx4.w.class))).getItem(adapterPosition)) == null || (mapC = com.tencent.mm.sdk.platformtools.da.c(item.j(), "msg", null)) == null || mapC.size() <= 0) {
            z16 = false;
        } else {
            z16 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_footer"), 0) == 1;
            if (zsVar.f193227d.f192319a.getVisibility() == 0) {
                String str = (String) mapC.get(".msg.appmsg.template_id");
                if (str == null) {
                    str = "";
                }
                z16 &= !(!((HashMap) ((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) this.f190419s.f315255c.a(hx4.a0.class))).f187721o).containsKey(str) ? false : ((Boolean) r4.get(str)).booleanValue());
            }
        }
        if (z16) {
            LinearLayout linearLayout2 = zsVar.f193225b;
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.hj), zsVar.f193225b.getPaddingRight(), zsVar.f193225b.getPaddingBottom());
        } else {
            LinearLayout linearLayout3 = zsVar.f193225b;
            linearLayout3.setPadding(linearLayout3.getPaddingLeft(), 0, zsVar.f193225b.getPaddingRight(), zsVar.f193225b.getPaddingBottom());
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return false;
        }
        int iC = gtVar.c();
        vn0.c cVarA = vn0.c.a(i8Var.j());
        if ((((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) this.f190419s.f315255c.a(hx4.a0.class))).p0() || ((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) this.f190419s.f315255c.a(hx4.h.class))).j0() || i8Var.E2()) && q1(cVarA.f384992a)) {
            g4Var.c(iC, 102, 0, this.f190419s.q().getString(R.string.b3m), R.raw.icons_filled_copy);
        }
        if (this.f190419s.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    public final int M0() {
        return ((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) this.f190419s.f315255c.a(hx4.p.class))).f187876m ? 1 : 0;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public int N0() {
        return R.layout.ud;
    }

    public final int R0() {
        hx4.a0 a0Var = (hx4.a0) this.f190419s.f315255c.a(hx4.a0.class);
        if (a0Var != null) {
            return ((com.tencent.mm.ui.chatting.component.l6) a0Var).f187722p;
        }
        return 0;
    }

    public final String S0(View view) {
        try {
            view.setDrawingCacheEnabled(true);
            view.buildDrawingCache();
            Bitmap drawingCache = view.getDrawingCache();
            com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
            String str = (vj0.b.i0("WebImageCache").o() + "/") + String.format(Locale.US, "mmexport_%s_%d", "biz_service_complaint_img", Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.x.z0(drawingCache, 100, Bitmap.CompressFormat.JPEG, str, false);
            WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str);
            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
            return webViewJSSDKFileItemD.f172704e;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", e16.getMessage(), null);
            return "";
        }
    }

    public final void T0(Map map, com.tencent.mm.storage.i8 i8Var, rt rtVar, boolean z16, mw0.h hVar, boolean z17) {
        boolean z18 = !hVar.f307367a;
        boolean z19 = hVar.f307368b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "handleAppBrandMsgLogic isTmpBanned: %b, isNewTmpl: %b, templateId: %s, templateTitle: %s, isSwitchOpened: %b", Boolean.valueOf(z18), Boolean.valueOf(z17), this.H, this.N, Boolean.valueOf(z19));
        rtVar.O.setVisibility(8);
        if (z18 || (z17 && !z19)) {
            i1(rtVar, 0, map);
            rtVar.P.setText(this.f190419s.q().getString(z17 ? R.string.hda : R.string.hd4));
        } else {
            i1(rtVar, 8, map);
            rtVar.P.setText(this.f190419s.q().getString(z17 ? R.string.hd_ : R.string.hcd));
        }
        rtVar.O.setTag(R.id.k7s, i8Var);
        if (hVar.f307369c) {
            rtVar.f192340o.setVisibility(0);
        } else {
            rtVar.f192340o.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean U(int i16) {
        return i16 != 13;
    }

    public final void U0(zs zsVar, Map map, com.tencent.mm.storage.i8 i8Var) {
        rt rtVar;
        Integer num;
        String str;
        boolean z16;
        rt rtVar2;
        this.S = false;
        String str2 = (String) map.get(".msg.fromusername");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        boolean zFa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str2);
        boolean z18 = true;
        rw0.c cVar = this.X;
        if (zFa) {
            rt rtVar3 = zsVar.f193227d;
            boolean zW0 = W0(Q0(map));
            if ("notifymessage".equals(i8Var.V0())) {
                this.S = true;
                String str3 = (String) map.get(".msg.fromusername");
                String str4 = str3 == null ? "" : str3;
                com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.template_ext.is_audio_template"), 0);
                cVar.getClass();
                cVar.f350269a = str4;
                cVar.f350270b = 2;
                ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) this.f190419s.f315255c.a(ym.j.class))).b(this.D);
                this.C.alive();
                if (zW0) {
                    h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str4);
                    if (b5VarDa != null) {
                        this.I = b5VarDa.field_appId;
                    } else {
                        ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str4, new rk(this));
                    }
                    rtVar3.O.setVisibility(8);
                    i1(rtVar3, 8, map);
                    rtVar3.P.setText(this.f190419s.q().getString(R.string.hd_));
                    mw0.h hVar = this.G;
                    hVar.f307367a = true;
                    hVar.f307368b = true;
                    WeakReference weakReference = new WeakReference(zsVar);
                    ow0.a aVar = ow0.g.f322721d;
                    aVar.b(this.H, rtVar3.O.hashCode() + "");
                    aVar.a(this.H, rtVar3.O.hashCode() + "", new sk(this, str4, weakReference, map, i8Var));
                    this.M.e(str4, this.H);
                    rtVar2 = rtVar3;
                } else {
                    rtVar2 = rtVar3;
                    this.G.f307368b = false;
                    h21.b5 b5VarDa2 = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str4);
                    if (b5VarDa2 != null) {
                        this.I = b5VarDa2.field_appId;
                        this.G.f307367a = !((b5VarDa2.field_appOpt & 1) > 0);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "try2HandleAppBrandLogic, sync attr username %s", str4);
                        this.G.f307367a = true;
                        ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str4, new uk(this, map, i8Var, rtVar2, zsVar, str4));
                    }
                    T0(map, i8Var, rtVar2, true, this.G, false);
                }
            } else {
                rtVar2 = rtVar3;
            }
            View view = rtVar2.f192337l;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "try2HandleAppBrandLogic", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "try2HandleAppBrandLogic", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rtVar2.f192337l.setTag(R.id.k8v, i8Var);
            tl tlVar = new tl(this, rtVar2);
            this.f190421u = tlVar;
            rtVar2.f192337l.setOnClickListener(tlVar);
            return;
        }
        if (!bu0.z.l(str2)) {
            zsVar.f193227d.O.setVisibility(8);
            i1(zsVar.f193227d, 8, map);
            return;
        }
        this.S = true;
        rt rtVar4 = zsVar.f193227d;
        boolean zEquals = "notifymessage".equals(i8Var.V0());
        mw0.i iVar = this.L;
        if (!zEquals) {
            rtVar = rtVar4;
            num = 0;
            z16 = true;
            str = "MicroMsg.ChattingItemDyeingTemplate";
            z18 = false;
        } else if (W0(this.P)) {
            String str5 = (String) map.get(".msg.fromusername");
            String str6 = str5 == null ? "" : str5;
            cVar.getClass();
            cVar.f350269a = str6;
            cVar.f350270b = 1;
            String str7 = this.H;
            if (str7 == null) {
                str7 = "";
            }
            cVar.f350271c = str7;
            cVar.f350272d = this.P;
            String str8 = this.N;
            if (str8 == null) {
                str8 = "";
            }
            cVar.f350273e = str8;
            rtVar4.O.setVisibility(8);
            i1(rtVar4, 8, map);
            rtVar4.P.setText(this.f190419s.q().getString(R.string.hd_));
            WeakReference weakReference2 = new WeakReference(zsVar);
            ow0.a aVar2 = ow0.g.f322721d;
            aVar2.b(this.H, rtVar4.O.hashCode() + "");
            String str9 = str6;
            rtVar = rtVar4;
            num = 0;
            str = "MicroMsg.ChattingItemDyeingTemplate";
            aVar2.a(this.H, rtVar4.O.hashCode() + "", new fk(this, map, i8Var, weakReference2, str9));
            iVar.e(str9, this.H);
            z18 = true;
            z16 = true;
        } else {
            this.S = false;
            rtVar = rtVar4;
            z16 = false;
            num = 0;
            str = "MicroMsg.ChattingItemDyeingTemplate";
        }
        if (!z18 || !z16) {
            rtVar.O.setVisibility(8);
            i1(rtVar, 8, map);
            if (V0(map)) {
                WeakReference weakReference3 = new WeakReference(rtVar);
                ow0.a aVar3 = ow0.g.f322721d;
                aVar3.b(this.H, rtVar.O.hashCode() + "");
                aVar3.a(this.H, rtVar.O.hashCode() + "", new gk(this, map, weakReference3));
                String str10 = (String) map.get(".msg.fromusername");
                ((ow0.g) iVar).l(str10 != null ? str10 : "", this.H, O0(map));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "business type is unavailable, ignore", null);
            }
        }
        if (z18 && z16) {
            View view2 = rtVar.f192337l;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(num);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "try2HandleBrandSubscribeMsgLogic", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "try2HandleBrandSubscribeMsgLogic", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rtVar.f192337l.setTag(R.id.k8v, i8Var);
            tl tlVar2 = new tl(this, rtVar);
            this.f190421u = tlVar2;
            rtVar.f192337l.setOnClickListener(tlVar2);
        }
    }

    public final boolean V0(Map map) {
        int iO0 = O0(map);
        return iO0 == 5 || iO0 == 4;
    }

    public final boolean W0(int i16) {
        return i16 == 2 || i16 == 3;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return this instanceof nm;
    }

    public final void X0(String str, String str2, int i16, int i17, String str3, AppBrandStatObject appBrandStatObject) {
        vj.o oVarB;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String strTrim = (str == null ? "" : str).trim();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
            oVarB = bu0.z.b(strTrim);
            if (oVarB == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "prepare to launch weapp, but bizInfo is null, username: %s", strTrim);
                c.a(10);
                e65.d dVarS = ((e65.q) e65.u.d()).s(new dk(this)).l(new ck(this, strTrim)).u(new bk(this, strTrim)).s(new ak(this));
                f65.j jVar = f65.d.f226142a;
                e65.q qVar = (e65.q) dVarS;
                qVar.q(jVar, new xj(this));
                qVar.a(jVar, new ek(this, strTrim, str2, i16, i17, str3, appBrandStatObject));
            }
            c.a(0);
        }
        oVarB = null;
        String str4 = oVarB != null ? oVarB.field_appId : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "prepare to launch weapp, from(username:%s, appId:%s), weappUsername:%s", strTrim, str4, str2);
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ba(this.f190419s.g(), str2, null, i16, i17, str3, appBrandStatObject, str4);
        c.a(1);
        c.a(0);
    }

    public final void Y0(ImageView imageView, String str, int i16, int i17) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || imageView == null) {
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = py2.a.b();
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417289j = i16;
        fVar.f417290k = i17;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    public final void Z0(Map map, mw0.h hVar, String str, boolean z16, boolean z17, boolean z18) {
        SubscribeMsgTmpItem subscribeMsgTmpItem = new SubscribeMsgTmpItem(this.H, P0((String) map.get(".msg.appmsg.mmreader.template_detail.new_tmpl_type")), (hVar.f307367a || z16 || z17) ? 1 : 0, hVar.f307368b);
        subscribeMsgTmpItem.f67694t = hVar.f307369c;
        subscribeMsgTmpItem.f67697w = hVar.f307371e;
        subscribeMsgTmpItem.f67688n = hVar.f307368b;
        subscribeMsgTmpItem.f67695u = z16;
        subscribeMsgTmpItem.f67698x = z17;
        this.M.a(str, subscribeMsgTmpItem, new jj(this, z18, z17));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b1(int r26, java.util.Map r27, java.lang.String r28, int r29) {
        /*
            r25 = this;
            java.lang.String r1 = ""
            r0 = 4
            r2 = r26
            if (r2 != r0) goto Lb6
            r2 = 0
            java.lang.String r0 = ".msg.appmsg.mmreader.category.item.general_string"
            r4 = r27
            java.lang.Object r0 = r4.get(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L3c
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Exception -> L3c
            if (r0 != 0) goto L18
            r0 = r1
        L18:
            lf0.g r4 = new lf0.g     // Catch: java.lang.Exception -> L3c
            r4.<init>(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "live_id"
            java.lang.String r0 = r4.optString(r0)     // Catch: java.lang.Exception -> L3c
            long r2 = ah0.v.Y(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "force_push_info"
            java.lang.String r0 = r4.optString(r0)     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L4c
            lf0.g r4 = new lf0.g     // Catch: java.lang.Exception -> L3c
            r4.<init>(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "forcePushId"
            java.lang.String r0 = r4.optString(r0)     // Catch: java.lang.Exception -> L3c
            r1 = r0
            goto L4c
        L3c:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "MicroMsg.ChattingItemDyeingTemplate"
            java.lang.String r5 = "opExtraInfo, liveId, crash: %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r5, r0)
        L4c:
            r13 = r1
            r9 = r2
            java.lang.Class<nz.q> r0 = nz.q.class
            bv4.m r0 = bv4.n0.c(r0)
            nz.q r0 = (nz.q) r0
            java.lang.Class<nz.r> r1 = nz.r.class
            bv4.m r1 = bv4.n0.c(r1)
            nz.r r1 = (nz.r) r1
            mz.m r1 = (mz.m) r1
            r1.getClass()
            java.lang.String r1 = fx1.b.s(r9)
            mz.m r0 = (mz.m) r0
            r0.getClass()
            boolean r0 = ex1.a.f224468k
            java.util.List r2 = ex1.a.f224467j
            if (r0 != 0) goto L78
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.clear()
            goto L85
        L78:
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto L82
            r0 = 1
            goto L86
        L82:
            r2.add(r1)
        L85:
            r0 = 0
        L86:
            if (r0 == 0) goto L89
            return
        L89:
            java.lang.Class<y00.w0> r0 = y00.w0.class
            bv4.m r0 = bv4.n0.c(r0)
            y00.w0 r0 = (y00.w0) r0
            yc2.n4 r7 = yc2.n4.f434175h
            r11 = 0
            java.lang.String r12 = ""
            r1 = 1
            java.lang.Long r14 = java.lang.Long.valueOf(r1)
            java.lang.String r15 = ""
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            java.lang.String r18 = ""
            java.lang.String r19 = ""
            java.lang.String r20 = ""
            r21 = 0
            r23 = 0
            java.lang.String r24 = ""
            r6 = r0
            yc2.p0 r6 = (yc2.p0) r6
            r8 = r28
            r6.Ra(r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r23, r24)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate.b1(int, java.util.Map, java.lang.String, int):void");
    }

    public final void c1(int i16, Map map, String str) {
        d1(i16, map, str, "", "");
    }

    public final void d1(int i16, Map map, String str, String str2, String str3) {
        String str4 = (String) map.get(".msg.appmsg.mmreader.template_header.transaction_id");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str5 = str4 == null ? "" : str4;
        String str6 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_user_name");
        String str7 = str6 == null ? "" : str6;
        String str8 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_feedid");
        String str9 = !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? str2 : str8 != null ? str8 : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            return;
        }
        e1(i16, str5, str7, str9, str, str3);
    }

    public final void e1(int i16, String str, String str2, String str3, String str4, String str5) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22516, Integer.valueOf(i16), str, Integer.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(str2) ? 1 : 0), str2, str3, str4, str5);
    }

    public final void f1(boolean z16, com.tencent.mm.storage.i8 i8Var, Map map, String str) {
        boolean zO0 = ((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) this.f190419s.f315255c.a(hx4.a0.class))).o0();
        int i16 = z16 ? 14 : 13;
        int iM0 = zO0 ? 2 : M0();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str2 = this.H;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(this.P);
        String str3 = this.N;
        Integer numValueOf3 = Integer.valueOf(O0(map));
        Integer numValueOf4 = Integer.valueOf(iM0);
        rw0.c cVar = this.X;
        g0Var.c(11608, str2, str, numValueOf, numValueOf2, str3, numValueOf3, numValueOf4, cVar.f350274f, Integer.valueOf(s1(cVar.f350275g)), cVar.f350276h, "", Integer.valueOf(R0()));
        if (this.f190425x0) {
            ix4.l0.b(this.f190419s, i8Var, map, i16);
        }
        if (W0(this.P) && com.tencent.mm.storage.d3.a4(i8Var.V0())) {
            rw0.e.a(i16, cVar, O0(map), iM0, pz4.o0.f332003b);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        com.tencent.mm.storage.d8 d8Var;
        if (!this.f190425x0 || i8Var == null || (d8Var = i8Var.W1) == null) {
            return null;
        }
        return d8Var;
    }

    public final void g1(int i16, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "reportSubscribeMsgOp opType:%d, mTemplateType:%d, talker:%s", Integer.valueOf(i16), Integer.valueOf(this.P), str);
        if (W0(this.P) && com.tencent.mm.storage.d3.a4(str)) {
            String str3 = pz4.o0.f332003b;
            rw0.e eVar = rw0.e.f350287a;
            rw0.c reportInfo = this.X;
            kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubscribeMsgReporter", "reportSubscribeMsgOpInNotifyMessage opType: %s, username: %s, jumpType: %s, jumpInfo: %s", Integer.valueOf(i16), reportInfo.f350269a, Integer.valueOf(reportInfo.f350275g), reportInfo.f350276h);
            ql3.f fVar = ql3.f.INSTANCE;
            Object[] objArr = new Object[23];
            objArr[0] = reportInfo.f350269a;
            objArr[1] = reportInfo.f350271c;
            objArr[2] = Integer.valueOf(reportInfo.f350272d);
            objArr[3] = reportInfo.f350273e;
            objArr[4] = reportInfo.f350274f;
            objArr[5] = Integer.valueOf(i16);
            objArr[6] = Long.valueOf(System.currentTimeMillis());
            objArr[7] = Integer.valueOf(reportInfo.f350275g);
            objArr[8] = reportInfo.f350276h;
            objArr[9] = Integer.valueOf(reportInfo.f350270b);
            objArr[10] = 0;
            objArr[11] = 0;
            objArr[12] = Integer.valueOf(reportInfo.f350277i);
            objArr[13] = Integer.valueOf(reportInfo.f350278j);
            objArr[14] = Integer.valueOf(reportInfo.f350279k);
            objArr[15] = reportInfo.f350280l;
            objArr[16] = Integer.valueOf(reportInfo.f350281m);
            objArr[17] = reportInfo.f350283o;
            objArr[18] = reportInfo.f350282n;
            objArr[19] = str3;
            objArr[20] = i16 == 17 ? reportInfo.f350284p : null;
            objArr[21] = reportInfo.f350285q;
            objArr[22] = Integer.valueOf(reportInfo.f350286r);
            fVar.c(21811, objArr);
        }
    }

    public final void h1(ImageView imageView) {
        if (imageView != null) {
            imageView.setTag(R.id.k7p, "");
            imageView.setImageBitmap(null);
            imageView.setVisibility(8);
        }
    }

    public final void i1(rt rtVar, int i16, Map map) {
        boolean z16 = this.Z;
        if (!this.S) {
            rtVar.f192339n.setEllipsize(null);
            rtVar.f192341p.setVisibility(8);
            p1(rtVar, i16);
            return;
        }
        rtVar.f192335j.setVisibility(8);
        if (!this.R) {
            rtVar.f192341p.setVisibility(8);
            p1(rtVar, i16);
            return;
        }
        ViewGroup.LayoutParams layoutParams = rtVar.f192339n.getLayoutParams();
        if (i16 != 0) {
            if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.template_ext.is_accept_with_force_push"), 0) == 1) {
                rtVar.f192341p.setVisibility(0);
                rtVar.f192341p.setText(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.o1l));
            } else {
                rtVar.f192341p.setVisibility(i16);
            }
            rtVar.f192339n.setEllipsize(TextUtils.TruncateAt.END);
            if (layoutParams.width != -2) {
                layoutParams.width = -2;
                rtVar.f192339n.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        rtVar.f192341p.setVisibility(i16);
        rtVar.f192341p.setText(R.string.hct);
        rtVar.f192341p.measure(0, 0);
        this.U = (((this.V - (f190408t1.intValue() * 4)) - f190407s1.intValue()) - rtVar.f192341p.getMeasuredWidth()) - (z16 ? f190409u1.intValue() : 0);
        rtVar.f192341p.getMeasuredWidth();
        int i17 = this.T;
        int i18 = this.U;
        if (i17 > i18) {
            if (layoutParams.width != i18) {
                layoutParams.width = i18;
                rtVar.f192339n.setEllipsize(TextUtils.TruncateAt.END);
                rtVar.f192339n.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        rtVar.f192339n.setEllipsize(null);
        int i19 = layoutParams.width;
        int i26 = this.T;
        if (i19 != i26) {
            layoutParams.width = i26;
            rtVar.f192339n.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v18 */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException, UnsupportedEncodingException {
        boolean z16;
        String str2;
        Integer num;
        com.tencent.mm.ui.chatting.manager.i iVar;
        String str3;
        boolean z17;
        Integer num2;
        int i16;
        rw0.c cVar2;
        hx4.a0 a0Var;
        rt rtVar;
        Map map;
        com.tencent.mm.ui.chatting.manager.i iVar2;
        Object[] objArr;
        ?? map2;
        String str4;
        rw0.c cVar3 = this.X;
        cVar3.f350269a = "";
        cVar3.f350270b = 0;
        cVar3.f350271c = "";
        cVar3.f350272d = 0;
        cVar3.f350273e = "";
        cVar3.f350274f = "";
        cVar3.f350275g = 0;
        cVar3.f350276h = "";
        cVar3.f350277i = 0;
        cVar3.f350279k = 0;
        cVar3.f350280l = "";
        cVar3.f350281m = 0;
        cVar3.f350282n = "";
        cVar3.f350283o = "";
        cVar3.f350284p = "";
        cVar3.f350285q = "";
        cVar3.f350286r = 0;
        if (((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) cVar.f315255c.a(hx4.d0.class))).o0()) {
            C0(g0Var, cVar, i8Var, str);
            return;
        }
        this.f190419s = cVar;
        if (f190407s1 == null) {
            f190407s1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.dv));
            f190408t1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.cn));
            f190409u1 = Integer.valueOf(is4.a.f(cVar.g(), R.dimen.d7));
        }
        f190410v1 = cVar.g().getResources().getColor(R.color.jj);
        f190411w1 = cVar.g().getResources().getColor(R.color.jj);
        com.tencent.mm.ui.chatting.manager.i iVar3 = cVar.f315255c;
        this.Z = ((com.tencent.mm.ui.chatting.component.l6) ((hx4.a0) iVar3.a(hx4.a0.class))).o0();
        zs zsVar = (zs) g0Var;
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "filling fail, values is empty", null);
            zsVar.f193225b.setVisibility(8);
            return;
        }
        zsVar.f193225b.setVisibility(0);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.template_op_type"), 0);
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.is_pay_recepit"), 0);
        String str5 = (String) mapC.get(".msg.appmsg.template_id");
        if (str5 == null) {
            str5 = "";
        }
        this.H = str5;
        cVar3.f350271c = str5;
        this.P = Q0(mapC);
        this.K = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.pay_style"), 0);
        String str6 = (String) mapC.get(".msg.appmsg.mmreader.template_header.transaction_id");
        if (str6 == null) {
            str6 = "";
        }
        this.Q = str6;
        cVar3.f350280l = ah0.v.t(i8Var.P0());
        String str7 = (String) mapC.get(".msg.appmsg.template_unique_msgid");
        if (str7 == null) {
            str7 = "";
        }
        cVar3.f350285q = str7;
        cVar3.f350286r = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.template_sub_type"), 0);
        cVar3.f350272d = this.P;
        String str8 = this.H;
        kotlin.jvm.internal.o.g(str8, "<set-?>");
        cVar3.f350271c = str8;
        cVar3.f350281m = iO2;
        this.C.dead();
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) iVar3.a(ym.j.class))).c(this.D);
        hx4.a0 a0Var2 = (hx4.a0) iVar3.a(hx4.a0.class);
        boolean z18 = this.f190425x0;
        if (z18 && (zsVar instanceof xs)) {
            xs xsVar = (xs) zsVar;
            z16 = z18;
            str2 = "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemStackMsgContainerHandler", "bindServiceNotifyHeaderView, id: %d", Long.valueOf(i8Var.getMsgId()));
            xsVar.f193071l.a(cVar, i8Var, mapC);
            xsVar.timeTV.setVisibility(0);
            TextView textView = xsVar.timeTV;
            num = 0;
            iVar = iVar3;
            textView.setText(qp4.m1.f(textView.getContext(), i8Var.getCreateTime(), false));
            xsVar.f193072m.f190620a.setVisibility(0);
        } else {
            z16 = z18;
            str2 = "";
            num = 0;
            iVar = iVar3;
            if (zsVar instanceof xs) {
                xs xsVar2 = (xs) zsVar;
                xsVar2.f193070k.setVisibility(8);
                ys ysVar = xsVar2.f193073n;
                at atVar = xsVar2.f193072m;
                if (a0Var2 != null) {
                    long msgId = i8Var.getMsgId();
                    com.tencent.mm.ui.chatting.component.l6 l6Var = (com.tencent.mm.ui.chatting.component.l6) a0Var2;
                    if (l6Var.n0(msgId)) {
                        long jK0 = l6Var.k0(msgId);
                        if (jK0 < 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "filling content of group, id: %d", Long.valueOf(msgId));
                            xsVar2.f193225b.setVisibility(8);
                            xsVar2.timeTV.setVisibility(8);
                            atVar.f190620a.setVisibility(8);
                            ysVar.f193156a.setVisibility(8);
                            return;
                        }
                        int size = l6Var.l0(jK0) == null ? 0 : l6Var.l0(jK0).size();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "filling end of group, id: %d, head id: %d, group size: %d", Long.valueOf(msgId), Long.valueOf(jK0), Integer.valueOf(size));
                        gt gtVar = new gt(i8Var, str);
                        gtVar.f191146d = zsVar;
                        xsVar2.f193070k.setVisibility(0);
                        TextView textView2 = xsVar2.f193070k;
                        textView2.setText(textView2.getContext().getString(R.string.b66, Integer.valueOf(size)));
                        xsVar2.f193070k.setTag(gtVar);
                        ysVar.f193156a.setTag(gtVar);
                        xsVar2.f193070k.setOnClickListener(new xl(this, xsVar2));
                        ysVar.f193156a.setOnBackgroundCardClickListener(new aj(this, xsVar2));
                        xsVar2.timeTV.setVisibility(0);
                        xsVar2.timeTV.setText(qp4.m1.f(zsVar.timeTV.getContext(), i8Var.getCreateTime(), false));
                        atVar.f190620a.setVisibility(8);
                        A0(xsVar2, mapC, i8Var, zsVar, size, iO);
                        ysVar.f193156a.setVisibility(0);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "normal msg, id: %d", Long.valueOf(msgId));
                }
                atVar.f190620a.setVisibility(0);
                ysVar.f193156a.setVisibility(8);
            }
        }
        rt rtVar2 = zsVar.f193230g;
        zsVar.f193227d = rtVar2;
        dt dtVar = zsVar.f193226c;
        et etVar = zsVar.f193229f;
        rt rtVar3 = zsVar.f193228e;
        if (iO != 0) {
            View view = dtVar.f190836a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (iO3 == 1) {
                View view2 = zsVar.f193227d.f192319a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = rtVar3.f192319a;
                ArrayList arrayList3 = new ArrayList();
                num2 = num;
                arrayList3.add(num2);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                zsVar.f193227d = rtVar3;
                str4 = "MicroMsg.ChattingItemDyeingTemplate";
            } else {
                num2 = num;
                View view4 = zsVar.f193227d.f192319a;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(num2);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = rtVar3.f192319a;
                ArrayList arrayList5 = new ArrayList();
                str4 = "MicroMsg.ChattingItemDyeingTemplate";
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = etVar.f190962a;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            str3 = str4;
            z17 = z16;
            cVar2 = cVar3;
            rtVar = rtVar3;
            a0Var = a0Var2;
            map = mapC;
            i16 = 8;
            G0(zsVar, mapC, i8Var, zsVar, iO);
            View view7 = zsVar.f193227d.f192319a;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(num2);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            str3 = "MicroMsg.ChattingItemDyeingTemplate";
            z17 = z16;
            num2 = num;
            i16 = 8;
            cVar2 = cVar3;
            a0Var = a0Var2;
            rtVar = rtVar3;
            map = mapC;
            View view8 = rtVar2.f192319a;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = rtVar.f192319a;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = etVar.f190962a;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            H0(zsVar, map, i8Var, zsVar);
            View view11 = dtVar.f190836a;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(num2);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L0(zsVar);
        if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold"), 0) == 1) {
            View view12 = zsVar.f193227d.f192319a;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(Integer.valueOf(i16));
            Collections.reverse(arrayList12);
            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view13 = rtVar.f192319a;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(Integer.valueOf(i16));
            Collections.reverse(arrayList13);
            ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view14 = dtVar.f190836a;
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(Integer.valueOf(i16));
            Collections.reverse(arrayList14);
            ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view15 = etVar.f190962a;
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(num2);
            Collections.reverse(arrayList15);
            ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z0(zsVar, map, i8Var, str);
        }
        if (com.tencent.mm.storage.d3.C4(i8Var.V0())) {
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId());
            if (!((i8VarCh.F & 16384) != 0)) {
                String str9 = cm.a(map).f190734b;
                WeGamePluginReportStruct weGamePluginReportStruct = new WeGamePluginReportStruct();
                weGamePluginReportStruct.f60004d = 1L;
                weGamePluginReportStruct.f60005e = 2L;
                weGamePluginReportStruct.f60006f = weGamePluginReportStruct.b("BizContent", str9, true);
                weGamePluginReportStruct.k();
                i8VarCh.t1(i8VarCh.F | 16384);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8VarCh, true);
            }
        }
        long msgId2 = i8Var.getMsgId();
        if (z17 && (zsVar instanceof xs)) {
            iVar2 = iVar;
            hx4.o1 o1Var = (hx4.o1) iVar2.a(hx4.o1.class);
            if (o1Var != null) {
                com.tencent.mm.ui.chatting.component.fh fhVar = (com.tencent.mm.ui.chatting.component.fh) o1Var;
                if (!fhVar.f187381e.contains(Long.valueOf(msgId2))) {
                    fhVar.f187381e.add(Long.valueOf(msgId2));
                    ix4.l0.b(cVar, i8Var, map, 1);
                }
            }
        } else {
            iVar2 = iVar;
        }
        if (a0Var != null) {
            com.tencent.mm.ui.chatting.component.l6 l6Var2 = (com.tencent.mm.ui.chatting.component.l6) a0Var;
            if (!((HashSet) l6Var2.f187723q).contains(Long.valueOf(msgId2))) {
                ((HashSet) l6Var2.f187723q).add(Long.valueOf(msgId2));
                int i17 = l6Var2.f187722p;
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr2 = new Object[12];
                objArr2[0] = this.H;
                String str10 = (String) map.get(".msg.fromusername");
                if (str10 == null) {
                    str10 = str2;
                }
                objArr2[1] = str10;
                objArr2[2] = 111111;
                objArr2[3] = Integer.valueOf(this.P);
                objArr2[4] = this.N;
                objArr2[5] = Integer.valueOf(O0(map));
                objArr2[6] = Integer.valueOf(M0());
                rw0.c cVar4 = cVar2;
                objArr2[7] = cVar4.f350274f;
                objArr2[i16] = Integer.valueOf(s1(cVar4.f350275g));
                objArr2[9] = cVar4.f350276h;
                objArr2[10] = str2;
                objArr2[11] = Integer.valueOf(i17);
                g0Var2.c(11608, objArr2);
            }
        } else {
            int i18 = i16;
            rw0.c cVar5 = cVar2;
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr3 = new Object[12];
            objArr3[0] = this.H;
            String str11 = (String) map.get(".msg.fromusername");
            if (str11 == null) {
                str11 = str2;
            }
            objArr3[1] = str11;
            objArr3[2] = 111111;
            objArr3[3] = Integer.valueOf(this.P);
            objArr3[4] = this.N;
            objArr3[5] = Integer.valueOf(O0(map));
            objArr3[6] = Integer.valueOf(M0());
            objArr3[7] = cVar5.f350274f;
            objArr3[i18] = Integer.valueOf(s1(cVar5.f350275g));
            objArr3[9] = cVar5.f350276h;
            objArr3[10] = str2;
            objArr3[11] = num2;
            g0Var3.c(11608, objArr3);
        }
        com.tencent.mm.ui.chatting.component.j0 j0Var = (com.tencent.mm.ui.chatting.component.j0) ((hx4.h) iVar2.a(hx4.h.class));
        if (j0Var.f187560e.contains(Long.valueOf(i8Var.getMsgId()))) {
            return;
        }
        j0Var.f187560e.add(Long.valueOf(i8Var.getMsgId()));
        if (j0Var.j0()) {
            try {
                cm cmVarA = cm.a(map);
                com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                com.tencent.wechat.mm.brand_service.v vVar = new com.tencent.wechat.mm.brand_service.v();
                vVar.f204037g = com.tencent.wechat.mm.brand_service.u.Expose;
                vVar.f204036f = System.currentTimeMillis();
                String strV0 = i8Var.V0();
                if (strV0 == null) {
                    strV0 = str2;
                }
                vVar.f204035e = strV0;
                vVar.f204034d = aVar.b();
                vVar.f204038h = "102_1";
                vVar.f204039i = "template_message";
                String strValueOf = String.valueOf(i8Var.P0());
                if (strValueOf == null) {
                    strValueOf = str2;
                }
                vVar.f204040m = strValueOf;
                vVar.f204042o = String.valueOf(g0Var.getAdapterPosition() + 1);
                lf0.g gVar = new lf0.g();
                String str12 = cmVarA.f190738f;
                lf0.g gVarH = gVar.h("content", str12 == null ? str2 : str12);
                gVarH.p("send_timestamp", cmVarA.f190735c);
                vVar.f204044q = gVarH.toString();
                wVar.f204076d = vVar;
                aVar.e(wVar);
                objArr = null;
            } catch (lf0.f e16) {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.e(str3, "json error: %s" + e16, null);
            }
        } else {
            objArr = null;
        }
        if (com.tencent.mm.storage.i1.d(i8Var)) {
            oj ojVar = new oj(this, i8Var, map);
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            Object obj = cVar.f315264l;
            if (obj == null) {
                aVar2.getClass();
            } else {
                Object objKa = aVar2.Ka(obj);
                if (objKa != null) {
                    obj = objKa;
                }
                if (zr1.a.m(obj)) {
                    or1.a aVar3 = new or1.a(obj);
                    zq1.f fVar = aVar2.f293567m;
                    fVar.getClass();
                    map2 = new HashMap();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f446995s;
                    Iterator it = concurrentHashMap.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        or1.a aVar4 = (or1.a) it.next();
                        if (aVar3.d(aVar4)) {
                            Map map3 = (Map) concurrentHashMap.get(aVar4);
                            if (map3 != null && map3.size() > 0) {
                                map2.putAll(map3);
                            }
                        }
                    }
                    ojVar.putAll(map2);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("conv_template_msg", "view_exp", ojVar, 12, false);
                }
                com.tencent.mm.sdk.platformtools.m2.e("Amoeba.DataReportService", "[getSessionParams] target is not a page!!!", objArr);
            }
            map2 = objArr;
            ojVar.putAll(map2);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("conv_template_msg", "view_exp", ojVar, 12, false);
        }
    }

    public final void j1(View view, lf0.g gVar) {
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "json data is null", null);
            view.setOnClickListener(null);
            return;
        }
        final String strOptString = gVar.optString("author_finder_username");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$$c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190434d;
                    chattingItemDyeingTemplate.getClass();
                    ArrayList arrayList = new ArrayList();
                    String authorFinderUsername = strOptString;
                    arrayList.add(authorFinderUsername);
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chattingItemDyeingTemplate, array);
                    Intent intent = new Intent();
                    intent.putExtra("key_member_inlet_source", 11);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
                    ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Sf(context, intent, authorFinderUsername, 0, 0);
                    chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
                    ie0.a.h(chattingItemDyeingTemplate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "can't parse params object", null);
            view.setOnClickListener(null);
        }
    }

    public final void k1(View view, lf0.g gVar) {
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "json data is null", null);
            view.setOnClickListener(null);
            return;
        }
        final String strOptString = gVar.optString("aigc_task_id");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190432d;
                    chattingItemDyeingTemplate.getClass();
                    ArrayList arrayList = new ArrayList();
                    String str = strOptString;
                    arrayList.add(str);
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chattingItemDyeingTemplate, array);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "setClickJumpToFinderPublisherEditingPageListener aigcTaskId:" + str, null);
                    Intent intent = new Intent();
                    intent.putExtra("KEY_FINDER_POST_OPEN_AIGC_DRAFT_PREVIEW_ONLY", true);
                    intent.putExtra("KEY_FINDER_POST_ASYNC_AIGC_TASK_ID", str);
                    ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Db(chattingItemDyeingTemplate.f190419s.g(), intent);
                    ie0.a.h(chattingItemDyeingTemplate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "can't parse params object", null);
            view.setOnClickListener(null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void l(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        if (str == null || g0Var.userTV == null) {
            return;
        }
        CharSequence charSequenceO0 = ((com.tencent.mm.ui.chatting.component.g2) ((hx4.n) cVar.f315255c.a(hx4.n.class))).o0(str);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = cVar.g();
        float textSize = g0Var.userTV.getTextSize();
        ((w90.e) xVar).getClass();
        T(g0Var, com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, charSequenceO0, textSize));
    }

    public final void l1(View view, final lf0.g gVar) {
        final Bundle bundle = new Bundle();
        bundle.putString("appId", gVar.optString("appid"));
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH));
        bundle.putString("query", gVar.optString("query"));
        bundle.putString("minVersion", gVar.optString(ConstantsKinda.INTENT_LITEAPP_MIN_VERSION));
        bundle.putBoolean("isHalfScreen", gVar.optInt("open_type") == 2);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, gVar.optBoolean("is_transparent"));
        bundle.putBoolean("forbidRightGesture", gVar.optBoolean("is_forbid_rightgesture"));
        bundle.putDouble("heightPercent", gVar.optDouble(ConstantsKinda.INTENT_LITEAPP_HEIGHT_PERCENT));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Bundle bundle2 = bundle;
                ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190429d;
                chattingItemDyeingTemplate.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(bundle2);
                lf0.g gVar2 = gVar;
                arrayList.add(gVar2);
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chattingItemDyeingTemplate, array);
                chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(chattingItemDyeingTemplate.f190419s.g(), bundle2, true, false, new tj(chattingItemDyeingTemplate, gVar2));
                ie0.a.h(chattingItemDyeingTemplate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final void m1(View view, com.tencent.mm.storage.i8 i8Var, Map map, String str, int i16, String str2, int i17) {
        if (i8Var == null) {
            return;
        }
        if ("notifymessage".equals(i8Var.V0()) || i16 == 10) {
            gt gtVar = (gt) view.getTag();
            gtVar.H = i16;
            gtVar.I = str2;
            Bundle bundle = new Bundle();
            bundle.putInt("click_area_type", i17);
            bundle.putInt("is_top_msg", com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.is_top_msg"), 0));
            String str3 = (String) map.get(".msg.appmsg.mmreader.template_detail.top_msg_content");
            if (str3 == null) {
                str3 = "";
            }
            bundle.putString("top_msg_content", str3);
            gtVar.f191143J = bundle;
            String str4 = (String) map.get(".msg.appmsg.mmreader.template_header.transaction_id");
            if (str4 == null) {
                str4 = "";
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                String str5 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_user_name");
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_feedid");
                String str7 = str6 != null ? str6 : "";
                gtVar.K = str4;
                gtVar.L = str5;
                gtVar.M = str7;
                rw0.c cVar = this.X;
                cVar.getClass();
                cVar.f350282n = str7;
                if (com.tencent.mm.sdk.platformtools.x8.K0(cVar.f350269a)) {
                    cVar.getClass();
                    cVar.f350269a = str5;
                }
            }
            view.setTag(gtVar);
            view.setOnClickListener(this.f190428z);
        }
    }

    public final void n1(rt rtVar, Map map) {
        String str;
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail_op_type"), -1);
        final String str2 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail.weapp_username");
        str = "";
        if (iO == 7) {
            try {
                String str3 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail_general_string");
                if (str3 != null) {
                    str = str3;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    return;
                }
                l1(rtVar.V, new lf0.g(str));
                return;
            } catch (lf0.f e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemDyeingTemplate", e16, "pay_recepit_detail_general_string json parse failed", new Object[0]);
                return;
            }
        }
        if (iO != 1 || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            String str4 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail_url");
            str = str4 != null ? str4 : "";
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            rtVar.V.setOnClickListener(new uj(this, str));
            return;
        }
        String str5 = (String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail.weapp_path");
        if (str5 == null) {
            str5 = "";
        }
        final int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail.weapp_version"), 0);
        final int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.pay_recepit_detail.weapp_state"), 0);
        String str6 = (String) map.get(".msg.appmsg.template_id");
        vt vtVar = new vt(str2, str5, iO3, iO2, str6 == null ? "" : str6, this.f190419s);
        ViewGroup viewGroup = rtVar.V;
        final String str7 = str5;
        di5.p pVar = new di5.p() { // from class: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$$d
            @Override // di5.p
            public final Object invoke(Object obj, Object obj2) {
                this.f190436d.X0((String) obj, str2, iO3, iO2, str7, (AppBrandStatObject) obj2);
                return null;
            }
        };
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new bt(vtVar, pVar));
        }
    }

    public final void o0(com.tencent.mm.ui.widget.dialog.i1 i1Var, tw4.g4 g4Var, String str, boolean z16, boolean z17, boolean z18) {
        MenuItem menuItemF;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "addAppBrandSubscribeOperateMenu title: %s", this.N);
        if (!z16 || (z18 && !z17)) {
            menuItemF = g4Var.f(1, z18 ? String.format(this.f190419s.q().getString(R.string.hd7), this.N) : this.f190419s.q().getString(R.string.hd8));
        } else {
            menuItemF = g4Var.d(0, this.f190419s.q().getColor(R.color.a31), z18 ? String.format(this.f190419s.q().getString(R.string.hcg), this.N) : this.f190419s.q().getString(R.string.hci));
        }
        if (menuItemF instanceof tw4.h4) {
            ((tw4.h4) menuItemF).H = new hk(this);
        }
        View viewInflate = com.tencent.mm.ui.ad.b(this.f190419s.g()).inflate(R.layout.y4, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nrc);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.nrb);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str);
        String str2 = b5VarDa == null ? null : b5VarDa.field_nickname;
        String str3 = b5VarDa != null ? b5VarDa.field_brandIconURL : null;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = this.f190419s.g();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, str2, textSize));
        wu0.f fVar = new wu0.f();
        fVar.f417300u = 0.0f;
        fVar.f417299t = false;
        fVar.f417294o = R.drawable.bgo;
        vu0.a.b().h(str3, imageView, fVar.a());
        i1Var.r(viewInflate, false);
    }

    public final void o1(View view, lf0.g gVar) {
        lf0.g gVar2 = null;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "jump to search, json data is null", null);
            view.setOnClickListener(null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(gVar.optString("query"))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "can't parse query params object", null);
            view.setOnClickListener(null);
            return;
        }
        int iOptInt = gVar.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 162);
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        String strK = es2.n.k(iOptInt);
        final mh4.d2 d2Var = new mh4.d2();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        d2Var.f305075a = context;
        d2Var.f305089o = is4.a.d(context, R.color.aaw);
        d2Var.f305076b = iOptInt;
        d2Var.f305077c = gVar.optInt("biz_type");
        d2Var.f305078d = gVar.optString("query");
        d2Var.f305091q = gVar.optString("nav_bar_title");
        d2Var.f305079e = strK;
        d2Var.f305080f = gVar.optBoolean("is_home_page");
        d2Var.f305083i = gVar.optBoolean("hide_search_bar");
        try {
            String strOptString = gVar.optString("ext_params");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                gVar2 = new lf0.g(strOptString);
            }
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemDyeingTemplate", e16, "ext_params json parse failed", new Object[0]);
        }
        if (gVar2 != null) {
            Iterator itKeys = gVar2.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    d2Var.f305081g.put(str, gVar2.optString(str));
                }
            }
        }
        d2Var.f305081g.put("thirdExtParam", gVar.optString("third_ext_param"));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate$$e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190441d;
                chattingItemDyeingTemplate.getClass();
                ArrayList arrayList = new ArrayList();
                mh4.d2 d2Var2 = d2Var;
                arrayList.add(d2Var2);
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chattingItemDyeingTemplate, array);
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var2);
                chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
                ie0.a.h(chattingItemDyeingTemplate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final void p0(int i16, String str, String str2) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13796, Integer.valueOf(i16), str, str2, 0, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
    }

    public final void p1(rt rtVar, int i16) {
        rtVar.f192335j.setVisibility(i16);
        if (i16 == 0) {
            rtVar.f192335j.setText(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.hct));
        } else if (!this.G.f307372f) {
            rtVar.f192335j.setText("");
        } else {
            rtVar.f192335j.setVisibility(0);
            rtVar.f192335j.setText(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.o1l));
        }
    }

    public final boolean q0(Map map, int i16) {
        StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.template_detail.opitems.opitem");
        sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
        sb6.append(".device_list.device");
        String string = sb6.toString();
        int i17 = 0;
        do {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(i17 == 0 ? "" : Integer.valueOf(i17));
            String string2 = sb7.toString();
            if (!map.containsKey(string2)) {
                return false;
            }
            if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(string2 + ".device_type"), 0) == 2) {
                int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(string2 + ".device_op_type"), 0);
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string2);
                sb8.append(".device_client_version");
                return iO == 1 && tq4.lf.f366626g >= com.tencent.mm.sdk.platformtools.x8.O((String) map.get(sb8.toString()), 0);
            }
            i17++;
        } while (i17 <= 10);
        return false;
    }

    public final boolean q1(int i16) {
        return i16 == 0 || i16 == 1 || i16 == 3 || i16 == 13;
    }

    public final void r0(gt gtVar, int i16, String str) {
        com.tencent.mm.storage.i8 i8Var;
        if (gtVar == null || i16 != 1 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        String str2 = gtVar.f191144b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "checkDeletePayTopMsg\uff0cusername\uff1a%s", str2);
        if (!"gh_f0a92aa7146c".equals(str2) || (i8Var = gtVar.f180291a) == null) {
            return;
        }
        String strV0 = i8Var.V0();
        String string = Long.toString(i8Var.P0());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "checkDeletePayTopMsg\uff0cusername\uff1a%s\uff0csvrId: %s", strV0, string);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strV0) || com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return;
        }
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
        strV0.getClass();
        if (!strV0.equals("gh_f0a92aa7146c")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "unknown msgUsername", null);
            return;
        }
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC;
        rg0.j1.i();
        String str3 = (String) rg0.j1.u().d().m(y2Var2, "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return;
        }
        gt6 gt6Var = new gt6();
        try {
            gt6Var.parseFrom(str3.getBytes(StandardCharsets.ISO_8859_1));
            LinkedList linkedList = gt6Var.f400294e;
            if (linkedList == null || linkedList.size() <= 0) {
                return;
            }
            Iterator it = gt6Var.f400294e.iterator();
            while (it.hasNext()) {
                ft6 ft6Var = (ft6) it.next();
                if (ft6Var.f399372d.equals(string)) {
                    ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).ga(strV0, ft6Var);
                    return;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "parse cacheString exp\uff1a%s", e16.getLocalizedMessage());
        }
    }

    public final boolean r1(int i16) {
        return i16 == 3 || i16 == 4 || i16 == 5 || i16 == 10 || i16 == 12;
    }

    public final View s0(String str) {
        View viewInflate = com.tencent.mm.ui.ad.b(this.f190419s.g()).inflate(R.layout.y4, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nrc);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        CharSequence charSequenceO0 = ((com.tencent.mm.ui.chatting.component.g2) ((hx4.n) this.f190419s.f315255c.a(hx4.n.class))).o0(str);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = this.f190419s.g();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, charSequenceO0, textSize));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma((ImageView) viewInflate.findViewById(R.id.nrb), str, 0.1f);
        return viewInflate;
    }

    public final int s1(int i16) {
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                return 0;
            }
        }
        return i17;
    }

    public final void t0(rt rtVar, String str, String str2, Map map, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        TextView textView = rtVar.f192334i;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = this.f190419s.g();
        float textSize = rtVar.f192334i.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, str2, textSize));
        vu0.a aVarB = vu0.a.b();
        ImageView imageView = rtVar.f192331g;
        wu0.g gVar = this.F;
        aVarB.h(str, imageView, gVar);
        rtVar.f192331g.setTag(null);
        rtVar.f192331g.setOnClickListener(null);
        rtVar.f192329f.setTag(null);
        rtVar.f192329f.setOnClickListener(null);
        View view = rtVar.f192329f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = rtVar.f192325d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_header.header_jump_type"), -1);
        View.OnClickListener onClickListener = this.E;
        if (iO == -1 || iO == 0) {
            String str3 = (String) map.get(".msg.appmsg.mmreader.template_header.weapp_username");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) map.get(".msg.appmsg.mmreader.template_header.header_jump_url");
            if (str4 == null) {
                str4 = "";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3) && com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                rtVar.f192329f.setTag(null);
                rtVar.f192329f.setOnClickListener(null);
            } else {
                String str5 = (String) map.get(".msg.fromusername");
                if (str5 == null) {
                    str5 = "";
                }
                rtVar.f192329f.setTag(new gt(i8Var, str5));
                rtVar.f192329f.setOnClickListener(onClickListener);
            }
        } else if (iO == 1 || iO == 2) {
            String str6 = (String) map.get(".msg.fromusername");
            if (str6 == null) {
                str6 = "";
            }
            rtVar.f192329f.setTag(new gt(i8Var, str6));
            rtVar.f192329f.setOnClickListener(onClickListener);
        } else if (iO == 3) {
            String str7 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_user_name");
            if (str7 == null) {
                str7 = "";
            }
            rtVar.f192329f.setTag(new gt(i8Var, str7));
            rtVar.f192329f.setOnClickListener(new wj(this, str7, map));
        } else {
            rtVar.f192329f.setTag(null);
            rtVar.f192329f.setOnClickListener(null);
        }
        String str8 = (String) map.get(".msg.appmsg.mmreader.template_header.shortcut_icon_url");
        String str9 = str8 != null ? str8 : "";
        if (!z16 || com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
            View view3 = (View) rtVar.f192336k.getParent();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = (View) rtVar.f192336k.getParent();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingAvatarAndName", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vu0.a.b().h(str9, rtVar.f192336k, gVar);
    }

    public void u0(ImageView imageView, nx4.c cVar, String str, com.tencent.mm.storage.i8 i8Var, String str2, Map map) {
        if (imageView == null) {
            return;
        }
        if (nt0.b2.B(str)) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str)) {
            vu0.a.b().h(str2, imageView, this.F);
            imageView.setTag(new gt(i8Var, str));
            imageView.setOnClickListener(this.f190423w);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
            gt gtVar = new gt(str, cVar.B() ? cVar.v() : null);
            if (((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) cVar.f315255c.a(hx4.h.class))).j0()) {
                gtVar.f180291a = i8Var;
            }
            imageView.setTag(gtVar);
            if (com.tencent.mm.sdk.platformtools.x8.y((String) map.get(".msg.appmsg.mmreader.template_detail.template_ext.block"), false)) {
                imageView.setOnClickListener(null);
            } else {
                imageView.setOnClickListener(new pj(this, cVar, str, i8Var, map));
            }
        }
        if (this.f190466i == null) {
            this.f190466i = new com.tencent.mm.ui.chatting.p5(cVar);
        }
        imageView.setOnLongClickListener(this.f190466i);
    }

    public final void v0(rt rtVar, com.tencent.mm.storage.i8 i8Var, Map map) throws Resources.NotFoundException {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Integer num;
        Object obj3;
        Integer num2;
        String str3;
        Object obj4;
        int i16;
        int i17;
        String str4;
        String str5;
        int i18;
        Object obj5;
        String str6;
        Integer num3;
        Integer num4;
        int i19;
        String str7;
        String str8;
        String str9;
        String str10;
        if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.show_type"), 0) != 0) {
            View view = rtVar.L;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rtVar.A.setVisibility(8);
            View view2 = rtVar.C;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rtVar.B.setVisibility(0);
            View view3 = rtVar.f192351z;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K0(rtVar, i8Var, map);
            return;
        }
        rtVar.B.setVisibility(8);
        String str11 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.word");
        String str12 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.icon");
        boolean zQ0 = q0(map, 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str11) || zQ0) {
            str = "OP_ITEM_TYPE_SEARCH json parse failed";
            str2 = str12;
            obj = ".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_username";
            obj2 = ".msg.fromusername";
            num = 0;
            obj3 = ".msg.appmsg.mmreader.template_detail.opitems.opitem.op_type";
            num2 = 8;
            str3 = "OP_ITEM_TYPE_LITE_APP json parse failed";
            obj4 = ".msg.appmsg.template_id";
            i16 = 7;
            i17 = 8;
            str4 = "MicroMsg.ChattingItemDyeingTemplate";
            str5 = "OP_ITEM_TYPE_FINDER_MEMBER json parse failed";
            rtVar.D.setVisibility(8);
        } else {
            rtVar.G.setTextColor(com.tencent.mm.ui.oj.d(a1(map, ".msg.appmsg.mmreader.template_detail.opitems.opitem.color", this.f190419s.g().getResources().getColor(R.color.a0c))));
            rtVar.G.setText(str11);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str12)) {
                rtVar.I.setVisibility(8);
                rtVar.G.setPadding(0, 0, 0, 0);
            } else {
                rtVar.I.setVisibility(0);
                Y0(rtVar.I, str12, 42, 42);
                rtVar.G.setPadding(0, 0, is4.a.b(this.f190419s.g(), 16), 0);
            }
            String str13 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.url");
            String str14 = (String) map.get(".msg.fromusername");
            String str15 = str14 == null ? "" : str14;
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.op_type"), 0);
            String str16 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_username");
            gt gtVar = new gt(i8Var, str15, str13);
            String str17 = str15;
            rtVar.D.setTag(gtVar);
            rtVar.L.setTag(gtVar);
            if (r1(iO)) {
                String str18 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.general_string");
                if (str18 == null) {
                    str18 = "";
                }
                str10 = "MicroMsg.ChattingItemDyeingTemplate";
                str7 = "OP_ITEM_TYPE_FINDER_MEMBER json parse failed";
                str8 = "OP_ITEM_TYPE_SEARCH json parse failed";
                str2 = str12;
                obj = ".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_username";
                obj3 = ".msg.appmsg.mmreader.template_detail.opitems.opitem.op_type";
                num2 = 8;
                str9 = "OP_ITEM_TYPE_LITE_APP json parse failed";
                m1(rtVar.D, i8Var, map, str17, iO, str18, 2);
                obj2 = ".msg.fromusername";
                num = 0;
                i17 = 8;
                obj4 = ".msg.appmsg.template_id";
            } else {
                str7 = "OP_ITEM_TYPE_FINDER_MEMBER json parse failed";
                str8 = "OP_ITEM_TYPE_SEARCH json parse failed";
                str2 = str12;
                obj = ".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_username";
                obj3 = ".msg.appmsg.mmreader.template_detail.opitems.opitem.op_type";
                num2 = 8;
                str9 = "OP_ITEM_TYPE_LITE_APP json parse failed";
                str10 = "MicroMsg.ChattingItemDyeingTemplate";
                if (iO != 1 || TextUtils.isEmpty(str16)) {
                    obj2 = ".msg.fromusername";
                    num = 0;
                    i17 = 8;
                    obj4 = ".msg.appmsg.template_id";
                    i16 = 7;
                    if (iO == 7) {
                        try {
                            String str19 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.general_string");
                            if (str19 == null) {
                                str19 = "";
                            }
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str19)) {
                                l1(rtVar.D, new lf0.g(str19));
                            }
                            str4 = str10;
                            str3 = str9;
                        } catch (lf0.f e16) {
                            str4 = str10;
                            str3 = str9;
                            com.tencent.mm.sdk.platformtools.m2.n(str4, e16, str3, new Object[0]);
                        }
                    } else {
                        str4 = str10;
                        str3 = str9;
                        if (iO == 8) {
                            rtVar.D.setOnClickListener(new ChattingItemDyeingTemplate$$f(this));
                        } else {
                            if (iO == 9) {
                                try {
                                    String str20 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.general_string");
                                    if (str20 == null) {
                                        str20 = "";
                                    }
                                    if (com.tencent.mm.sdk.platformtools.x8.K0(str20)) {
                                        j1(rtVar.D, null);
                                    } else {
                                        j1(rtVar.D, new lf0.g(str20));
                                    }
                                } catch (lf0.f e17) {
                                    str5 = str7;
                                    com.tencent.mm.sdk.platformtools.m2.n(str4, e17, str5, new Object[0]);
                                    j1(rtVar.D, null);
                                }
                            } else {
                                str5 = str7;
                                if (iO == 13) {
                                    try {
                                        String str21 = (String) map.get(".msg.appmsg.mmreader.category.item.general_string");
                                        if (str21 == null) {
                                            str21 = "";
                                        }
                                        if (com.tencent.mm.sdk.platformtools.x8.K0(str21)) {
                                            k1(rtVar.D, null);
                                        } else {
                                            k1(rtVar.D, new lf0.g(str21));
                                        }
                                    } catch (lf0.f e18) {
                                        com.tencent.mm.sdk.platformtools.m2.n(str4, e18, "OP_ITEM_TYPE_FINDER_PUBLISHER_EDITING_PAGE json parse failed", new Object[0]);
                                        k1(rtVar.D, null);
                                    }
                                } else {
                                    if (iO == 11) {
                                        try {
                                            String str22 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.general_string");
                                            if (str22 == null) {
                                                str22 = "";
                                            }
                                            if (com.tencent.mm.sdk.platformtools.x8.K0(str22)) {
                                                o1(rtVar.D, null);
                                            } else {
                                                o1(rtVar.D, new lf0.g(str22));
                                            }
                                        } catch (lf0.f e19) {
                                            com.tencent.mm.sdk.platformtools.m2.n(str4, e19, str8, new Object[0]);
                                            o1(rtVar.D, null);
                                            str = str8;
                                        }
                                    } else {
                                        str = str8;
                                        rtVar.D.setOnClickListener(new yk(this, str13, str17, map, i8Var));
                                        rtVar.L.setOnClickListener(null);
                                    }
                                    rtVar.D.setVisibility(0);
                                }
                            }
                            str = str8;
                            rtVar.D.setVisibility(0);
                        }
                    }
                    str5 = str7;
                    str = str8;
                    rtVar.D.setVisibility(0);
                } else {
                    String str23 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_path");
                    int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_version"), 0);
                    int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem.weapp_state"), 0);
                    String str24 = (String) map.get(".msg.appmsg.template_id");
                    if (str24 == null) {
                        str24 = "";
                    }
                    obj4 = ".msg.appmsg.template_id";
                    obj2 = ".msg.fromusername";
                    i17 = 8;
                    num = 0;
                    xk xkVar = new xk(this, str16, str24, iO3, iO2, str23, str17, map, i8Var);
                    rtVar.D.setOnClickListener(xkVar);
                    rtVar.L.setOnClickListener(xkVar);
                }
            }
            i16 = 7;
            str4 = str10;
            str3 = str9;
            str5 = str7;
            str = str8;
            rtVar.D.setVisibility(0);
        }
        String str25 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.word");
        String str26 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.icon");
        boolean zQ02 = q0(map, 1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str25) || zQ02) {
            i18 = i17;
            obj5 = obj2;
            str6 = null;
            rtVar.E.setVisibility(i18);
        } else {
            rtVar.H.setTextColor(com.tencent.mm.ui.oj.d(a1(map, ".msg.appmsg.mmreader.template_detail.opitems.opitem1.color", this.f190419s.g().getResources().getColor(R.color.a0c))));
            rtVar.H.setText(str25);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str26)) {
                rtVar.f192318J.setVisibility(i17);
                rtVar.H.setPadding(0, 0, 0, 0);
            } else {
                rtVar.f192318J.setVisibility(0);
                Y0(rtVar.f192318J, str26, 42, 42);
                rtVar.H.setPadding(0, 0, is4.a.b(this.f190419s.g(), 16), 0);
            }
            String str27 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.url");
            Object obj6 = obj2;
            String str28 = (String) map.get(obj6);
            if (str28 == null) {
                str28 = "";
            }
            int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.op_type"), 0);
            String str29 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.weapp_username");
            rtVar.E.setTag(new gt(i8Var, str28, str27));
            if (r1(iO4)) {
                String str30 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.general_string");
                m1(rtVar.E, i8Var, map, str28, iO4, str30 == null ? "" : str30, 2);
                obj5 = obj6;
            } else if (iO4 != 1 || TextUtils.isEmpty(str29)) {
                obj5 = obj6;
                if (iO4 == i16) {
                    try {
                        String str31 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.general_string");
                        if (str31 == null) {
                            str31 = "";
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str31)) {
                            l1(rtVar.E, new lf0.g(str31));
                        }
                    } catch (lf0.f e26) {
                        com.tencent.mm.sdk.platformtools.m2.n(str4, e26, str3, new Object[0]);
                    }
                } else {
                    i18 = 8;
                    if (iO4 == 8) {
                        rtVar.E.setOnClickListener(new ChattingItemDyeingTemplate$$f(this));
                    } else if (iO4 == 9) {
                        try {
                            String str32 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.general_string");
                            if (str32 == null) {
                                str32 = "";
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str32)) {
                                j1(rtVar.E, null);
                            } else {
                                j1(rtVar.E, new lf0.g(str32));
                            }
                        } catch (lf0.f e27) {
                            com.tencent.mm.sdk.platformtools.m2.n(str4, e27, str5, new Object[0]);
                            j1(rtVar.E, null);
                            str6 = null;
                        }
                    } else {
                        if (iO4 == 11) {
                            try {
                                String str33 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.general_string");
                                if (str33 == null) {
                                    str33 = "";
                                }
                                if (com.tencent.mm.sdk.platformtools.x8.K0(str33)) {
                                    o1(rtVar.E, null);
                                } else {
                                    o1(rtVar.E, new lf0.g(str33));
                                }
                            } catch (lf0.f e28) {
                                com.tencent.mm.sdk.platformtools.m2.n(str4, e28, str, new Object[0]);
                                str6 = null;
                                o1(rtVar.E, null);
                            }
                        } else {
                            str6 = null;
                            rtVar.E.setOnClickListener(new bl(this, str27, str28, map, i8Var));
                        }
                        rtVar.E.setVisibility(0);
                    }
                    str6 = null;
                    rtVar.E.setVisibility(0);
                }
            } else {
                String str34 = (String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.weapp_path");
                int iO5 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.weapp_version"), 0);
                int iO6 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.opitems.opitem1.weapp_state"), 0);
                String str35 = (String) map.get(obj4);
                obj5 = obj6;
                rtVar.E.setOnClickListener(new zk(this, str29, str35 == null ? "" : str35, iO6, iO5, str34, str28, map, i8Var));
            }
            i18 = 8;
            str6 = null;
            rtVar.E.setVisibility(0);
        }
        rtVar.K.setVisibility(i18);
        if (rtVar.D.getVisibility() == i18 && rtVar.E.getVisibility() == i18) {
            rtVar.A.setVisibility(i18);
            View view4 = rtVar.f192351z;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            num3 = num2;
            arrayList4.add(num3);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = rtVar.C;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(num3);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            num4 = num;
        } else {
            num3 = num2;
            View view6 = rtVar.C;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            num4 = num;
            arrayList6.add(num4);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int dimensionPixelOffset = this.f190419s.q().getDimensionPixelOffset(R.dimen.hf);
            if (rtVar.D.getVisibility() == 0 && rtVar.E.getVisibility() == 0) {
                rtVar.D.setGravity(17);
                rtVar.E.setGravity(17);
                i19 = 0;
                rtVar.D.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                rtVar.E.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            } else if (rtVar.D.getVisibility() != 0) {
                i19 = 0;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str26)) {
                    rtVar.E.setGravity(19);
                    rtVar.E.setPadding(this.f190419s.q().getDimensionPixelOffset(R.dimen.hf), 0, 0, 0);
                    rtVar.K.setVisibility(0);
                } else {
                    rtVar.E.setGravity(17);
                    rtVar.E.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                }
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                rtVar.D.setGravity(19);
                i19 = 0;
                rtVar.D.setPadding(dimensionPixelOffset, 0, 0, 0);
                rtVar.K.setVisibility(0);
            } else {
                i19 = 0;
                rtVar.D.setGravity(17);
                rtVar.D.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            }
            rtVar.A.setVisibility(i19);
            View view7 = rtVar.f192351z;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(num4);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (rtVar.D.getVisibility() == 0 && rtVar.E.getVisibility() == 0) {
            View view8 = rtVar.F;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(num4);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view9 = rtVar.F;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(num3);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String str36 = (String) map.get(obj5);
        String str37 = str36 != null ? str36 : "";
        int iO7 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(obj3), 0);
        String str38 = (String) map.get(obj);
        if (com.tencent.mm.storage.d3.z3(str37) || rtVar.D.getVisibility() == i18 || rtVar.E.getVisibility() != i18 || iO7 != 1 || !com.tencent.mm.storage.d3.z3(str38)) {
            View view10 = rtVar.L;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(num3);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str38);
        if (b5VarDa != null) {
            str6 = b5VarDa.field_brandIconURL;
        }
        String str39 = b5VarDa == null ? str38 : b5VarDa.field_nickname;
        vu0.a.b().h(str6, rtVar.M, this.F);
        rtVar.N.setText(str39);
        if (b5VarDa == null) {
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str38, new dl(this, rtVar, str38));
        }
        View view11 = rtVar.L;
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(num4);
        Collections.reverse(arrayList11);
        ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingButtons", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Lcom/tencent/mm/storage/MsgInfo;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rtVar.A.setVisibility(i18);
    }

    public final void w0(rt rtVar, Map map, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_header.show_finder_feed_entry"), 0) == 1) {
            String str = (String) map.get(".msg.appmsg.mmreader.template_header.finder_feed_thumnail");
            if (str == null) {
                str = "";
            }
            int iB = com.tencent.mm.ui.oj.h(this.f190419s.g()).x - is4.a.b(this.f190419s.g(), 64);
            int i17 = (int) (iB / 1.7525f);
            ViewGroup.LayoutParams layoutParams = rtVar.f192321b.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iB;
                layoutParams.height = i17;
                rtVar.f192321b.setLayoutParams(layoutParams);
            }
            Y0(rtVar.f192321b, str, iB, i17);
            rtVar.f192321b.setVisibility(0);
            rtVar.f192321b.setOnClickListener(new wk(this, map));
            if (eo.h.c(23)) {
                rtVar.f192321b.setForeground(this.f190419s.g().getDrawable(R.drawable.rh));
            }
            rtVar.f192323c.setVisibility(0);
        } else {
            rtVar.f192321b.setImageBitmap(null);
            rtVar.f192323c.setVisibility(8);
        }
        String str2 = (String) map.get(".msg.appmsg.mmreader.template_header.first_data");
        rtVar.f192342q.setText(str2 != null ? str2 : "");
    }

    public final void x0(rt rtVar, Map map) {
        String str;
        String strK2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[fillingCustomView]", null);
        rtVar.f192350y.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) rtVar.f192350y.getParent();
        View viewFindViewById = viewGroup.findViewById(R.id.cpm);
        if (viewFindViewById == null) {
            viewFindViewById = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cdy, (ViewGroup) null);
            ws wsVar = new ws();
            wsVar.f193005d = (ImageView) viewFindViewById.findViewById(R.id.a9m);
            wsVar.f193004c = (TextView) viewFindViewById.findViewById(R.id.kbf);
            wsVar.f193003b = (TextView) viewFindViewById.findViewById(R.id.o7i);
            wsVar.f193002a = (TextView) viewFindViewById.findViewById(R.id.obc);
            viewFindViewById.setTag(wsVar);
            viewGroup.addView(viewFindViewById);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingCustomView", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingCustomView", "(Lcom/tencent/mm/ui/chatting/viewitems/NewTemplateHolder;Ljava/util/Map;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ws wsVar2 = (ws) viewFindViewById.getTag();
        String str2 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_content");
        String str3 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_username");
        String string = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_nickname");
        String str4 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_time");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.category.item.schedule_remindsubtype"), -1);
        TextView textView = wsVar2.f193002a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = wsVar2.f193002a.getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
        TextView textView2 = wsVar2.f193004c;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = wsVar2.f193002a.getContext();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            str = "";
        } else {
            if (com.tencent.mm.storage.d3.E4(str3)) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str3, true);
                if (d3VarN != null) {
                    strK2 = com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0()) ? d3VarN.S0() : d3VarN.F0();
                }
            } else {
                com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str3, true);
                strK2 = d3VarN2.l2() == null ? d3VarN2.k2() : d3VarN2.l2();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strK2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[getDisplayName] username:%s nickname:%s", str3, string);
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b5v);
                }
                str = string;
            } else {
                str = strK2;
            }
        }
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        wsVar2.f193003b.setText(str4);
        if (iO == 2) {
            wsVar2.f193005d.setImageDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.bv3));
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(wsVar2.f193005d, str3);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return this.K == 0;
    }

    public final void y0(zs zsVar, Map map, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.E2()) {
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
            int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 5);
            ((ViewGroup) zsVar.f193225b.getParent()).setPadding(0, 0, 0, 0);
            zsVar.f193225b.setPadding(0, 0, 0, 0);
            ((ViewGroup) zsVar.f193227d.f192319a.getParent()).setPadding(0, 0, 0, 0);
            ((ViewGroup) zsVar.f193227d.U.getParent()).setPadding(iB, iB, iB, iB);
            zsVar.f193227d.f192319a.setBackground(is4.a.i(com.tencent.mm.sdk.platformtools.a3.f181960a, R.drawable.lu));
            zsVar.f193227d.f192319a.setForeground(is4.a.i(com.tencent.mm.sdk.platformtools.a3.f181960a, R.drawable.lu));
            zsVar.f193227d.f192319a.setPadding(iB2, 0, 0, 0);
            zsVar.f193227d.f192343r.setPadding(0, 0, 0, 0);
            zsVar.f193227d.f192350y.setPadding(0, 0, 0, 0);
            rt rtVar = zsVar.f193227d;
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            fVar.f417298s = true;
            vu0.a.b().h((String) map.get(".msg.appmsg.mmreader.template_header.ecs_kf_template_msg_order_info.img_url"), rtVar.f192326d0, fVar.a());
            rtVar.f192324c0.setVisibility(0);
            TextView textView = rtVar.f192328e0;
            String str = (String) map.get(".msg.appmsg.mmreader.template_header.ecs_kf_template_msg_order_info.title_prefix");
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            TextView textView2 = rtVar.f192330f0;
            String str2 = (String) map.get(".msg.appmsg.mmreader.template_header.ecs_kf_template_msg_order_info.title_suffix");
            if (str2 == null) {
                str2 = "";
            }
            textView2.setText(str2);
            TextView textView3 = rtVar.f192332g0;
            String str3 = (String) map.get(".msg.appmsg.mmreader.template_header.ecs_kf_template_msg_order_info.des");
            textView3.setText(str3 != null ? str3 : "");
        }
    }

    public final void z0(zs zsVar, Map map, com.tencent.mm.storage.i8 i8Var, String str) {
        if (!(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold"), 0) == 1)) {
            zsVar.f193229f.f190963b.setText((CharSequence) null);
            View view = zsVar.f193229f.f190962a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingFoldItemStyle", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingFoldItemStyle", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String str2 = (String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.fold_wording");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(".msg.appmsg.mmreader.template_detail.msg_control_info.fold_action_wording");
        String str4 = str3 != null ? str3 : "";
        String str5 = String.format("%s%s", str2, str4);
        SpannableString spannableString = new SpannableString(str5);
        int iIndexOf = str5.indexOf(str4);
        int length = str4.length() + iIndexOf;
        zsVar.f193229f.f190963b.setTag(new gt(i8Var, str));
        this.B = new bj(this, f190412x1, f190413y1, zsVar);
        et etVar = zsVar.f193229f;
        etVar.f190963b.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this.f190419s.g()));
        spannableString.setSpan(this.B, iIndexOf, length, 17);
        etVar.f190963b.setText(spannableString);
        View view2 = etVar.f190962a;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingFoldItemStyle", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "fillingFoldItemStyle", "(Lcom/tencent/mm/ui/chatting/viewitems/DyeingItemHolder;Ljava/util/Map;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (zsVar.timeTV.getVisibility() == 0) {
            View view3 = etVar.f190962a;
            view3.setPadding(view3.getPaddingLeft(), 0, etVar.f190962a.getPaddingRight(), 0);
        } else {
            View view4 = etVar.f190962a;
            view4.setPadding(view4.getPaddingLeft(), f190408t1.intValue(), etVar.f190962a.getPaddingRight(), f190408t1.intValue());
        }
    }
}
