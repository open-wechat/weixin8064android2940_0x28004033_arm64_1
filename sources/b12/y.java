package b12;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.plugin.fav.ui.detail.FavoriteFileDetailUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import dl.un;
import dl.zl;
import gf5.vc0;
import iw1.d0;
import iw1.e0;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import vz1.d2;
import vz1.j2;
import vz1.m2;
import vz1.o1;
import vz1.u2;
import vz1.v2;
import vz1.y2;
import w02.x0;
import wq4.al0;
import wq4.bm0;
import wq4.cl0;
import wq4.gl0;
import wq4.hl0;
import wq4.jl0;
import wq4.ll0;
import wq4.lm0;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;
import xp4.h1;

/* loaded from: classes7.dex */
public abstract class y {
    public static void a(bm0 bm0Var, Intent intent) {
        intent.putExtra("geta8key_scene", 14);
        if (bm0Var != null) {
            intent.putExtra("geta8key_username", m2.b(bm0Var));
            intent.putExtra("msgUsername", bm0Var.f395705f);
            intent.putExtra("serverMsgID", bm0Var.f395715s);
        }
    }

    public static String b(hl0 hl0Var) {
        if (hl0Var == null) {
            return "";
        }
        if (!hl0Var.f400878u.isEmpty()) {
            gl0 gl0Var = (gl0) hl0Var.f400878u.getLast();
            if (!x8.K0(gl0Var.f400018f)) {
                return gl0Var.f400018f;
            }
        }
        return hl0Var.f400872o;
    }

