package ol4;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ui;
import com.tencent.mm.vfs.w6;
import com.tencent.wxmm.v2helper;
import dl.ba;
import gf5.vz;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nt0.n8;
import pa0.f2;
import rd5.t0;
import tw4.e1;
import vj.j8;
import vz1.d2;
import wq4.bm0;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class o extends h implements u0 {
    public static final HashMap N = new HashMap();
    public String C;
    public String G;
    public String H;

    /* renamed from: v */
    public String f320580v;

    /* renamed from: y */
    public d2 f320583y;

    /* renamed from: u */
    public long f320579u = -1;

    /* renamed from: w */
    public String f320581w = "";

    /* renamed from: x */
    public boolean f320582x = false;

    /* renamed from: z */
    public boolean f320584z = true;
    public int A = 0;
    public int B = 0;
    public int D = 0;
    public long E = 0;
    public vl0 F = new vl0();
    public byte[] I = null;

    /* renamed from: J */
    public boolean f320578J = false;
    public String K = "";
    public String L = "";
    public String M = null;

    public o() {
        this.f320559f.clear();
        this.f320558e = null;
        this.f320564n = false;
        rj.j jVar = o1.f95621a;
        n8.e().a(v2helper.EMethodSetAgcRxOn, this);
    }

    public static void q(o oVar) {
        tl0 tl0Var;
        oVar.getClass();
        pl4.m mVar = new pl4.m();
        oVar.f320557d = mVar;
        d2 d2Var = oVar.f320583y;
        mVar.f328376b = d2Var;
        mVar.f328377c = oVar.f320579u;
        if (d2Var == null || (tl0Var = d2Var.field_favProto) == null) {
            return;
        }
        mVar.f328379e = oVar.E;
        mVar.f328375a = tl0Var.f410838f;
        N.put(d2Var, mVar);
    }

    @Override // ol4.h
    public boolean a(Context context, String str) {
        return false;
    }

    @Override // ol4.h
    public void b(List list, boolean z16, int i16) {
        d2 d2Var = this.f320583y;
        if (d2Var != null) {
            d2Var.F0("MicroMsg.WNNoteFavProcess", d2.A1);
        }
        super.b(list, z16, i16);
    }

    @Override // ol4.h
    public void c(zk0 zk0Var) {
        pl4.m mVar = this.f320557d;
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 28;
        baVar.f212394e = mVar.f328376b.field_localId;
        baVar.f212395f = zk0Var;
        baVar.f212404o = "";
        baVar.f212402m = 18;
        favoriteOperationEvent.e();
    }

    @Override // ol4.h
    public void d(zk0 zk0Var, String str) {
        pl4.m mVar = this.f320557d;
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 28;
        baVar.f212394e = mVar.f328376b.field_localId;
        baVar.f212395f = zk0Var;
        baVar.f212404o = str;
        baVar.f212402m = 18;
        favoriteOperationEvent.e();
    }

    @Override // ol4.h
    public String e(zk0 zk0Var) {
        return k.c(zk0Var);
    }

    @Override // ol4.h
    public String h() {
        if (this.M == null) {
            String strValueOf = "";
            if (TextUtils.isEmpty(this.f320580v)) {
                d2 d2Var = this.f320583y;
                if (d2Var != null) {
                    strValueOf = String.valueOf(d2Var.field_id);
                }
            } else {
                SnsInfo snsInfoB = g1.b(this.f320580v);
                if (snsInfoB != null) {
                    strValueOf = String.valueOf(snsInfoB.field_snsId);
                }
            }
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = "0";
            }
            this.M = strValueOf;
        }
        return this.M;
    }

    @Override // ol4.h
    public String i() {
        return this.f320581w;
    }

    @Override // ol4.h
    public String j(zk0 zk0Var) {
        return k.e(zk0Var);
    }

    @Override // ol4.h
    public void k(Context context, String str) throws ClassNotFoundException {
        String str2;
        Map map = this.f320561h;
        pl4.u uVar = (pl4.u) ((LinkedHashMap) map).get(str);
        if (uVar != null && w6.k(uVar.f328386r)) {
            if (((f2) ((j8) n0.c(j8.class))).da(uVar.f328410u)) {
                vz vzVarAa = ((f2) ((j8) n0.c(j8.class))).aa(uVar.f328386r, uVar.f328410u, uVar.f328408s, null);
                x74.e eVar = new x74.e();
                eVar.f421297c = 1500;
                eVar.f421298d = false;
                ((f2) ((j8) n0.c(j8.class))).sa(vzVarAa, eVar);
                m2.j("MicroMsg.WNNoteFavProcess", "goToFile playLocalFile by ting", null);
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("fav_open_from_wnnote", true);
        intent.putExtra("fav_note_xml", this.f320581w);
        if (uVar != null) {
            d2 d2VarA = k.a(this.f320579u);
            if (d2VarA != null) {
                Iterator it = d2VarA.field_favProto.f410838f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str2 = ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a;
                        break;
                    }
                    zk0 zk0Var = (zk0) it.next();
                    if (!x8.K0(zk0Var.G1) && zk0Var.G1.equals(str)) {
                        str2 = zk0Var.T;
                        break;
                    }
                }
            } else {
                str2 = ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a;
            }
            intent.putExtra("key_detail_data_id", str2);
        }
        intent.putExtra("key_detail_can_delete", false);
        intent.putExtra("key_detail_info_id", this.f320579u);
        intent.putExtra("key_detail_fav_scene", this.F.f412605d);
        intent.putExtra("key_detail_fav_sub_scene", this.F.f412606e);
        intent.putExtra("key_detail_fav_index", this.F.f412607f);
        vz1.o1.D0(context, ".ui.detail.FavoriteFileDetailUI", intent, 1, null);
    }

    @Override // ol4.h
    public void l(Context context, String str) throws ClassNotFoundException {
        if (tl4.m.f365662a.a()) {
            r(context, str);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("fav_open_from_wnnote", true);
        intent.putExtra("fav_note_xml", this.f320581w);
        Map map = this.f320561h;
        if (((LinkedHashMap) map).get(str) != null) {
            intent.putExtra("key_detail_data_id", ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a);
        }
        intent.putExtra("key_detail_info_id", this.f320579u);
        intent.putExtra("key_detail_fav_scene", this.F.f412605d);
        intent.putExtra("key_detail_fav_sub_scene", this.F.f412606e);
        intent.putExtra("key_detail_fav_index", this.F.f412607f);
        vz1.o1.D0(context, ".ui.FavImgGalleryUI", intent, 1, null);
    }

    @Override // ol4.h
    public void m(Context context, String str) {
        pl4.s sVar = (pl4.s) ((LinkedHashMap) this.f320561h).get(str);
        if (sVar == null) {
            e1.S(context, a3.f181960a.getString(R.string.cc9));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("kwebmap_slat", sVar.f328400t);
        intent.putExtra("kwebmap_lng", sVar.f328401u);
        intent.putExtra("kPoiName", sVar.f328399s);
        intent.putExtra("Kwebmap_locaion", sVar.f328403w);
        double d16 = sVar.f328402v;
        if (d16 >= 0.0d) {
            intent.putExtra("kwebmap_scale", d16);
        }
        intent.putExtra("kPoiid", sVar.f328404x);
        intent.putExtra("KIsFromPoiList", sVar.f328405y);
        intent.putExtra("KPoiCategoryTips", sVar.f328406z);
        intent.putExtra("kPoiBusinessHour", sVar.A);
        intent.putExtra("KPoiPhone", sVar.B);
        intent.putExtra("KPoiPriceTips", sVar.C);
        intent.putExtra("kBuildingID", sVar.D);
        intent.putExtra("kFloorName", sVar.E);
        intent.putExtra("kisUsername", "");
        intent.putExtra("kwebmap_from_to", true);
        intent.putExtra("KFavLocSigleView", true);
        intent.putExtra("map_view_type", 12);
        intent.putExtra("kFavInfoLocalId", this.f320579u);
        intent.putExtra("kFavCanDel", false);
        intent.putExtra("kFavCanRemark", false);
        oq4.l.n(context, oa.b.LOCATION, ".ui.RedirectUI", intent, 1);
    }

    @Override // ol4.h
    public boolean n(Context context, String str) throws ClassNotFoundException {
        if (!tl4.m.f365662a.a()) {
            return false;
        }
        r(context, str);
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 426) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212405p = n1Var;
            baVar.f212390a = 31;
            favoriteOperationEvent.e();
            if (!x8.K0(favoriteOperationEvent.f51592h.f212474c) && i17 == -435) {
                m2.e("MicroMsg.WNNoteFavProcess", "wenote conflict when commit", null);
            }
            n8.e().s(v2helper.EMethodSetAgcRxOn, this);
        }
    }

    public final void r(Context context, String str) throws ClassNotFoundException {
        vz1.o1.D0(context, ".ui.gallery.FavMediaGalleryUI", new Intent().addFlags(536870912).putExtra("KEY_MEDIA_FAVID_LIST", new long[]{this.f320579u}).putExtra("KEY_MEDIA_SUPPORT_DRAG", true).putExtra("KEY_MEDIA_HIDE_GO_DETAIL", true).putExtra("key_detail_data_id", ((pl4.o) ((LinkedHashMap) this.f320561h).get(str)).f328355a).putExtra("fav_note_xml", this.f320581w).putExtra("fav_open_from_wnnote", true).putExtra("key_detail_info_id", this.f320579u).putExtra("key_detail_fav_scene", this.F.f412605d).putExtra("key_detail_fav_sub_scene", this.F.f412606e).putExtra("key_detail_fav_index", this.F.f412607f), 1, null);
    }

    public final void s(Context context, int i16) {
        Intent intent = new Intent();
        intent.putExtra("note_open_from_scene", i16);
        if (i16 == 4) {
            intent.putExtra("fav_note_thumbpath", this.G);
            intent.putExtra("fav_note_link_sns_xml", this.H);
        }
        if (this.f320582x) {
            xh1.m.b(a3.f181960a, intent, true);
        }
        intent.putExtra("edit_status", this.f320564n);
        intent.putExtra("need_save", this.f320578J);
        intent.putExtra("show_share", this.f320584z);
        intent.putExtra("note_fav_localid", this.f320579u);
        intent.putExtra("note_link_sns_localid", this.f320580v);
        intent.putExtra("note_link_sns_serverid", this.K);
        intent.putExtra("note_link_sns_username", this.L);
        intent.putExtra("fav_note_xml", this.f320581w);
        intent.putExtra("fav_note_scroll_to_position", this.A);
        intent.putExtra("fav_note_scroll_to_offset", this.B);
        intent.putExtra("fav_note_link_source_info", this.C);
        intent.putExtra("note_fav_post_scene", this.D);
        intent.putExtra("key_detail_fav_scene", this.F.f412605d);
        intent.putExtra("key_detail_fav_sub_scene", this.F.f412606e);
        intent.putExtra("key_detail_fav_index", this.F.f412607f);
        intent.putExtra("key_detail_fav_query", this.F.f412609h);
        intent.putExtra("key_detail_fav_sessionid", this.F.f412608g);
        intent.putExtra("key_detail_fav_tags", this.F.f412610i);
        intent.putExtra("key_multi_task_common_info", this.I);
        ui.d(NoteEditorUI.class, 0);
        oq4.l.j(context, "wenote", ".ui.nativenote.NoteEditorUI", intent, this.f320582x ? xh1.m.f(context) : null);
    }

    public void t(long j16, Context context, String str, Boolean bool, int i16, int i17, vl0 vl0Var, tl0 tl0Var, byte[] bArr) {
        u(j16, context, str, bool, i16, i17, vl0Var, tl0Var, bArr, false);
    }

    public void u(long j16, Context context, String str, Boolean bool, int i16, int i17, vl0 vl0Var, tl0 tl0Var, byte[] bArr, boolean z16) {
        bm0 bm0Var;
        this.f320582x = z16;
        this.f320579u = j16;
        this.f320584z = bool.booleanValue();
        this.A = i16;
        this.B = i17;
        this.F = vl0Var;
        this.I = bArr;
        d2 d2VarA = k.a(this.f320579u);
        this.f320583y = d2VarA;
        if (d2VarA != null) {
            if (this.E <= 0) {
                this.E = d2VarA.field_updateTime;
            }
            this.f320565o = d2VarA.field_favProto;
            this.f320558e = d2VarA;
        }
        if (this.D == 0 && (bm0Var = this.f320565o.f410836d) != null) {
            this.D = bm0Var.f395703d;
        }
        s(context, 2);
        ((t0) t0.f344539d).g(new n(this, tl0Var));
    }
}
