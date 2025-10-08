package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.plugin.finder.service.p3;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.plugin.location_soso.ViewManager;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.tools.k3;
import com.tencent.mm.pluginsdk.ui.tools.m8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.LocationData;
import com.tencent.mm.ui.n9;
import com.tencent.mm.ui.oj;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wxmm.v2helper;
import dl.zl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.f5;
import pp2.l8;
import tw4.h4;
import tw4.o4;
import tw4.t4;
import vz1.b3;
import vz1.g4;
import vz1.s3;
import vz1.v3;
import wq4.al0;
import wq4.bm0;
import wq4.ll0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class p2 extends a implements com.tencent.mm.modelbase.u0, yt4.k0 {
    public final or4.k A;
    public b13.d1 B;
    public com.tencent.mm.ui.widget.dialog.i1 C;
    public boolean D;
    public Serializable E;
    public boolean F;
    public Location G;
    public final CustomLocationProvider.MyLocationSource H;
    public final qo4.w1 I;

    /* renamed from: J, reason: collision with root package name */
    public final ru0.c f136199J;
    public boolean K;
    public ProgressDialog L;
    public q3 M;
    public final Runnable N;
    public boolean P;
    public float Q;
    public float R;

    /* renamed from: y, reason: collision with root package name */
    public long f136200y;

    /* renamed from: z, reason: collision with root package name */
    public String f136201z;

    public p2(Activity activity) {
        super(activity);
        this.f136200y = -1L;
        this.f136201z = "";
        this.A = new or4.k(this.f136058d);
        this.D = false;
        this.F = false;
        this.G = null;
        this.H = new q2(this);
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.I = new com.tencent.mm.pluginsdk.forward.m();
        this.f136199J = new t2(this);
        this.K = false;
        this.L = null;
        this.M = new q3(Looper.getMainLooper());
        this.N = new u2(this);
        this.P = false;
        this.Q = 0.0f;
        this.R = 0.0f;
        rg0.j1.d().a(v2helper.EMethodSetSpkEnhance, this);
    }

    public static void t(p2 p2Var, MenuItem menuItem, int i16) throws ClassNotFoundException {
        p2Var.getClass();
        HashMap map = new HashMap();
        int itemId = menuItem.getItemId();
        LocationInfo locationInfo = p2Var.f136061g;
        Activity activity = p2Var.f136058d;
        switch (itemId) {
            case 0:
                if (p2Var.D) {
                    ((m70.c0) ((n70.c0) bv4.n0.c(n70.c0.class))).getClass();
                    m8.a(new k3());
                    Intent intent = new Intent();
                    intent.putExtra("show_bottom", false);
                    intent.putExtra("jsapi_args_appid", "wx751a1acca5688ba3");
                    intent.putExtra("rawUrl", p2Var.f136201z);
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, R.string.i9h);
                    intent.putExtra("webview_bg_color_rsID", R.color.f35550f3);
                    oq4.l.j(activity, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
                    break;
                }
                break;
            case 1:
                int i17 = p2Var.f136060f;
                if (i17 == 2 || i17 == 12 || i17 == 13) {
                    vz1.f2.d(p2Var.n().getLongExtra("kFavInfoLocalId", -1L), 1, 0, -1);
                }
                Intent intent2 = new Intent();
                intent2.putExtra("Retr_Msg_content", x03.w.b(locationInfo));
                intent2.putExtra("Retr_Msg_Type", 9);
                b3.a(intent2, new LocationData(locationInfo.f135920m, locationInfo.f135918h, Double.valueOf(locationInfo.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135917g)));
                oq4.l.u(activity, ".ui.transmit.MsgRetransmitUI", intent2, null);
                ((s02.i) ((v3) bv4.n0.c(v3.class))).da(p2Var.n(), p2Var.f136073v, p2Var.f136072u, 3);
                ((f5) bv4.n0.c(f5.class)).getClass();
                map.put("view_id", "forward_button_in_menu_in_poi_page");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, map, 27051);
                p2Var.F("forward_friend_more_poi");
                break;
            case 2:
                p2Var.z();
                break;
            case 3:
                double d16 = locationInfo.f135915e;
                Intent intent3 = new Intent();
                intent3.putExtra("kfavorite", true);
                p2Var.f136059e.getClass();
                intent3.putExtra("kopenGmapNums", 0);
                p2Var.f136059e.getClass();
                intent3.putExtra("kopenOthersNums", 0);
                p2Var.f136059e.getClass();
                intent3.putExtra("kopenreportType", -1);
                String str = p2Var.f136066o;
                boolean z16 = x8.f182599a;
                intent3.putExtra("kRemark", str != null ? str : "");
                intent3.putExtra("kwebmap_slat", locationInfo.f135915e);
                intent3.putExtra("kwebmap_lng", locationInfo.f135916f);
                intent3.putExtra("Kwebmap_locaion", locationInfo.f135918h);
                intent3.putExtra("kPoiName", p2Var.f136067p);
                intent3.putExtra("kPoiid", locationInfo.f135923p);
                intent3.putExtra("KIsFromPoiList", locationInfo.f135924q);
                intent3.putExtra("KPoiCategoryTips", locationInfo.f135925r);
                intent3.putExtra("kPoiBusinessHour", locationInfo.f135926s);
                intent3.putExtra("KPoiPhone", locationInfo.f135927t);
                intent3.putExtra("KPoiPriceTips", locationInfo.f135928u);
                intent3.putExtra("kBuildingID", locationInfo.f135929v);
                intent3.putExtra("kFloorName", locationInfo.f135930w);
                activity.setResult(-1, intent3);
                activity.finish();
                ((f5) bv4.n0.c(f5.class)).getClass();
                map.put("view_id", "fav_button_in_menu_in_poi_page");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, map, 27051);
                break;
            case 4:
                tw4.e1.t(activity, activity.getString(R.string.f46340t2), "", new r2(p2Var), null);
                ((s02.i) ((v3) bv4.n0.c(v3.class))).da(p2Var.n(), p2Var.f136073v, p2Var.f136072u, 6);
                break;
            case 5:
                long longExtra = p2Var.n().getLongExtra("kFavInfoLocalId", -1L);
                Intent intent4 = new Intent();
                intent4.putExtra("key_fav_item_id", longExtra);
                intent4.putExtra("key_fav_scene", 2);
                vz1.o1.C0(activity, ".ui.FavTagEditUI", intent4, null);
                ((s02.i) ((v3) bv4.n0.c(v3.class))).da(p2Var.n(), p2Var.f136073v, p2Var.f136072u, 7);
                break;
            case 6:
                Intent intent5 = new Intent();
                intent5.putExtra("Retr_Msg_content", x03.w.b(locationInfo));
                intent5.putExtra("Retr_Msg_Id", p2Var.f136200y);
                intent5.putExtra("Retr_MsgTalker", p2Var.f136070s);
                oq4.l.u(activity, ".ui.chatting.ChattingSendDataToDeviceUI", intent5, null);
                break;
            case 7:
                ((s02.i) ((v3) bv4.n0.c(v3.class))).da(p2Var.n(), p2Var.f136073v, p2Var.f136072u, 5);
                try {
                    vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(p2Var.n().getLongExtra("kFavInfoLocalId", -1L));
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15378, Integer.valueOf(d2VarV.field_id), Integer.valueOf(d2VarV.field_type));
                    p2Var.v(d2VarV);
                    p2Var.x(activity, d2VarV, true, new vl0());
                    activity.finish();
                    break;
                } catch (Throwable unused) {
                    co.a.makeText(activity, R.string.cco, 0).show();
                    return;
                }
            case 9:
                p2Var.l();
                break;
            case 10:
                StringBuilder sb6 = new StringBuilder();
                String str2 = locationInfo.f135920m;
                boolean z17 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                sb6.append(str2);
                sb6.append(" ");
                String str3 = locationInfo.f135918h;
                sb6.append(str3 != null ? str3 : "");
                com.tencent.mm.sdk.platformtools.b0.e(sb6.toString());
                co.a.makeText(activity, R.string.f46332st, 0).show();
                p2Var.F("copy_more_poi");
                break;
            case 11:
                p2Var.w();
                ((f5) bv4.n0.c(f5.class)).getClass();
                p3 p3Var = p3.f118731a;
                p3Var.c(null, false, true, "poi_info_from_qqmap_guide", null);
                ((f5) bv4.n0.c(f5.class)).getClass();
                p3Var.c(null, true, false, "click_report_addr_in_menu_in_poi_page", map);
                p2Var.F("feedback_more_poi");
                break;
            case 12:
                long longExtra2 = p2Var.n().getLongExtra("kFavOriginFavInfoLocalId", -1L);
                String stringExtra = p2Var.n().getStringExtra("KFavOriginDataId");
                if (longExtra2 >= 0 && !x8.K0(stringExtra)) {
                    vz1.d2 d2VarV2 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(longExtra2);
                    if (d2VarV2 != null) {
                        StringBuilder sb7 = new StringBuilder();
                        String str4 = d2VarV2.field_id + "_" + (System.currentTimeMillis() / 1000);
                        LinkedList linkedList = d2VarV2.field_tagProto.f402530e;
                        if (!x8.L0(linkedList)) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                sb7.append((String) it.next());
                                sb7.append(";");
                            }
                        }
                        vl0 vl0Var = new vl0();
                        vl0Var.f412605d = 9;
                        vl0Var.f412606e = 0;
                        vl0Var.f412609h = "";
                        vl0Var.f412608g = str4;
                        vl0Var.f412610i = sb7.toString();
                        d2VarV2.f387302x1 = stringExtra;
                        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(p2Var.f136071t.getContext(), d2VarV2, vl0Var);
                        break;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ViewMapUI", "goFavDetails() favItemInfo is null", null);
                        break;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ViewMapUI", "favLocalId < 0 || Util.isNullOrNil(detailDataId)", null);
                    break;
                }
                break;
        }
    }

    public abstract void A();

    public final void B(tw4.g4 g4Var) {
        boolean booleanExtra = n().getBooleanExtra("kFavCanRemark", true);
        Activity activity = this.f136058d;
        if (booleanExtra) {
            g4Var.g(9, activity.getString(R.string.guk), R.raw.icons_outlined_pencil);
        }
        if (n().getBooleanExtra("kFavCanDel", true)) {
            g4Var.l(7, activity.getString(R.string.ccm), R.raw.icons_outlined_pencil, this.F);
            g4Var.g(5, activity.getString(R.string.f47137ca5), R.raw.fav_tags_icon);
            g4Var.g(4, activity.getString(R.string.f46338t0), R.raw.icons_outlined_delete);
            int intExtra = n().getIntExtra("kFavShowIconType", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "[onCreateFavMenu], showIcon type = " + intExtra, null);
            if (intExtra == 2) {
                g4Var.c(0, 12, 0, is4.a.r(activity, R.string.f47138cb0), R.raw.icons_outlined_chats);
            }
            if (intExtra == 1) {
                g4Var.c(0, 12, 0, is4.a.r(activity, R.string.f47138cb0), R.raw.note_filled);
            }
        }
    }

    public void C() {
    }

    public abstract void D();

    public void E(double d16, double d17, int i16, double d18) {
    }

    public void F(String str) {
    }

    public void G() {
    }

    public boolean H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "tryShowMoreSheet: ", null);
        final boolean zQ = q();
        Activity activity = this.f136058d;
        boolean z16 = false;
        if (zQ) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) activity, 0, false);
            this.C = i1Var;
            int i16 = this.f136060f;
            if (i16 == 2 || i16 == 12 || i16 == 13) {
                i1Var.f198463m = new o4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$a
                    @Override // tw4.o4
                    public final void onCreateMMMenu(tw4.g4 g4Var) {
                        this.f136202d.B(g4Var);
                    }
                };
            } else {
                i1Var.f198463m = new o4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$b
                    @Override // tw4.o4
                    public final void onCreateMMMenu(tw4.g4 g4Var) {
                        p2 p2Var = this.f136203d;
                        Activity activity2 = p2Var.f136058d;
                        g4Var.l(10, activity2.getString(R.string.guw), R.raw.location_copy, false);
                        if (p2Var.f136060f != 10) {
                            LocationInfo locationInfo = p2Var.f136061g;
                            if (x8.K0(locationInfo.f135918h)) {
                                return;
                            }
                            String str = locationInfo.f135923p;
                            if (str == null || !str.startsWith("UgcPoiEx_")) {
                                g4Var.l(11, activity2.getString(R.string.gux), R.raw.location_correct, p2Var.F);
                            }
                        }
                    }
                };
            }
            i1Var.f198475t = new t4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$c
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) throws ClassNotFoundException {
                    p2.t(this.f136204d, menuItem, i17);
                }
            };
            i1Var.f198469q = new t4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$c
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) throws ClassNotFoundException {
                    p2.t(this.f136204d, menuItem, i17);
                }
            };
            if (!this.F) {
                String str = this.f136061g.f135923p;
                if (str != null && str.startsWith("UgcPoiEx_")) {
                    z16 = true;
                }
                if (!z16) {
                    ((com.tencent.mm.pluginsdk.forward.m) this.I).ga(this.f136058d, this.C, 1, null, new di5.l() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$d
                        @Override // di5.l
                        public final Object invoke(Object obj) {
                            final String str2 = (String) obj;
                            final p2 p2Var = this.f136205d;
                            p2Var.getClass();
                            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                            iy4.a aVar = new iy4.a();
                            tn4.b bVar = new tn4.b();
                            bVar.fromXml(x03.w.b(p2Var.f136061g));
                            aVar.m(bVar);
                            ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
                            ((b45.b0) a0Var).aa(p2Var.f136058d, aVar, str2, ds2.t.a(new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$h
                                @Override // com.tencent.mm.ui.widget.dialog.g
                                public final void a(boolean z17, String str3, int i17) {
                                    p2 p2Var2 = p2Var;
                                    p2Var2.p();
                                    if (z17) {
                                        wu4.j jVarDa = ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).da();
                                        String str4 = str2;
                                        jVarDa.g(str4);
                                        Intent intent = new Intent();
                                        intent.putExtra("Retr_Msg_content", x03.w.b(p2Var2.f136061g));
                                        intent.putExtra("Retr_Msg_Type", 9);
                                        intent.putExtra("Retr_MsgQuickShare", true);
                                        intent.putExtra("custom_send_text", str3);
                                        intent.putExtra("Select_Conv_User", str4);
                                        oq4.l.u(p2Var2.f136058d, ".ui.transmit.MsgRetransmitUI", intent, null);
                                        v3 v3Var = (v3) bv4.n0.c(v3.class);
                                        Intent intentN = p2Var2.n();
                                        String str5 = p2Var2.f136073v;
                                        long j16 = p2Var2.f136072u;
                                        int i18 = v3.f387455f1;
                                        ((s02.i) v3Var).da(intentN, str5, j16, 3);
                                    }
                                }
                            }));
                            HashMap map = new HashMap();
                            map.put("chat_name", str2);
                            ((f5) bv4.n0.c(f5.class)).getClass();
                            map.put("view_id", "forward_recent_user_in_menu_in_poi_page");
                            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, map, 27051);
                            p2Var.F("forward_recent_more_poi");
                            return oh5.f0.f319900a;
                        }
                    });
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) activity, 1, false);
            this.C = i1Var2;
            i1Var2.f198469q = new t4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$c
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) throws ClassNotFoundException {
                    p2.t(this.f136204d, menuItem, i17);
                }
            };
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.C;
        i1Var3.f198461i = new o4() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$e
            @Override // tw4.o4
            public final void onCreateMMMenu(tw4.g4 g4Var) {
                p2 p2Var = this.f136206d;
                Activity activity2 = p2Var.f136058d;
                g4Var.j(1, activity2.getString(R.string.f46531yh), R.raw.icons_filled_share, a3.a(R.color.f35342m), p2Var.F);
                int i17 = p2Var.f136060f;
                boolean z17 = zQ;
                if (i17 != 2) {
                    if (i17 != 7) {
                        switch (i17) {
                        }
                    }
                    if (z17) {
                        String str2 = p2Var.f136061g.f135923p;
                        if (str2 != null && str2.startsWith("UgcPoiEx_")) {
                            g4Var.clear();
                            ((h4) g4Var.j(1, activity2.getString(R.string.guz), R.raw.icons_filled_share, a3.a(R.color.f35342m), true)).f367659o = TextUtils.TruncateAt.END;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (z17) {
                    return;
                }
                p2Var.B(g4Var);
            }
        };
        i1Var3.u();
        return true;
    }

    @Override // c13.e
    public boolean b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Q = motionEvent.getX();
            this.R = motionEvent.getY();
            System.currentTimeMillis();
            this.P = false;
            C();
        } else if (action == 1) {
            if (!this.P) {
                System.currentTimeMillis();
            }
            D();
        } else if (action == 2 && (Math.abs(motionEvent.getX() - this.Q) > 10.0f || Math.abs(motionEvent.getY() - this.R) > 10.0f)) {
            this.P = true;
            A();
        }
        return false;
    }

    @Override // c13.e
    public void c(int i16, int i17, Intent intent) {
        if (-1 == i17) {
            if (4096 == i16) {
                if (this.f136063i.f136137i != null) {
                    CharSequence charSequenceExtra = intent.getCharSequenceExtra("key_result");
                    this.f136066o = charSequenceExtra == null ? "" : charSequenceExtra.toString();
                    r();
                }
            } else if (4100 == i16 && this.f136063i.f136138j != null) {
                this.f136068q = intent.getStringArrayListExtra("key_fav_result_list");
                r();
            }
        }
        if (i16 == 4098 || i16 == 4099) {
            b13.d dVar = this.f136059e;
            dVar.getClass();
            if (i16 != 4098) {
                if (i16 == 4099 && -1 == i17 && intent != null) {
                    String stringExtra = intent.getStringExtra("selectpkg");
                    Intent intent2 = new Intent((Intent) intent.getBundleExtra("transferback").getParcelable("targetintent"));
                    intent2.setPackage(stringExtra);
                    intent2.addFlags(524288);
                    Context context = dVar.f10986a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/MapHelper", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/location/ui/MapHelper", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                return;
            }
            if (-1 == i17 && intent != null) {
                String stringExtra2 = intent.getStringExtra("selectpkg");
                Bundle bundleExtra = intent.getBundleExtra("transferback");
                boolean booleanExtra = intent.getBooleanExtra("isalways", false);
                ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("locations");
                dVar.f((LocationInfo) parcelableArrayList.get(0), (LocationInfo) parcelableArrayList.get(1), stringExtra2, booleanExtra, false);
                return;
            }
            if (4097 == i17) {
                if (intent.getBooleanExtra("isalways", false)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11091, 6, 2);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11091, 6, 1);
                }
                ArrayList parcelableArrayList2 = intent.getBundleExtra("transferback").getParcelableArrayList("locations");
                LocationInfo locationInfo = (LocationInfo) parcelableArrayList2.get(0);
                LocationInfo locationInfo2 = (LocationInfo) parcelableArrayList2.get(1);
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(String.format("http://maps.google.com/maps?f=d&saddr=%f,%f&daddr=%f,%f&hl=" + (x8.K0(locationInfo.f135919i) ? "zh-cn" : locationInfo.f135919i), Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f))));
                Bundle bundle = new Bundle();
                bundle.putParcelable("targetintent", intent3);
                Intent intent4 = new Intent();
                Context context2 = dVar.f10986a;
                intent4.setClassName(context2, "com.tencent.mm.pluginsdk.ui.tools.AppChooserUI");
                intent4.putExtra("type", 1);
                intent4.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context2.getResources().getString(R.string.ggk));
                intent4.putExtra("targetintent", intent3);
                intent4.putExtra("transferback", bundle);
                intent4.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(4099);
                arrayList2.add(intent4);
                Collections.reverse(arrayList2);
                ie0.a.k((Activity) context2, arrayList2.toArray(), "com/tencent/mm/plugin/location/ui/MapHelper", "webMap", "(Lcom/tencent/mm/plugin/location/model/LocationInfo;Lcom/tencent/mm/plugin/location/model/LocationInfo;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        }
    }

    @Override // c13.e
    public void e(Bundle bundle) {
        CustomLocationProvider.getInstance().setMyLocationSource(null, this.H);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f136074w = ru0.p.d();
        Activity activity = this.f136058d;
        String strF = com.tencent.mm.sdk.platformtools.k2.f(activity);
        this.f136061g.f135919i = strF;
        this.f136062h.f135919i = strF;
        qo4.l1.e(activity);
        activity.requestWindowFeature(1);
        activity.setContentView(o());
        n9.d(activity);
        FrameLayout frameLayout = (FrameLayout) m(R.id.jbp);
        this.f136071t = x.aa(activity);
        if ((this instanceof x1) || ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, null)) {
            frameLayout.addView(this.f136071t);
        }
        if (oj.C()) {
            this.f136071t.enableDarkMode();
        } else {
            this.f136071t.disableDarkMode();
        }
        this.f136059e = new b13.d(activity);
        this.f136063i = new f(this);
        this.f136066o = n().getStringExtra("kRemark");
        this.f136068q = n().getStringArrayListExtra("kTags");
        this.f136060f = n().getIntExtra("map_view_type", 0);
        this.f136072u = System.currentTimeMillis();
        ((s02.i) ((v3) bv4.n0.c(v3.class))).getClass();
        String strA = z02.a.a();
        kotlin.jvm.internal.o.f(strA, "getSearchId(...)");
        this.f136073v = strA;
        this.E = n().getSerializableExtra("key_from_type");
        double doubleExtra = n().getDoubleExtra("kwebmap_slat", 0.0d);
        double doubleExtra2 = n().getDoubleExtra("kwebmap_lng", 0.0d);
        String stringExtra = n().getStringExtra("kPoiid");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "poiClassifyId " + stringExtra, null);
        if (stringExtra != null && stringExtra.contains("UgcPoiEx_")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "poi is ugc, dslat " + doubleExtra + " " + doubleExtra2, null);
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            double[] dArr = new double[2];
            TencentLocationUtils.wgs84ToGcj02(new double[]{doubleExtra, doubleExtra2}, dArr);
            doubleExtra = dArr[0];
            doubleExtra2 = dArr[1];
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "start dslat " + doubleExtra + " " + doubleExtra2, null);
        int intExtra = n().getIntExtra("kwebmap_scale", 15);
        this.f136069r = intExtra;
        if (intExtra <= 0) {
            this.f136069r = 15;
        }
        this.f136067p = n().getStringExtra("kPoiName");
        String stringExtra2 = n().getStringExtra("Kwebmap_locaion");
        LocationInfo locationInfo = this.f136061g;
        locationInfo.f135915e = doubleExtra;
        locationInfo.f135916f = doubleExtra2;
        locationInfo.f135918h = stringExtra2;
        locationInfo.f135917g = this.f136069r;
        locationInfo.f135920m = this.f136067p;
        locationInfo.f135924q = n().getBooleanExtra("KIsFromPoiList", false);
        this.f136061g.f135925r = n().getStringExtra("KPoiCategoryTips");
        this.f136061g.f135926s = n().getStringExtra("kPoiBusinessHour");
        this.f136061g.f135927t = n().getStringExtra("KPoiPhone");
        this.f136061g.f135928u = n().getFloatExtra("KPoiPriceTips", 0.0f);
        this.f136061g.f135923p = n().getStringExtra("kPoiid");
        this.f136061g.f135929v = n().getStringExtra("kBuildingID");
        this.f136061g.f135929v = n().getStringExtra("kFloorName");
        this.f136200y = n().getLongExtra("kMsgId", -1L);
        this.f136070s = n().getStringExtra("map_talker_name");
        this.f136063i.f136136h = (LinearLayout) m(R.id.gy8);
        f fVar = this.f136063i;
        fVar.f136134f = this.f136071t;
        fVar.f136129a = (RelativeLayout) m(R.id.f43501oa0);
        this.f136063i.f136130b = (ImageView) m(R.id.obw);
        this.f136063i.f136131c = (ImageButton) m(R.id.oby);
        this.f136063i.f136132d = m(R.id.obz);
        this.f136063i.f136133e = (TextView) m(R.id.f39227fu);
        this.f136063i.f136135g = (TextView) m(R.id.f42319jl4);
        this.f136063i.f136134f.getIController().setZoom(15);
        int i16 = this.f136060f;
        if (i16 != 0 && i16 != 3) {
            this.f136063i.f136131c.setVisibility(0);
            View view = this.f136063i.f136132d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/BaseMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/BaseMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f136063i.f136131c.setEnabled(false);
            this.f136063i.f136131c.setImageResource(R.raw.icons_outlined_more);
        }
        this.f136063i.f136134f.setBuiltInZoomControls(false);
        this.f136063i.f136130b.setOnClickListener(new d(this));
        this.f136063i.f136133e.setOnClickListener(new e(this));
        y();
        s(a3.f181964e.getColor(R.color.a9e));
        this.f136063i.f136134f.setMapAnchor(0.5f, 0.5f);
    }

    @Override // c13.e
    public void f() {
        this.A.d();
        this.M.removeCallbacks(this.N);
        this.M = null;
        rg0.j1.d().s(v2helper.EMethodSetSpkEnhance, this);
        ProgressDialog progressDialog = this.L;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.L = null;
        }
        ((ru0.g) this.f136065n).c(this.f136075x);
        this.f136064m.clear();
        this.f136063i.f136134f.destroy();
        System.gc();
    }

    @Override // c13.e
    public boolean g(int i16, KeyEvent keyEvent) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.C;
        if (i1Var == null || !i1Var.i()) {
            H();
            return true;
        }
        this.C.t();
        return true;
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.a
    public void j() {
        Intent intent = new Intent();
        this.f136059e.getClass();
        intent.putExtra("kopenGmapNums", 0);
        this.f136059e.getClass();
        intent.putExtra("kopenOthersNums", 0);
        this.f136059e.getClass();
        intent.putExtra("kopenreportType", -1);
        String str = this.f136066o;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("kRemark", str);
        intent.putExtra("soso_street_view_url", this.f136201z);
        this.f136058d.setResult(-1, intent);
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.a
    public void k() {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        if (n1Var.getType() == 424) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ViewMapUI", "msg failed.errtype:%d, errcode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public boolean u(LocationInfo locationInfo) {
        if (this.f136063i.f136134f.getIController() == null || !x03.w.d(locationInfo.f135915e, locationInfo.f135916f)) {
            return false;
        }
        this.f136063i.f136134f.getIController().animateTo(locationInfo.f135915e, locationInfo.f135916f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "map animToLat: lat %s lng %s", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f));
        return true;
    }

    public final void v(vz1.d2 d2Var) {
        d2Var.field_flag = 0;
        d2Var.field_updateTime = System.currentTimeMillis();
        d2Var.field_localId = -1L;
        d2Var.field_sourceType = 6;
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            bm0Var.i("");
            d2Var.field_favProto.f410836d.g(6);
            d2Var.field_favProto.f410836d.e(nt0.w1.s());
        }
        d2Var.field_fromUser = nt0.w1.s();
        LinkedList linkedList = new LinkedList();
        zk0 zk0Var = new zk0();
        al0 al0Var = new al0();
        al0Var.f394861e = d2Var.field_favProto.f410840h;
        zk0Var.A1 = al0Var;
        zk0Var.w0("WeNote_0");
        zk0Var.k0(6);
        linkedList.add(0, zk0Var);
        d2Var.field_favProto.d(linkedList);
        d2Var.field_type = 18;
        d2Var.field_xml = vz1.d2.O0(d2Var);
    }

    public void w() {
        ViewGroup.LayoutParams layoutParams;
        Activity activity = this.f136058d;
        final com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(activity);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.bso, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.c9x);
        View viewFindViewById2 = viewInflate.findViewById(R.id.bys);
        View viewFindViewById3 = viewInflate.findViewById(R.id.h5n);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj = new Object();
                ArrayList arrayList = new ArrayList();
                com.tencent.mm.ui.widget.dialog.v1 v1Var2 = v1Var;
                arrayList.add(v1Var2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
                Object obj2 = new Object();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(v1Var2);
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
                v1Var2.o();
                ie0.a.h(new Object(), "com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(new Object(), "com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.location.ui.impl.p2$$g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj = new Object();
                ArrayList arrayList = new ArrayList();
                com.tencent.mm.ui.widget.dialog.v1 v1Var2 = v1Var;
                arrayList.add(v1Var2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
                Object obj2 = new Object();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(v1Var2);
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
                v1Var2.o();
                ie0.a.h(new Object(), "com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(new Object(), "com/tencent/mm/plugin/location/ui/impl/ViewMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        float fQ = is4.a.q(activity);
        if (fQ != 1.0f && (layoutParams = viewFindViewById3.getLayoutParams()) != null) {
            int dimension = (int) (activity.getResources().getDimension(R.dimen.f36535df) * fQ);
            layoutParams.width = dimension;
            layoutParams.height = dimension;
            viewFindViewById3.setLayoutParams(layoutParams);
        }
        oj.o0(textView.getPaint(), 0.8f);
        v1Var.k(viewInflate);
        v1Var.q();
    }

    public final void x(Context context, vz1.d2 d2Var, boolean z16, vl0 vl0Var) {
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.field_localId = d2Var.field_localId;
        zlVar.f214759k = 5;
        zlVar.f214750b = d2Var.field_xml;
        zlVar.f214752d = context;
        Bundle bundle = new Bundle();
        ll0 ll0Var = d2Var.field_favProto.G;
        if (ll0Var != null) {
            bundle.putString("noteauthor", ll0Var.f404199d);
            bundle.putString("noteeditor", ll0Var.f404200e);
        }
        bundle.putLong("edittime", d2Var.field_updateTime);
        zl zlVar2 = notifyWNNoteOperationEvent.f51900g;
        zlVar2.f214756h = bundle;
        zlVar2.field_favProto = d2Var.field_favProto;
        zlVar2.f214749a = 2;
        zlVar2.f214760l = z16;
        zlVar2.f214761m = vl0Var;
        notifyWNNoteOperationEvent.e();
    }

    public void y() {
        Serializable serializable;
        boolean z16 = true;
        this.f136063i.f136133e.setEnabled(true);
        boolean z17 = q() && n().getIntExtra("intent_map_key", -1) == 4 && ((serializable = this.E) == l8.f329502f || serializable == l8.f329501e);
        this.F = z17;
        LocationInfo locationInfo = this.f136061g;
        if (!z17) {
            u(locationInfo);
        }
        this.f136063i.f136134f.getIController().setZoom(this.f136069r);
        this.f136063i.f136131c.setEnabled(true);
        if (n().getBooleanExtra("kShowshare", true)) {
            this.f136063i.f136131c.setVisibility(0);
        } else {
            this.f136063i.f136131c.setVisibility(8);
        }
        String stringExtra = n().getStringExtra("soso_street_view_url");
        this.f136201z = stringExtra;
        if (!x8.K0(stringExtra) && (com.tencent.mm.sdk.platformtools.k2.m() || com.tencent.mm.sdk.platformtools.k2.l())) {
            this.D = true;
        } else if (com.tencent.mm.sdk.platformtools.k2.m() || com.tencent.mm.sdk.platformtools.k2.l()) {
            this.D = false;
        }
        this.f136063i.f136131c.setOnClickListener(new s2(this));
        c13.h hVar = this.f136063i.f136134f;
        Activity activity = this.f136058d;
        b13.d1 d1Var = new b13.d1(hVar, activity, false);
        this.B = d1Var;
        ViewManager viewManager = d1Var.f10997p;
        if (viewManager != null) {
            ImageView imageView = d1Var.f10993i;
            viewManager.addView(imageView, 0.0d, 0.0d);
            viewManager.setMarkerTag(imageView, "info_window_tag");
        }
        if (!this.F) {
            b13.d1 d1Var2 = this.B;
            d1Var2.getClass();
            double d16 = locationInfo.f135915e;
            d1Var2.f10989e = d16;
            double d17 = locationInfo.f135916f;
            d1Var2.f10990f = d17;
            if (!x03.w.d(d16, d17)) {
                b13.d1 d1Var3 = this.B;
                d1Var3.f10988d = false;
                d1Var3.f10994m.setVisibility(8);
            }
        }
        if (2 == this.f136060f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewMapUI", "location id %s", locationInfo.f135914d);
            if (n().getBooleanExtra("kFavCanRemark", true) && !q()) {
                this.f136063i.f136129a.removeAllViews();
                View viewInflate = View.inflate(activity, R.layout.bsm, null);
                this.f136063i.f136129a.addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
                this.f136063i.f136137i = (TextView) viewInflate.findViewById(R.id.inq);
                this.f136063i.f136137i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.location.ui.impl.a$$a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a aVar = this;
                        aVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/BaseMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                        aVar.l();
                        ie0.a.h(aVar, "com/tencent/mm/plugin/location/ui/impl/BaseMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                this.f136063i.f136138j = (TextView) viewInflate.findViewById(R.id.inv);
                this.f136063i.f136138j.setOnClickListener(new b(this));
                r();
            }
            if (!x8.K0(locationInfo.f135918h)) {
                this.f136063i.f136129a.setVisibility(0);
            }
        }
        this.f136064m.put(locationInfo.f135914d, this.B);
        if (x8.K0(locationInfo.f135918h) && x8.K0(locationInfo.f135920m)) {
            z16 = false;
        }
        if (z16) {
            String str = this.f136067p;
            if (str != null && !str.equals("")) {
                this.B.f10996o = this.f136067p;
            }
            b13.d1 d1Var4 = this.B;
            StringBuilder sb6 = new StringBuilder("");
            this.B.getClass();
            sb6.append(locationInfo.f135918h);
            d1Var4.setText(sb6.toString());
        } else if (x03.w.d(locationInfo.f135915e, locationInfo.f135916f)) {
            o20.h hVar2 = new o20.h(locationInfo.f135915e, locationInfo.f135916f);
            hVar2.f316080f = locationInfo.f135914d;
            ((ru0.g) this.f136065n).b(hVar2, this.f136075x);
        }
        this.B.getClass();
    }

    public void z() {
        LocationInfo locationInfo = this.f136061g;
        double d16 = locationInfo.f135915e;
        double d17 = locationInfo.f135916f;
        LocationInfo locationInfo2 = this.f136062h;
        double d18 = locationInfo2.f135915e;
        double d19 = locationInfo2.f135916f;
        if (locationInfo2.a()) {
            G();
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 3, "");
        this.K = true;
        q3 q3Var = this.M;
        if (q3Var == null) {
            return;
        }
        Runnable runnable = this.N;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
        }
        this.M.postDelayed(runnable, 10000L);
        Activity activity = this.f136058d;
        this.L = tw4.e1.P(activity, activity.getString(R.string.f46545yv), this.f136058d.getString(R.string.fry), true, true, new v2(this));
    }
}
