package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b32.a1;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.feature.finder.live.s5;
import com.tencent.mm.feature.finder.live.z5;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.record.ui.FavSubRecordDetailUI;
import com.tencent.mm.plugin.record.ui.RecordMsgDetailUI;
import com.tencent.mm.plugin.record.ui.RecordMsgFileUI;
import com.tencent.mm.plugin.record.ui.e0;
import com.tencent.mm.plugin.record.ui.f0;
import com.tencent.mm.pluginsdk.model.w1;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIFav;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIRecord;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigNewRecordDetail;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMImageView;
import dl.ba;
import dl.un;
import ds.i0;
import dz0.na;
import dz0.w6;
import f74.k8;
import f74.u7;
import gf5.jx;
import gf5.vc0;
import i40.d0;
import j11.w0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlinx.coroutines.h2;
import nt0.b2;
import nt0.n8;
import nt0.x1;
import nt0.x7;
import oh3.g2;
import oh3.z0;
import ox0.t1;
import p53.u0;
import pp2.f5;
import pw3.x0;
import r53.i3;
import rd5.t0;
import rg0.j1;
import sn0.g0;
import tw4.e1;
import vj.i9;
import vz1.d2;
import vz1.o1;
import wq4.a72;
import wq4.a96;
import wq4.al0;
import wq4.bl0;
import wq4.bm0;
import wq4.hl0;
import wq4.il0;
import wq4.jl0;
import wq4.k4;
import wq4.kl0;
import wq4.lm0;
import wq4.ln2;
import wq4.m52;
import wq4.nm2;
import wq4.om2;
import wq4.po0;
import wq4.rm2;
import wq4.s95;
import wq4.tl0;
import wq4.tm2;
import wq4.wk0;
import wq4.wm2;
import wq4.zk0;

/* loaded from: classes7.dex */
public class n implements f0 {

    /* renamed from: b, reason: collision with root package name */
    public e0 f146330b;

    /* renamed from: c, reason: collision with root package name */
    public q3 f146331c;

    /* renamed from: e, reason: collision with root package name */
    public String f146333e;

    /* renamed from: f, reason: collision with root package name */
    public String f146334f;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f146341m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f146342n;

    /* renamed from: a, reason: collision with root package name */
    public int f146329a = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f146332d = false;

    /* renamed from: g, reason: collision with root package name */
    public int f146335g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f146336h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f146337i = 0;

    /* renamed from: j, reason: collision with root package name */
    public final ij0.f f146338j = new ij0.f();

    /* renamed from: k, reason: collision with root package name */
    public final View.OnClickListener f146339k = new o(this);

    /* renamed from: l, reason: collision with root package name */
    public final View.OnClickListener f146340l = new p(this);