    public static String c(d2 d2Var) {
        tl0 tl0Var = d2Var.field_favProto;
        if (tl0Var == null) {
            return null;
        }
        lm0 lm0Var = tl0Var.f410842m;
        if (lm0Var != null && !x8.K0(lm0Var.f404224m)) {
            return d2Var.field_favProto.f410842m.f404224m;
        }
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList == null || linkedList.size() != 1) {
            return null;
        }
        return ((zk0) linkedList.get(0)).f416085h;
    }

    public static void d(Context context, d2 d2Var, boolean z16, vl0 vl0Var) throws NoSuchAlgorithmException, ClassNotFoundException {
        zk0 zk0VarG = o1.G(d2Var);
        if (zk0VarG != null) {
            vc0 vc0Var = vc0.TingScene_Fav;
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            if (o1.l0(vc0Var, zk0VarG, o1.x(zk0VarG))) {
                return;
            }
        }
        if (vl0Var != null && vl0Var.f412611m == 1) {
            Intent intent = new Intent();
            intent.putExtra("key_detail_info_id", d2Var.field_localId);
            intent.putExtra("show_share", z16);
            if (x8.K0(d2Var.f387302x1)) {
                intent.putExtra("key_detail_open_way", 1);
            } else {
                intent.putExtra("key_detail_data_id", d2Var.f387302x1);
                intent.putExtra("key_detail_open_way", 2);
            }
            n(vl0Var, intent);
            j2.b("FavoriteFileDetailUI", vl0Var.f412608g);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            o1.C0(context, ".ui.detail.FavoriteFileDetailUI", intent, null);
            return;
        }
        if (vl0Var != null && vl0Var.f412611m == 2) {
            bs.v vVar = (bs.v) n0.c(bs.v.class);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            ((as.a) vVar).ma((Activity) context, o1.x(zk0VarG), zk0VarG.K, 2);
            return;
        }
        if (o1.d0(zk0VarG)) {
            if (y1.c(o1.x(zk0VarG))) {
                e(context, d2Var, vl0Var);
                return;
            }
            String strValueOf = d2Var != null ? String.valueOf(d2Var.field_id) : null;
            mx2.i iVar = (mx2.i) n0.c(mx2.i.class);
            v20.e eVar = (v20.e) n0.c(v20.e.class);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            iVar.B9(((u20.e) eVar).da(zk0VarG, strValueOf, null, o1.x(zk0VarG)));
            if (!FavoriteFileDetailUI.W6(zk0VarG)) {
                bs.v vVar2 = (bs.v) n0.c(bs.v.class);
                ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
                String strX = o1.x(zk0VarG);
                String str = zk0VarG.K;
                String str2 = zk0VarG.f416077d;
                ((as.a) vVar2).getClass();
                if (!com.tencent.mm.pluginsdk.ui.tools.f.l(0L, "", false, strX, str, str2, 2, null, true)) {
                    return;
                }
            }
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_detail_info_id", d2Var.field_localId);
        intent2.putExtra("key_detail_data_id", zk0VarG.T);
        intent2.putExtra("show_share", z16);
        n(vl0Var, intent2);
        j2.b("FavoriteFileDetailUI", vl0Var.f412608g);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(context, ".ui.detail.FavoriteFileDetailUI", intent2, null);
    }

    public static void e(Context context, d2 d2Var, vl0 vl0Var) throws ClassNotFoundException {
        Intent intent = new Intent();
        m(d2Var, vl0Var, intent);
        j2.b("FavoriteImgDetailUI", vl0Var.f412608g);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(context, ".ui.detail.FavoriteImgDetailUI", intent, null);
    }

    public static void f(Context context, d2 d2Var, boolean z16, vl0 vl0Var) {
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", d2Var.field_localId);
        intent.putExtra("show_share", z16);
        intent.putExtra("prePublishId", "msgrecord_detail");
        intent.putExtra("preChatTYPE", 15);
        n(vl0Var, intent);
        j2.b("FavRecordDetailUI", vl0Var.f412608g);
        oq4.l.j(context, "record", ".ui.FavRecordDetailUI", intent, null);
    }

    public static void g(Context context, d2 d2Var, vl0 vl0Var) throws ClassNotFoundException {
        y2.b(u2.PlayIcon, d2Var);
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", d2Var.field_localId);
        n(vl0Var, intent);
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(context, ".ui.detail.FavoriteSightDetailUI", intent, null);
    }

    public static void h(Context context, d2 d2Var, vl0 vl0Var) throws ClassNotFoundException {
        boolean z16;
        jl0 jl0Var;
        zk0 zk0VarG = o1.G(d2Var);
        cl0 cl0Var = zk0VarG.F1;
        boolean z17 = false;
        if (cl0Var == null || x8.K0(cl0Var.f396531d)) {
            z16 = false;
        } else {
            y2.b(u2.EnterCompleteVideo, d2Var);
            String strU = o1.U(zk0VarG);
            Intent intent = new Intent();
            intent.putExtra("KFromTimeLine", false);
            intent.putExtra("KStremVideoUrl", cl0Var.f396531d);
            intent.putExtra("StreamWording", cl0Var.f396533f);
            intent.putExtra("StremWebUrl", cl0Var.f396534g);
            intent.putExtra("KThumUrl", cl0Var.f396536i);
            intent.putExtra("KSta_StremVideoAduxInfo", cl0Var.f396537m);
            intent.putExtra("KSta_StremVideoPublishId", cl0Var.f396538n);
            intent.putExtra("KSta_SourceType", 2);
            intent.putExtra("KSta_Scene", v2.Fav.f387454d);
            intent.putExtra("KSta_FromUserName", d2Var.field_fromUser);
            intent.putExtra("KSta_FavID", d2Var.field_id);
            intent.putExtra("KSta_SnsStatExtStr", zk0VarG.I1);
            intent.putExtra("KBlockFav", true);
            intent.putExtra("KMediaId", "fakeid_" + d2Var.field_id);
            intent.putExtra("KThumbPath", strU);
            intent.putExtra("KMediaVideoTime", cl0Var.f396532e);
            intent.putExtra("KMediaTitle", cl0Var.f396535h);
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
                oq4.l.j(context, "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavItemLogic", "use new stream video play UI", null);
            } else {
                oq4.l.j(context, "sns", ".ui.VideoAdPlayerUI", intent, null);
            }
            z16 = true;
        }
        if (z16) {
            return;
        }
        al0 al0Var = zk0VarG.A1;
        if (al0Var == null || (jl0Var = al0Var.f394877x) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavItemLogic", "handleMpVideoItem favMpMsgItem is null", null);
        } else {
            x0.l(context, jl0Var, zk0VarG, false);
            z17 = true;
        }
        if (z17) {
            return;
        }
        if (!x8.K0(zk0VarG.M) && zk0VarG.R > 0) {
            Intent intent2 = new Intent();
            m(d2Var, vl0Var, intent2);
            j2.b("FavoriteSightDetailUI", vl0Var.f412608g);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
            o1.C0(context, ".ui.detail.FavoriteSightDetailUI", intent2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavItemLogic", "full md5[%s], fullsize[%d], start use url", zk0VarG.M, Long.valueOf(zk0VarG.R));
        String str = o1.G(d2Var).A;
        if (x8.K0(str)) {
            str = o1.G(d2Var).E;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavItemLogic", "onClick video url null, return", null);
            g(context, d2Var, vl0Var);
            return;
        }
        Intent intent3 = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("key_snsad_statextstr", zk0VarG.I1);
        bundle.putLong("favlocalid", d2Var.field_localId);
        intent3.putExtra("jsapiargs", bundle);
        intent3.putExtra("rawUrl", str);
        intent3.putExtra("is_favorite_item", true);
        intent3.putExtra("fav_local_id", d2Var.field_localId);
        a(d2Var.field_favProto.f410836d, intent3);
        intent3.putExtra("key_enable_teen_mode_check", true);
        intent3.putExtra("key_enable_fts_quick", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
    }

    public static void i(Context context, long j16, String str, int i16, d2 d2Var, boolean z16, vl0 vl0Var) {
        tl0 tl0Var;
        LinkedList linkedList;
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavItemLogic", "click WNNoteItem, handleWNNoteItem, msgLocalId: " + j16 + ", favScene: " + i16, null);
        if (j16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavItemLogic", "handleClickNoteFromChatting, msgLocalId: " + j16 + ", favScene: " + i16, null);
            OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
            un unVar = openNoteFromSessionEvent.f51947g;
            unVar.f214266c = context;
            unVar.f214264a = j16;
            unVar.f214269f = str;
            unVar.f214267d = false;
            unVar.f214265b = d2Var.field_xml;
            unVar.f214270g = i16;
            unVar.f214272i = 0;
            openNoteFromSessionEvent.e();
        } else {
            NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
            notifyWNNoteOperationEvent.f51900g.field_localId = d2Var.field_localId;
            if (!x8.K0(d2Var.f387302x1) && (tl0Var = d2Var.field_favProto) != null && (linkedList = tl0Var.f410838f) != null && linkedList.size() > 0) {
                Iterator it = d2Var.field_favProto.f410838f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z17 = false;
                        break;
                    } else if (x8.D0(((zk0) it.next()).T, d2Var.f387302x1)) {
                        z17 = true;
                        break;
                    } else {
                        notifyWNNoteOperationEvent.f51900g.f214751c++;
                    }
                }
                zl zlVar = notifyWNNoteOperationEvent.f51900g;
                int i17 = zlVar.f214751c;
                if (!z17) {
                    zlVar.f214751c = 0;
                } else if (d2Var.field_type == 18) {
                    zlVar.f214751c = i17 - 1;
                }
            }
            if (d2Var.field_localId == -1) {
                notifyWNNoteOperationEvent.f51900g.f214759k = 4;
            } else {
                notifyWNNoteOperationEvent.f51900g.f214750b = d2Var.field_xml;
            }
            notifyWNNoteOperationEvent.f51900g.f214752d = context;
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
        j2.b("NoteEditorUI", vl0Var.f412608g);
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x059f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(android.content.Context r19, vz1.d2 r20, boolean r21, wq4.vl0 r22) {
        /*
            Method dump skipped, instructions count: 1479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b12.y.j(android.content.Context, vz1.d2, boolean, wq4.vl0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:447:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(xp4.h1 r22, android.content.Context r23, vz1.d2 r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b12.y.k(xp4.h1, android.content.Context, vz1.d2):void");
    }

    public static void l(h1 h1Var, Context context, int i16, d2 d2Var, long j16, String str) {
        if (d2Var == null || context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavItemLogic", "getDisplayInfo favItemInfo is null", null);
            return;
        }
        zk0 zk0VarG = o1.G(d2Var);
        int i17 = d2Var.field_type;
        if (i17 == 1) {
            h1Var.b(new t(d2Var, context));
            return;
        }
        if (i17 == 2) {
            h1Var.b(new x(d2Var, zk0VarG, context));
            return;
        }
        if (i17 != 4) {
            if (i17 == 5) {
                h1Var.b(new v(context, d2Var));
                return;
            }
            if (i17 == 6) {
                h1Var.b(new u(d2Var.field_favProto.f410840h, context));
                return;
            }
            if (i17 == 8) {
                h1Var.b(new s(context, d2Var));
                return;
            }
            if (i17 == 14) {
                h1Var.b(new w(context, d2Var));
                return;
            }
            if (i17 != 16) {
                if (i17 == 18) {
                    h1Var.b(new m(context, j16, str, i16, d2Var));
                    return;
                } else if (i17 == 20) {
                    h1Var.b(new n(d2Var, context));
                    return;
                } else {
                    if (i17 != 24) {
                        return;
                    }
                    h1Var.b(new p(d2Var, context));
                    return;
                }
            }
        }
        h1Var.b(new l(d2Var, context));
    }

    public static void m(d2 d2Var, vl0 vl0Var, Intent intent) {
        n(vl0Var, intent);
        intent.putExtra("key_detail_info_id", d2Var.field_localId);
        intent.putExtra("key_detail_data_id", d2Var.f387302x1);
    }

    public static void n(vl0 vl0Var, Intent intent) {
        intent.putExtra("key_detail_fav_scene", vl0Var.f412605d);
        intent.putExtra("key_detail_fav_sub_scene", vl0Var.f412606e);
        intent.putExtra("key_detail_fav_index", vl0Var.f412607f);
        intent.putExtra("key_detail_fav_query", vl0Var.f412609h);
        intent.putExtra("key_detail_fav_sessionid", vl0Var.f412608g);
        intent.putExtra("key_detail_fav_tags", vl0Var.f412610i);
    }
}