    public n(e0 e0Var, q3 q3Var) {
        final b0 b0Var = b0.f50648d;
        this.f146341m = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.OtherViewWrapper$3
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
                if (!(musicPlayerEvent instanceof MusicPlayerEvent)) {
                    return false;
                }
                int i16 = musicPlayerEvent.f51857g.f213155a;
                n nVar = this.f146279d;
                if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3) {
                    if (i16 == 4) {
                        m2.j("MicroMsg.OtherViewWrapper", "musicPlayerListener error", null);
                        q3 q3Var2 = nVar.f146331c;
                        q3Var2.sendMessageAtFrontOfQueue(q3Var2.obtainMessage(1));
                        x74.l lVar = x74.l.f421331a;
                        return false;
                    }
                    if (i16 != 7) {
                        return false;
                    }
                }
                q3 q3Var3 = nVar.f146331c;
                q3Var3.sendMessageAtFrontOfQueue(q3Var3.obtainMessage(1));
                return false;
            }
        };
        this.f146342n = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.OtherViewWrapper$4
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.OtherViewWrapper", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    m2.e("MicroMsg.OtherViewWrapper", "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                this.f146280d.getClass();
                x74.l lVar = x74.l.f421331a;
                return false;
            }
        };
        this.f146330b = e0Var;
        this.f146331c = q3Var;
    }

    public static void c(n nVar, View view, al0 al0Var) {
        nVar.getClass();
        if (view == null) {
            return;
        }
        jl0 jl0Var = al0Var.f394876w;
        if ((jl0Var == null || jl0Var.f402503d < 0) && al0Var.f394877x == null) {
            return;
        }
        int[] iArr = new int[2];
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationInWindow(iArr);
        jl0 jl0Var2 = al0Var.f394876w;
        if (jl0Var2 == null) {
            jl0Var2 = al0Var.f394877x;
        }
        if (jl0Var2 == null) {
            return;
        }
        kl0 kl0Var = new kl0();
        jl0Var2.f402513q = kl0Var;
        kl0Var.f403219d = iArr[0];
        kl0Var.f403220e = iArr[1];
        kl0Var.f403221f = width;
        kl0Var.f403222g = height;
    }

    public static void d(Context context, i8 i8Var, tm2 tm2Var) {
        Intent intent = new Intent();
        intent.putExtra("key_member_inlet_source", 5);
        ((f5) n0.c(f5.class)).getClass();
        String authorFinderUsername = tm2Var.getString(0);
        int i16 = d3.E4(i8Var.V0()) ? 3 : 2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        ((j0) ((na) n0.c(na.class))).Sf(context, intent, authorFinderUsername, i16, 3);
    }

    public static void e(Context context, i8 i8Var, nm2 nm2Var) {
        Intent intent = new Intent();
        intent.putExtra("TITLE_WORDING", nm2Var.getString(1));
        intent.putExtra("AUTO_REFRESH", true);
        try {
            intent.putExtra("FINDER_SHARE_ALBUM", nm2Var.toByteArray());
        } catch (IOException unused) {
        }
        intent.putExtra("GET_REL_SCENE", 14);
        intent.putExtra("STREAM_CARD_BUFFER", nm2Var.getByteString(5).g());
        intent.putExtra("COMMENT_SCENE", 51);
        intent.putExtra("CARD_ID", x0.E0(nm2Var.getString(0)));
        intent.putExtra("SHARED_USERNAME", i8Var.V0());
        intent.putExtra("FROM_SHARE_SCENE", d3.E4(i8Var.V0()) ? 2 : 1);
        ((f5) n0.c(f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("FinderRouterApi", "[enterRelatedTimelineUI] ".concat(context.getClass().getName()), null);
        ((j0) n0.c(j0.class)).ma(context, intent);
    }

    public static void f(Context context, i8 i8Var, om2 om2Var) {
        int i16 = d3.E4(i8Var.V0()) ? 3 : 2;
        if (om2Var != null) {
            int integer = om2Var.getInteger(6);
            a1 a1Var = a1.f11528a;
            if (integer != 0) {
                ((f5) n0.c(f5.class)).getClass();
                a1Var.r(context, om2Var, i16);
            } else {
                ((f5) n0.c(f5.class)).getClass();
                a1Var.l(context, om2Var, i16);
            }
        }
    }

    public static void g(n nVar, Context context, rh3.b bVar) {
        bl0 bl0Var;
        il0 il0Var;
        nVar.getClass();
        if (context == null) {
            return;
        }
        al0 al0Var = bVar.f345980a.A1;
        String strC = null;
        if (al0Var != null) {
            il0Var = al0Var.f394861e;
            bl0Var = al0Var.f394860d;
        } else {
            bl0Var = null;
            il0Var = null;
        }
        if (bl0Var != null) {
            if (x8.K0(bl0Var.f395670o)) {
                u0 u0Var = (u0) n0.c(u0.class);
                String str = bl0Var.f395664f;
                ((o53.a) u0Var).getClass();
                strC = x1.c(str);
            } else {
                u0 u0Var2 = (u0) n0.c(u0.class);
                String str2 = bl0Var.f395670o;
                ((o53.a) u0Var2).getClass();
                strC = x1.c(str2);
            }
        }
        if (bl0Var == null && bVar.f345984e == 1) {
            u0 u0Var3 = (u0) n0.c(u0.class);
            String str3 = bVar.f345981b.field_fromUser;
            ((o53.a) u0Var3).getClass();
            strC = x1.c(str3);
        }
        if (il0Var == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to location error, locItem null, dataid[%s]", bVar.f345980a.T);
            e1.S(context, context.getString(R.string.cc9));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("kwebmap_slat", il0Var.f401689f);
        intent.putExtra("kwebmap_lng", il0Var.f401687d);
        intent.putExtra("kPoiName", il0Var.f401695o);
        intent.putExtra("Kwebmap_locaion", il0Var.f401693m);
        intent.putExtra("kPoiid", il0Var.f401697q);
        intent.putExtra("KIsFromPoiList", il0Var.A);
        intent.putExtra("KPoiCategoryTips", il0Var.f401699s);
        intent.putExtra("kPoiBusinessHour", il0Var.f401701u);
        intent.putExtra("KPoiPhone", il0Var.f401703w);
        intent.putExtra("KPoiPriceTips", il0Var.f401705y);
        intent.putExtra("kBuildingID", il0Var.C);
        intent.putExtra("kFloorName", il0Var.E);
        int i16 = il0Var.f401691h;
        if (i16 >= 0) {
            intent.putExtra("kwebmap_scale", i16);
        }
        intent.putExtra("kisUsername", strC);
        intent.putExtra("kwebmap_from_to", true);
        int i17 = bVar.f345984e;
        if (i17 != 1) {
            if (i17 == 0) {
                intent.putExtra("map_view_type", 1);
                intent.putExtra("map_indoor_support", 1);
                oq4.l.n(context, oa.b.LOCATION, ".ui.RedirectUI", intent, 1002);
                return;
            }
            return;
        }
        intent.putExtra("KFavLocSigleView", true);
        intent.putExtra("map_view_type", 2);
        intent.putExtra("kFavInfoLocalId", bVar.f345981b.field_localId);
        intent.putExtra("kFavCanDel", false);
        intent.putExtra("kFavCanRemark", false);
        oq4.l.n(context, oa.b.LOCATION, ".ui.RedirectUI", intent, 1);
    }

    public static void h(n nVar, Context context, rh3.b bVar) {
        zk0 zk0Var;
        al0 al0Var;
        bl0 bl0Var;
        tl0 tl0Var;
        bm0 bm0Var;
        nVar.getClass();
        if (bVar.f345980a == null && bVar.f345981b == null) {
            m2.e("MicroMsg.OtherViewWrapper", "No valid data, null == recordData.dataItem && null == recordData.favItemInfo", null);
            return;
        }
        if (((w6) ((f5) n0.c(f5.class))).sa()) {
            d2 d2Var = bVar.f345981b;
            String str = (d2Var == null || (tl0Var = d2Var.field_favProto) == null || (bm0Var = tl0Var.f410836d) == null) ? "" : bm0Var.f395719w;
            if (x8.K0(str) && (zk0Var = bVar.f345980a) != null && (al0Var = zk0Var.A1) != null && (bl0Var = al0Var.f394860d) != null) {
                str = bl0Var.f395678w;
            }
            o1.k0(context, bVar.f345980a, str, Boolean.FALSE, true, nVar.E(), nVar.D(bVar.f345981b), Boolean.valueOf(!x8.K0(nVar.f146336h)), nVar.f146334f, nVar.f146333e);
        }
    }

    public static void i(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        Intent intent = new Intent();
        if (x8.K0(bVar.f345980a.A)) {
            m2.s("MicroMsg.OtherViewWrapper", "go to music[webpage], web url is null, use data url instead, dataid[%s]", bVar.f345980a.T);
            intent.putExtra("rawUrl", bVar.f345980a.C);
        } else {
            intent.putExtra("rawUrl", bVar.f345980a.A);
        }
        if (bVar.f345984e == 1) {
            intent.putExtra("is_favorite_item", true);
            intent.putExtra("fav_local_id", bVar.f345981b.field_localId);
            intent.putExtra("key_detail_can_delete", false);
            String name = w1.class.getName();
            Bundle bundle = new Bundle();
            bundle.putString("mm_event_class", name);
            bundle.putInt("mm_rpt_fav_id", bVar.f345981b.field_id);
            intent.putExtra("mm_report_bundle", bundle);
            int i16 = bVar.f345981b.field_id;
            String str = bVar.f345980a.T;
        }
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, 1);
    }

    public static void j(n nVar, Context context, rh3.b bVar) {
        al0 al0Var;
        nVar.getClass();
        zk0 zk0Var = bVar.f345980a;
        if (zk0Var == null && bVar.f345981b == null) {
            m2.e("MicroMsg.OtherViewWrapper", "No valid data, null == recordData.dataItem && null == recordData.favItemInfo", null);
            return;
        }
        a96 a96Var = (zk0Var == null || (al0Var = zk0Var.A1) == null) ? null : al0Var.G;
        if (a96Var == null) {
            m2.e("MicroMsg.OtherViewWrapper", "No valid data, null == shareObject", null);
            return;
        }
        jx jxVarU = x74.d.u(a96Var.f394558e);
        if (jxVarU == null) {
            m2.e("MicroMsg.OtherViewWrapper", "goToMusicAlbum categoryItem null", null);
            return;
        }
        x74.e eVar = new x74.e();
        eVar.f421297c = nVar.E().f245476d;
        eVar.f421305k = nVar.D(bVar.f345981b);
        boolean z16 = !x8.K0(nVar.f146336h);
        x74.f fVar = eVar.f421313s;
        if (z16) {
            if (!x8.K0(nVar.f146334f)) {
                fVar.f421321d.put("msgid", nVar.f146334f);
            }
            Map map = fVar.f421321d;
            String str = eVar.f421305k;
            map.put("chat", str != null ? str : "");
        } else {
            Map map2 = fVar.f421321d;
            String str2 = eVar.f421305k;
            map2.put("favid", str2 != null ? str2 : "");
        }
        if (!x8.K0(nVar.f146333e)) {
            fVar.f421321d.put("sourceuser", nVar.f146333e);
        }
        ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).o(context, jxVarU, nVar.E(), eVar, null);
    }

    public static void k(n nVar, Context context, rh3.b bVar) {
        boolean z16;
        nVar.getClass();
        i8 i8VarCh = g0.ch(bVar.f345990k, bVar.f345982c);
        if (i8VarCh != null && i8VarCh.S0() == 1) {
            tw4.u7.makeText(context, R.string.cca, 0).show();
            return;
        }
        i8 i8VarCh2 = g0.ch(bVar.f345990k, bVar.f345982c);
        d2 d2Var = bVar.f345981b;
        String strValueOf = d2Var != null ? String.valueOf(d2Var.field_id) : null;
        mx2.i iVar = (mx2.i) n0.c(mx2.i.class);
        v20.e eVar = (v20.e) n0.c(v20.e.class);
        zk0 zk0Var = bVar.f345980a;
        zz.u uVar = (zz.u) n0.c(zz.u.class);
        zk0 zk0Var2 = bVar.f345980a;
        ((yz.q) uVar).getClass();
        iVar.B9(((u20.e) eVar).da(zk0Var, strValueOf, i8VarCh2, o1.x(zk0Var2)));
        int i16 = bVar.f345984e;
        if (i16 == 0) {
            if (g2.K(bVar.f345980a, bVar.f345990k, bVar.f345982c)) {
                vc0 vc0VarE = nVar.E();
                zk0 zk0Var3 = bVar.f345980a;
                if (!o1.l0(vc0VarE, zk0Var3, g2.t(zk0Var3, bVar.f345990k, bVar.f345982c, 1))) {
                    if (!((as.a) ((bs.v) n0.c(bs.v.class))).ga(g2.t(bVar.f345980a, bVar.f345990k, bVar.f345982c, 1), bVar.f345980a.K, 2)) {
                    }
                }
                z16 = false;
            }
            z16 = true;
        } else {
            if (i16 == 1) {
                FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                ba baVar = favoriteOperationEvent.f51591g;
                baVar.f212390a = 14;
                baVar.f212395f = bVar.f345980a;
                favoriteOperationEvent.e();
                if (favoriteOperationEvent.f51592h.f212472a == 1) {
                    vc0 vc0VarE2 = nVar.E();
                    zk0 zk0Var4 = bVar.f345980a;
                    if (!o1.l0(vc0VarE2, zk0Var4, o1.x(zk0Var4))) {
                        if (!((as.a) ((bs.v) n0.c(bs.v.class))).ga(z0.b(bVar), bVar.f345980a.K, 2)) {
                        }
                    }
                    z16 = false;
                }
            }
            z16 = true;
        }
        if (!z16) {
            i8 i8VarCh3 = g0.ch(bVar.f345990k, bVar.f345982c);
            int i17 = bVar.f345980a.R > 26214400 ? 7 : 5;
            ql3.f.INSTANCE.idkeyStat(1203L, 0L, 1L, false);
            ph3.a.f327337a.b(i8VarCh3, bVar.f345980a, 4, i17);
            return;
        }
        int i18 = bVar.f345984e;
        if (i18 == 0) {
            Intent intent = new Intent(context, (Class<?>) RecordMsgFileUI.class);
            intent.putExtra("message_id", bVar.f345982c);
            intent.putExtra("message_talker", bVar.f345990k);
            if (nVar.f146337i == 2) {
                intent.putExtra("record_xml", bVar.f345983d);
            }
            intent.putExtra("record_data_id", bVar.f345980a.T);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToFile", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToFile", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i18 == 1) {
            if (y1.c(g2.t(bVar.f345980a, bVar.f345990k, bVar.f345982c, 1))) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_detail_info_id", bVar.f345981b.field_localId);
                o1.D0(context, ".ui.detail.FavoriteImgDetailUI", intent2, 1, null);
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("key_detail_info_id", bVar.f345981b.field_localId);
                intent3.putExtra("key_detail_data_id", bVar.f345980a.T);
                intent3.putExtra("key_detail_can_delete", false);
                o1.D0(context, ".ui.detail.FavoriteFileDetailUI", intent3, 1, null);
            }
        }
    }

    public static void l(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        zk0 zk0Var = bVar.f345980a;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || al0Var.f394863g == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to mall product error, get data proto item null, dataid[%s]", zk0Var.T);
            e1.S(context, context.getString(R.string.cc8));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_product_info", bVar.f345980a.A1.f394863g.f409989m);
        if (bVar.f345984e == 1) {
            intent.putExtra("key_product_scene", 4);
        }
        oq4.l.n(context, "product", ".ui.MallProductUI", intent, 1);
    }

    public static void m(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        zk0 zk0Var = bVar.f345980a;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || al0Var.f394864h == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to tv error, get data proto item null, dataid[%s]", zk0Var.T);
            e1.S(context, context.getString(R.string.cc8));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_TV_getProductInfoScene", 3);
        intent.putExtra("key_TV_xml", bVar.f345980a.A1.f394864h.f398294m);
        if (bVar.f345984e == 1) {
            intent.putExtra("key_is_favorite_item", true);
            intent.putExtra("key_favorite_local_id", bVar.f345981b.field_localId);
            intent.putExtra("key_can_delete_favorite_item", false);
        }
        oq4.l.n(context, "shake", ".ui.TVInfoUI", intent, 1);
    }

    public static void n(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        zk0 zk0Var = bVar.f345980a;
        if (zk0Var.A1 == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to friend card error, get data proto item null, dataid[%s]", zk0Var.T);
            e1.S(context, context.getString(R.string.cc8));
            return;
        }
        b8 b8VarP3 = ((com.tencent.mm.storage.k8) n8.b().v()).P3(zk0Var.f416081f);
        if (b2.E(b8VarP3.f183259a)) {
            if (!com.tencent.mm.sdk.platformtools.i9.SessionOa.k(context, null)) {
                return;
            }
            d3 d3VarN = ((o3) n8.b().r()).n(b8VarP3.f183259a, true);
            if (((l44.a0) n0.c(l44.a0.class)).isTeenMode()) {
                int iD3 = ((l44.a0) n0.c(l44.a0.class)).D3();
                boolean zE4 = d3.E4(b8VarP3.f183259a);
                if (iD3 == 0 && !d3VarN.u2()) {
                    ((l44.a0) n0.c(l44.a0.class)).b8(context);
                    ((vj.w6) j1.s(vj.w6.class)).r3(zE4 ? 2 : 1, b8VarP3.f183259a, b8VarP3.f183260b);
                    return;
                } else if (iD3 == 2) {
                    ((l44.a0) n0.c(l44.a0.class)).b8(context);
                    ((vj.w6) j1.s(vj.w6.class)).r3(zE4 ? 2 : 1, b8VarP3.f183259a, b8VarP3.f183260b);
                    return;
                }
            }
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", b8VarP3.f183259a);
        intent.putExtra("Contact_Alias", b8VarP3.f183261c);
        intent.putExtra("Contact_Nick", b8VarP3.f183260b);
        intent.putExtra("Contact_QuanPin", b8VarP3.f183262d);
        intent.putExtra("Contact_PyInitial", b8VarP3.f183263e);
        intent.putExtra("Contact_Uin", b8VarP3.f183268j);
        intent.putExtra("Contact_Mobile_MD5", b8VarP3.f183266h);
        intent.putExtra("Contact_full_Mobile_MD5", b8VarP3.f183267i);
        intent.putExtra("Contact_QQNick", b8VarP3.g());
        intent.putExtra("User_From_Fmessage", false);
        intent.putExtra("Contact_Scene", b8VarP3.f183265g);
        intent.putExtra("Contact_FMessageCard", true);
        intent.putExtra("Contact_RemarkName", b8VarP3.f183270l);
        intent.putExtra("Contact_VUser_Info_Flag", b8VarP3.f183275q);
        intent.putExtra("Contact_VUser_Info", b8VarP3.f183276r);
        intent.putExtra("Contact_BrandIconURL", b8VarP3.f183277s);
        intent.putExtra("Contact_Province", b8VarP3.f());
        intent.putExtra("Contact_City", b8VarP3.b());
        intent.putExtra("Contact_Sex", b8VarP3.f183273o);
        intent.putExtra("Contact_Signature", b8VarP3.f183274p);
        intent.putExtra("Contact_ShowUserName", false);
        intent.putExtra("Contact_KSnsIFlag", 0);
        nVar.H(context, intent);
        oq4.l.n(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
        pq4.a.a(b8VarP3.f183265g);
    }

    public static void o(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        mx0.y yVar = (mx0.y) n0.c(mx0.y.class);
        String str = bVar.f345980a.f416081f;
        ((t1) yVar).getClass();
        nx0.j0 j0VarA = nx0.n0.a(str);
        if (j0VarA == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to kefu card error, desc: %s", bVar.f345980a.f416081f);
            e1.S(context, context.getString(R.string.cc8));
            return;
        }
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        openIMKefuStartConversationRequest.f68085d = context;
        openIMKefuStartConversationRequest.f68087f = 2;
        openIMKefuStartConversationRequest.f68089h = mx0.f0.a(2);
        openIMKefuStartConversationRequest.f68100v = true;
        openIMKefuStartConversationRequest.f68096r = true;
        openIMKefuStartConversationRequest.f68098t = true;
        openIMKefuStartConversationRequest.f68094p = true;
        openIMKefuStartConversationRequest.f68095q = context.getString(R.string.hez);
        k4 k4Var = new k4();
        openIMKefuStartConversationRequest.f68090i = k4Var;
        k4Var.f402869f = j0VarA.f315056g;
        k4Var.f402871h = j0VarA.f315050a;
        openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
        ((ox0.y1) ((mx0.z) n0.c(mx0.z.class))).da(openIMKefuStartConversationRequest);
    }

    public static void p(n nVar, Context context, rh3.b bVar) {
        nVar.getClass();
        if (context == null) {
            return;
        }
        int i16 = bVar.f345984e;
        if (i16 != 0) {
            if (i16 == 1) {
                m2.j("MicroMsg.OtherViewWrapper", "goToRecordForFav", null);
                zk0 zk0Var = bVar.f345980a;
                if (zk0Var.Q1 == null || zk0Var.f416102p2 == null) {
                    return;
                }
                Intent intent = new Intent(context, (Class<?>) FavSubRecordDetailUI.class);
                intent.putExtra("key_detail_info_id", bVar.f345981b.field_localId);
                intent.putExtra("from_scene", bVar.f345985f);
                intent.putExtra("record_xml", bVar.f345980a.Q1);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToRecordForFav", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToRecordForFav", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            return;
        }
        String str = bVar.f345980a.Q1;
        if (str != null) {
            s95 s95VarA = g2.A(str);
            if (s95VarA == null || s95VarA.f409737h == null) {
                m2.j("MicroMsg.OtherViewWrapper", "goToRecordForMsgHistory", null);
                Intent intent2 = new Intent(context, (Class<?>) RecordMsgDetailUI.class);
                intent2.putExtra("message_id", bVar.f345982c);
                intent2.putExtra("message_talker", bVar.f345990k);
                intent2.putExtra("record_xml", bVar.f345980a.Q1);
                intent2.putExtra("record_nest", true);
                intent2.putExtra("from_scene", nVar.f146337i);
                nVar.H(context, intent2);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToRecordForMsgHistory", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper", "goToRecordForMsgHistory", "(Landroid/content/Context;Lcom/tencent/mm/plugin/record/ui/recordData/RecordData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            String str3 = bVar.f345983d;
            if (str3 == null || str3.isEmpty()) {
                str3 = bVar.f345980a.Q1;
            }
            if (str3 == null) {
                m2.e("MicroMsg.OtherViewWrapper", "goToRecordForNote, noteXml is null or empty.", null);
                return;
            }
            m2.j("MicroMsg.OtherViewWrapper", "goToRecordForNote, noteXml: ".concat(str3), null);
            OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
            un unVar = openNoteFromSessionEvent.f51947g;
            unVar.f214266c = context;
            unVar.f214264a = bVar.f345982c;
            unVar.f214269f = bVar.f345990k;
            unVar.f214267d = bVar.f345986g == 2;
            unVar.f214265b = str3;
            unVar.f214270g = 6;
            openNoteFromSessionEvent.e();
        }
    }

    public static void q(n nVar, Context context, rh3.b bVar) {
        al0 al0Var;
        wk0 wk0Var;
        String stringExtra;
        String stringExtra2;
        Intent intent;
        nVar.getClass();
        if (context == null || (al0Var = bVar.f345980a.A1) == null || (wk0Var = al0Var.f394875v) == null) {
            return;
        }
        int i16 = nVar.f146335g;
        String str = nVar.f146336h;
        w0 w0Var = new w0();
        w0Var.f275967k = 1096;
        bl0 bl0Var = al0Var.f394860d;
        if (bl0Var != null) {
            w0Var.f275968l = bl0Var.f395664f;
        }
        w0Var.f275950a = wk0Var.f413500d;
        w0Var.f275960f = wk0Var.f413505i;
        w0Var.f275954c = wk0Var.f413502f;
        int intExtra = -1;
        w0Var.f275956d = -1;
        w0Var.f275952b = wk0Var.f413501e;
        w0Var.P = i16;
        if (i16 != -1 && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(w0Var.f275968l)) {
                w0Var.f275968l += ":";
            }
            w0Var.f275968l += i16 + ":" + str;
        }
        int i17 = 2;
        if (!(context instanceof Activity) || (intent = ((Activity) context).getIntent()) == null) {
            stringExtra = null;
            stringExtra2 = null;
        } else {
            intExtra = intent.getIntExtra("preChatTYPE", 2);
            stringExtra = intent.getStringExtra("preUsername");
            stringExtra2 = intent.getStringExtra("preChatName");
        }
        if (intExtra == 1) {
            i17 = 1;
        } else if (intExtra != 2) {
            i17 = intExtra != 15 ? 0 : 5;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 6;
        appBrandLaunchReferrer.f72898h = wk0Var.f413510q;
        w0Var.f275969m = i17;
        w0Var.f275970n = String.format("%s:%s", stringExtra, stringExtra2);
        w0Var.f275975s = appBrandLaunchReferrer;
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
    }

    public static void r(n nVar, Context context, rh3.b bVar) {
        hl0 hl0Var;
        nVar.getClass();
        zk0 zk0Var = bVar.f345980a;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (hl0Var = al0Var.H) == null) {
            m2.s("MicroMsg.OtherViewWrapper", "go to liteapp error, get data proto item null, dataid[%s]", zk0Var.T);
            e1.S(context, context.getString(R.string.ccb));
            return;
        }
        d0 d0Var = new d0();
        d0Var.f266620a = hl0Var.f400874q;
        d0Var.f266621b = hl0Var.f400872o;
        d0Var.f266622c = hl0Var.f400873p;
        d0Var.f266623d = Boolean.valueOf(hl0Var.f400876s);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = bVar.f345986g == 1 ? LiteAppOpenScene.SINGLECHAT : LiteAppOpenScene.GROUPCHAT;
        d0Var.f266644y = liteAppReferrerInfo;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).de(context, d0Var, new q(nVar, d0Var));
    }

    public static void s(final n nVar, final i8 i8Var, final ln2 ln2Var, final di5.l lVar) {
        nVar.getClass();
        final String string = ln2Var.getString(0);
        if (string == null || string.isEmpty()) {
            m2.e("MicroMsg.OtherViewWrapper", "share item finderUserName not set", null);
            lVar.invoke(ln2Var);
        } else {
            ((t0) t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.n$$a
                @Override // java.lang.Runnable
                public final void run() {
                    n nVar2 = this.f146343d;
                    nVar2.getClass();
                    d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(i8Var.V0(), true);
                    int i16 = (d3VarN == null || !d3VarN.o2()) ? 0 : 2;
                    s00.a1 a1Var = (s00.a1) n0.c(s00.a1.class);
                    r rVar = new r(nVar2, ln2Var, lVar);
                    ((z5) a1Var).getClass();
                    String anchorUsername = string;
                    kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
                    kotlinx.coroutines.l.d(h2.f293122d, null, null, new s5(rVar, anchorUsername, i16, null), 3, null);
                }
            });
        }
    }

    public static void t(Context context, i8 i8Var, wm2 wm2Var) {
        Intent intent = new Intent();
        intent.putExtra("key_topic_title", wm2Var.getString(0));
        intent.putExtra("key_topic_type", wm2Var.getInteger(1));
        if (wm2Var.getInteger(1) == 4) {
            intent.putExtra("KEY_FOLLOW_ID", wm2Var.getString(5));
        } else if (wm2Var.getInteger(1) == 7 && ((po0) wm2Var.getCustom(6)) != null) {
            intent.putExtra("key_activity_name", ((po0) wm2Var.getCustom(6)).getString(1));
            intent.putExtra("key_activity_id", ah0.v.Y(((po0) wm2Var.getCustom(6)).getString(0)));
            intent.putExtra("key_nick_name", ((po0) wm2Var.getCustom(6)).getString(2));
            intent.putExtra("key_cover_url", wm2Var.getString(2));
            intent.putExtra("key_display_mask", ((po0) wm2Var.getCustom(6)).getLong(4));
        }
        a72 a72Var = new a72();
        if (((rm2) wm2Var.getCustom(4)) != null) {
            a72Var.set(5, ((rm2) wm2Var.getCustom(4)).getString(0));
            a72Var.set(0, Float.valueOf(((rm2) wm2Var.getCustom(4)).getFloat(1)));
            a72Var.set(1, Float.valueOf(((rm2) wm2Var.getCustom(4)).getFloat(2)));
            try {
                intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
            } catch (IOException unused) {
                m2.e("MicroMsg.OtherViewWrapper", "location toByteArray exception", null);
            }
        }
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_from_user", i8Var.V0());
        intent.putExtra("key_report_scene", d3.E4(i8Var.V0()) ? 2 : 1);
        intent.putExtra("KEY_TAB_TYPE", 6);
        if (d3.E4(i8Var.V0())) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
        }
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        int i16 = wm2Var.getInteger(1) != 7 ? 22 : 59;
        intent.putExtra("key_activity_profile_src_type", "3");
        ((w6) ((f5) n0.c(f5.class))).Rb(d3.E4(i8Var.V0()) ? 3 : 2, 2, i16, intent);
        ((f5) n0.c(f5.class)).getClass();
        a1.f11528a.k(context, intent, 4);
    }

    public static void u(Context context, m52 m52Var) {
        if (m52Var == null) {
            m2.e("MicroMsg.OtherViewWrapper", "goToFinderThemeLive: error, shareObject is null", null);
            return;
        }
        String string = m52Var.getString(3);
        if (x8.K0(string)) {
            m2.e("MicroMsg.OtherViewWrapper", "goToFinderThemeLive: error, themeId is empty", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("KEY_SHARE_TYPE", 4);
        ((v00.s) ((bc.n) n0.c(bc.n.class))).fa(context, intent, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void v(android.content.Context r7, com.tencent.mm.storage.i8 r8, wq4.wm2 r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.viewWrappers.n.v(android.content.Context, com.tencent.mm.storage.i8, wq4.wm2):void");
    }

    public static void w(Context context, i8 i8Var, tm2 tm2Var) {
        if (rn0.q.u(i8Var.X1()) == null || tm2Var == null || x8.K0(tm2Var.getString(0))) {
            return;
        }
        Intent intent = new Intent();
        if (d3.E4(i8Var.V0())) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
            intent.putExtra("report_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
            intent.putExtra("report_scene", 1);
        }
        ((w6) ((f5) n0.c(f5.class))).Rb(d3.E4(i8Var.V0()) ? 3 : 2, 3, 32, intent);
        intent.putExtra("key_enter_profile_type", 4);
        intent.putExtra("key_from_comment_scene", 11);
        intent.putExtra("from_user", i8Var.V0());
        intent.putExtra("finder_username", tm2Var.getString(0));
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_user_name", tm2Var.getString(1));
        intent.putExtra("key_finder_teen_mode_user_id", tm2Var.getString(0));
        ((f5) n0.c(f5.class)).getClass();
        a1.f11528a.t(context, intent);
    }

    public final void A(TextView textView, TextView textView2, ImageView imageView, zk0 zk0Var) {
        ln2 ln2Var;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (ln2Var = al0Var.F) == null) {
            return;
        }
        String string = a3.f181960a.getString(R.string.cd6, ln2Var.getString(2));
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        textView.setVisibility(0);
        textView2.setVisibility(8);
        if (x8.K0(ln2Var.getString(1))) {
            return;
        }
        fj0.e eVar = fj0.e.f229621a;
        fj0.a aVar = fj0.e.f229622b;
        String string2 = ln2Var.getString(1);
        ij0.f fVar = this.f146338j;
        fVar.f270468b = true;
        fVar.f270467a = true;
        aVar.c(string2, imageView, fVar.a());
    }

    public final void B(TextView textView, TextView textView2, TextView textView3, zk0 zk0Var) {
        al0 al0Var;
        al0 al0Var2;
        lm0 lm0Var = (zk0Var == null || (al0Var2 = zk0Var.A1) == null) ? null : al0Var2.f394862f;
        String str = lm0Var != null ? lm0Var.f404218d : "";
        if (x8.K0(str) && zk0Var != null) {
            str = zk0Var.f416077d;
        }
        if (x8.K0(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
        textView2.setVisibility(8);
        String strM = lm0Var != null ? x8.M(lm0Var.f404222h) : "";
        bl0 bl0Var = (zk0Var == null || (al0Var = zk0Var.A1) == null) ? null : al0Var.f394860d;
        if (bl0Var != null) {
            if (!x8.K0(bl0Var.f395678w)) {
                String strC = C(textView3.getContext(), bl0Var.f395678w);
                strM = strC != null ? strC : "";
            } else if (!x8.K0(bl0Var.B)) {
                d3 d3VarN = ((o3) n8.b().r()).n(bl0Var.B, true);
                if (d3VarN == null || !d3VarN.h1().equals(bl0Var.B)) {
                    ((nt0.w6) x7.a()).a(bl0Var.B, "", null);
                } else {
                    strM = d3VarN.l2();
                }
            }
            if (x8.K0(strM) || strM.equals(bl0Var.B)) {
                strM = x8.M(bl0Var.f395680y);
            }
        }
        if (x8.K0(strM)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(strM);
            textView3.setVisibility(0);
        }
    }

    public String C(Context context, String str) {
        return ((cs.c) ((i0) n0.c(i0.class))).Ca(context, str);
    }

    public String D(d2 d2Var) {
        if (!x8.K0(this.f146336h)) {
            return this.f146336h;
        }
        if (d2Var == null) {
            return null;
        }
        return d2Var.field_id + "";
    }

    public vc0 E() {
        return 1 == this.f146337i ? vc0.TingScene_Fav : vc0.TingScene_ChatHistory;
    }

    public final void F(int i16, Intent intent, zk0 zk0Var, Context context, String str, String str2, boolean z16) {
        intent.putExtra("key_detail_fav_path", str);
        intent.putExtra("key_detail_fav_thumb_path", str2);
        intent.putExtra("key_detail_fav_video_duration", zk0Var.f416120y);
        intent.putExtra("key_detail_statExtStr", zk0Var.I1);
        intent.putExtra("key_detail_is_data_exist", z16);
        intent.putExtra("key_detail_msg_uuid", zk0Var.f416086h2);
        boolean z17 = false;
        if ((((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigMediaGalleryUIFav()) == 1) && i16 == 1) {
            G(intent, zk0Var, context, f25.a.class);
            return;
        }
        oy1.e eVar = (oy1.e) ((iw1.e0) n0.c(iw1.e0.class));
        if (eVar.Ta(new RepairerConfigMediaGalleryUIRecord()) == 1 && eVar.Ta(new RepairerConfigNewRecordDetail()) == 1) {
            z17 = true;
        }
        if (z17 && i16 == 0) {
            G(intent, zk0Var, context, h25.h.class);
        } else {
            o1.D0(context, ".ui.detail.FavoriteVideoPlayUI", intent, 1, null);
        }
    }

    public final void G(Intent intent, zk0 zk0Var, Context context, Class cls) throws ClassNotFoundException {
        kl0 kl0Var;
        al0 al0Var = zk0Var.A1;
        jl0 jl0Var = al0Var.f394876w;
        if (jl0Var == null) {
            jl0Var = al0Var.f394877x;
        }
        if (jl0Var != null && (kl0Var = jl0Var.f402513q) != null) {
            intent.putExtra("img_gallery_width", kl0Var.f403221f).putExtra("img_gallery_height", jl0Var.f402513q.f403222g).putExtra("img_gallery_left", jl0Var.f402513q.f403219d).putExtra("img_gallery_top", jl0Var.f402513q.f403220e);
        }
        d05.j0.a(intent, cls);
        o1.D0(context, "com.tencent.mm.ui.media.MediaGalleryContainerUI", intent, 1, null);
    }

    public final void H(Context context, Intent intent) {
        Intent intent2;
        if (!(context instanceof Activity) || (intent2 = ((Activity) context).getIntent()) == null) {
            return;
        }
        intent.putExtra("prePublishId", intent2.getStringExtra("prePublishId"));
        intent.putExtra("preUsername", intent2.getStringExtra("preUsername"));
        intent.putExtra("preChatName", intent2.getStringExtra("preChatName"));
        intent.putExtra("preChatTYPE", intent2.getIntExtra("preChatTYPE", 0));
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public View a(Context context) {
        View viewInflate = View.inflate(context, R.layout.f45393cd0, null);
        this.f146329a = is4.a.b(context, 75);
        this.f146341m.alive();
        this.f146342n.alive();
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x06a3  */
    @Override // com.tencent.mm.plugin.record.ui.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r30, int r31, rh3.b r32, java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 3594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.viewWrappers.n.b(android.view.View, int, rh3.b, java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void destroy() {
        this.f146330b = null;
        this.f146331c = null;
        this.f146341m.dead();
        this.f146342n.dead();
        this.f146332d = false;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void pause() {
    }

    public final void x(TextView textView, TextView textView2, MMImageView mMImageView, zk0 zk0Var) {
        om2 om2Var;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (om2Var = al0Var.f394859J) == null) {
            return;
        }
        String str = zk0Var.f416077d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView2.setVisibility(8);
        if (x8.K0(om2Var.getString(3))) {
            return;
        }
        fj0.e eVar = fj0.e.f229621a;
        fj0.a aVar = fj0.e.f229622b;
        String string = om2Var.getString(3);
        ij0.f fVar = this.f146338j;
        fVar.f270468b = true;
        fVar.f270467a = true;
        aVar.c(string, mMImageView, fVar.a());
    }

    public final void y(TextView textView, TextView textView2, MMImageView mMImageView, zk0 zk0Var) {
        m52 m52Var;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (m52Var = al0Var.I) == null) {
            return;
        }
        String str = zk0Var.f416077d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView2.setVisibility(8);
        if (x8.K0(m52Var.getString(2))) {
            return;
        }
        fj0.e eVar = fj0.e.f229621a;
        fj0.a aVar = fj0.e.f229622b;
        String string = m52Var.getString(2);
        ij0.f fVar = this.f146338j;
        fVar.f270468b = true;
        fVar.f270467a = true;
        aVar.c(string, mMImageView, fVar.a());
    }

    public final void z(TextView textView, TextView textView2, MMImageView mMImageView, zk0 zk0Var) {
        tm2 tm2Var;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (tm2Var = al0Var.A) == null) {
            return;
        }
        String str = zk0Var.f416077d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView2.setVisibility(8);
        if (x8.K0(tm2Var.getString(2))) {
            return;
        }
        fj0.e eVar = fj0.e.f229621a;
        fj0.a aVar = fj0.e.f229622b;
        String string = tm2Var.getString(2);
        ij0.f fVar = this.f146338j;
        fVar.f270468b = true;
        fVar.f270467a = true;
        aVar.c(string, mMImageView, fVar.a());
    }
}
