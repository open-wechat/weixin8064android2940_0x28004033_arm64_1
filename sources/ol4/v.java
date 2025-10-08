package ol4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.ui;
import dl.hq;
import gf5.vc0;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import nt0.x1;
import oh3.g2;
import org.xml.sax.SAXException;
import p53.u0;
import pz4.i0;
import rg0.j1;
import sn0.g0;
import tw4.e1;
import vz1.d2;
import wq4.al0;
import wq4.bl0;
import wq4.ql0;
import wq4.rl0;
import wq4.s95;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class v extends h {
    public static final HashMap M = new HashMap();
    public boolean A;
    public String B;
    public String G;
    public String K;

    /* renamed from: u */
    public String f320605u;

    /* renamed from: v */
    public String f320606v;

    /* renamed from: w */
    public Long f320607w;

    /* renamed from: z */
    public boolean f320610z;

    /* renamed from: x */
    public long f320608x = -1;

    /* renamed from: y */
    public int f320609y = 0;
    public s95 C = null;
    public int D = 0;
    public int E = 0;
    public boolean F = false;
    public vl0 H = new vl0();
    public byte[] I = null;

    /* renamed from: J */
    public String f320604J = "";
    public String L = null;

    public v() {
        this.f320559f.clear();
        rj.j jVar = o1.f95621a;
    }

    @Override // ol4.h
    public boolean a(Context context, String str) {
        pl4.o oVar;
        if (str == null || str.isEmpty() || (oVar = (pl4.o) ((LinkedHashMap) this.f320561h).get(str)) == null || oVar.f328382n.M == null) {
            return false;
        }
        return ((fn.e) ((iz4.e) n0.c(iz4.e.class))).Fa(context, this.f320607w.longValue(), oVar.f328382n.M);
    }

    @Override // ol4.h
    public void c(zk0 zk0Var) {
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 8;
        hqVar.f213062c = zk0Var;
        hqVar.f213063d = this.f320607w.longValue();
        hqVar.f213070k = "";
        recordOperationEvent.e();
    }

    @Override // ol4.h
    public void d(zk0 zk0Var, String str) {
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 8;
        hqVar.f213062c = zk0Var;
        hqVar.f213063d = this.f320607w.longValue();
        hqVar.f213070k = str;
        recordOperationEvent.e();
    }

    @Override // ol4.h
    public String e(zk0 zk0Var) {
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 1;
        hqVar.f213062c = zk0Var;
        hqVar.f213063d = this.f320607w.longValue();
        recordOperationEvent.e();
        return recordOperationEvent.f52013h.f213179b;
    }

    @Override // ol4.h
    public String h() {
        i8 i8VarCh;
        if (this.L == null) {
            String str = "";
            if (this.f320607w.longValue() != -1 && (i8VarCh = g0.ch(this.B, this.f320607w.longValue())) != null) {
                str = i8VarCh.P0() + "";
            }
            this.L = str;
        }
        return this.L;
    }

    @Override // ol4.h
    public String i() {
        return this.f320606v;
    }

    @Override // ol4.h
    public String j(zk0 zk0Var) {
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 1;
        hqVar.f213062c = zk0Var;
        hqVar.f213063d = this.f320607w.longValue();
        recordOperationEvent.e();
        return recordOperationEvent.f52013h.f213180c;
    }

    @Override // ol4.h
    public void k(Context context, String str) throws SAXException, IOException {
        Intent intent = new Intent();
        intent.putExtra("message_id", this.f320607w);
        intent.putExtra("message_talker", this.B);
        intent.putExtra("record_xml", this.f320605u);
        Map map = this.f320561h;
        intent.putExtra("record_data_id", ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a);
        zk0 zk0VarN = g2.n(this.f320605u, ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a);
        String str2 = this.B;
        Long l16 = this.f320607w;
        if (vz1.o1.l0(vc0.TingScene_Chat, zk0VarN, g2.t(zk0VarN, str2, l16 != null ? l16.longValue() : 0L, 1))) {
            m2.j("MicroMsg.WNNoteMsgProcess", "goToFile playLocalFile by ting", null);
        } else {
            oq4.l.j(a3.f181960a, "record", ".ui.RecordMsgFileUI", intent, null);
        }
    }

    @Override // ol4.h
    public void l(Context context, String str) {
        if (tl4.m.f365662a.a()) {
            q(context, str);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("message_id", this.f320607w);
        intent.putExtra("message_talker", this.B);
        intent.putExtra("record_data_id", ((pl4.o) ((LinkedHashMap) this.f320561h).get(str)).f328355a);
        intent.putExtra("record_xml", this.f320605u);
        intent.putExtra("from_scene", 1);
        oq4.l.j(a3.f181960a, "record", ".ui.RecordMsgImageUI", intent, null);
    }

    @Override // ol4.h
    public void m(Context context, String str) {
        bl0 bl0Var;
        String strC;
        Map map = this.f320561h;
        zk0 zk0Var = ((pl4.o) ((LinkedHashMap) map).get(str)).f328382n;
        al0 al0Var = zk0Var.A1;
        if (al0Var != null) {
            al0Var.getClass();
            bl0Var = zk0Var.A1.f394860d;
        } else {
            bl0Var = null;
        }
        if (bl0Var == null) {
            strC = null;
        } else if (x8.K0(bl0Var.f395670o)) {
            u0 u0Var = (u0) n0.c(u0.class);
            String str2 = bl0Var.f395664f;
            ((o53.a) u0Var).getClass();
            strC = x1.c(str2);
        } else {
            u0 u0Var2 = (u0) n0.c(u0.class);
            String str3 = bl0Var.f395670o;
            ((o53.a) u0Var2).getClass();
            strC = x1.c(str3);
        }
        pl4.s sVar = (pl4.s) ((LinkedHashMap) map).get(str);
        if (sVar == null) {
            Context context2 = a3.f181960a;
            e1.S(context2, context2.getString(R.string.cc9));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 12);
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
        intent.putExtra("kisUsername", strC);
        intent.putExtra("kwebmap_from_to", true);
        intent.putExtra("KFavLocSigleView", true);
        intent.putExtra("kFavCanDel", false);
        intent.putExtra("kFavCanRemark", false);
        oq4.l.j(a3.f181960a, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    @Override // ol4.h
    public boolean n(Context context, String str) {
        if (!tl4.m.f365662a.a()) {
            return false;
        }
        q(context, str);
        return true;
    }

    public final void q(Context context, String str) {
        byte[] byteArray;
        Intent intentPutExtra = new Intent().addFlags(536870912).putExtra("message_id", this.f320607w).putExtra("message_talker", this.B);
        Map map = this.f320561h;
        Intent intentPutExtra2 = intentPutExtra.putExtra("record_data_id", ((pl4.o) ((LinkedHashMap) map).get(str)).f328355a).putExtra("record_xml", this.f320605u).putExtra("from_scene", 1);
        ql0 ql0Var = new ql0();
        for (pl4.o oVar : ((LinkedHashMap) map).values()) {
            if (oVar instanceof pl4.k) {
                pl4.k kVar = (pl4.k) oVar;
                rl0 rl0Var = new rl0();
                rl0Var.f409148d = kVar.f328386r;
                rl0Var.f409149e = kVar.f328369s;
                rl0Var.f409150f = kVar.f328370t;
                rl0Var.f409151g = kVar.f328355a;
                rl0Var.f409152h = kVar.f328382n.f416086h2;
                rl0Var.f409153i = 4;
                ql0Var.f408379d.add(rl0Var);
            }
        }
        try {
            byteArray = ql0Var.toByteArray();
        } catch (Throwable th6) {
            m2.n("MicroMsg.WNNoteMsgProcess", th6, "to bytes err", new Object[0]);
            byteArray = null;
        }
        Intent intentPutExtra3 = intentPutExtra2.putExtra("KEY_MEDIA_FAV_PREVIEW_DATA", byteArray);
        if (context instanceof Activity) {
            oq4.l.n((Activity) context, "record", ".ui.RecordMsgImageUI", intentPutExtra3, 1);
        } else {
            oq4.l.j(a3.f181960a, "record", ".ui.RecordMsgImageUI", intentPutExtra3, null);
        }
    }

    public void r(Context context, t tVar) {
        i8 i8VarCh;
        LinkedList linkedList;
        m2.j("MicroMsg.WNNoteMsgProcess", "setupWNNoteData, openData: " + tVar, null);
        d2 d2VarJ0 = vz1.o1.j0(tVar.f320591c);
        this.f320605u = tVar.f320591c;
        this.f320606v = d2VarJ0 == null ? "" : d2.O0(d2VarJ0);
        this.f320607w = tVar.f320590b;
        this.B = tVar.f320594f;
        this.f320608x = System.currentTimeMillis();
        this.f320609y = tVar.f320597i;
        this.K = tVar.f320598j;
        this.f320610z = tVar.f320592d;
        this.A = tVar.f320593e;
        this.B = tVar.f320594f;
        this.D = tVar.f320595g;
        this.E = tVar.f320596h;
        this.H = tVar.f320599k;
        Bundle bundle = tVar.f320600l;
        if (bundle != null) {
            this.I = bundle.getByteArray("key_multi_task_common_info");
        }
        String str = tVar.f320591c;
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 0;
        hqVar.f213061b = str;
        recordOperationEvent.e();
        s95 s95Var = recordOperationEvent.f52013h.f213178a;
        this.C = s95Var;
        if (s95Var != null && (linkedList = s95Var.f409735f) != null && linkedList.size() > 1) {
            RecordOperationEvent recordOperationEvent2 = new RecordOperationEvent();
            hq hqVar2 = recordOperationEvent2.f52012g;
            hqVar2.f213060a = 9;
            hqVar2.f213062c = (zk0) this.C.f409735f.get(0);
            hqVar2.f213063d = this.f320607w.longValue();
            recordOperationEvent2.e();
            this.F = recordOperationEvent2.f52013h.f213181d;
        }
        s95 s95Var2 = this.C;
        if (s95Var2 == null || s95Var2.f409737h == null) {
            this.G = null;
        } else {
            this.G = this.C.f409737h.f404199d + ";" + this.C.f409737h.f404200e + ";" + this.C.f409738i;
        }
        if (this.f320607w.longValue() != -1 && (i8VarCh = g0.ch(this.B, this.f320607w.longValue())) != null) {
            this.f320604J = i0.a(i8VarCh);
        }
        int i16 = tVar.f320589a;
        int i17 = i16 == 10 ? 5 : 1;
        Intent intent = new Intent();
        intent.putExtra("note_fav_scene", i16);
        intent.putExtra("note_open_from_scene", i17);
        intent.putExtra("edit_status", this.f320564n);
        intent.putExtra("note_msgid", this.f320607w);
        intent.putExtra("SecurityMsgUsername", this.K);
        intent.putExtra("note_msgtalker", this.B);
        intent.putExtra("Retr_Security_Msg_Id", this.f320607w);
        intent.putExtra("Retr_Security_Msg_Talker", this.B);
        intent.putExtra("note_fav_localid", this.f320608x);
        intent.putExtra("SecurityPreviewType", this.f320609y);
        intent.putExtra("record_show_share", this.f320610z);
        intent.putExtra("show_share", this.f320610z);
        intent.putExtra("show_jump_chat", this.A);
        intent.putExtra("talker", this.B);
        intent.putExtra("fav_note_xml", this.f320605u);
        intent.putExtra("fav_note_out_of_date", this.F);
        intent.putExtra("fav_note_scroll_to_position", this.D);
        intent.putExtra("fav_note_scroll_to_offset", this.E);
        intent.putExtra("fav_note_blacklist_file_md5s", this.f320604J);
        if (!x8.K0(this.G)) {
            intent.putExtra("fav_note_link_source_info", this.G);
        }
        intent.putExtra("key_detail_fav_scene", this.H.f412605d);
        intent.putExtra("key_detail_fav_sub_scene", this.H.f412606e);
        intent.putExtra("key_detail_fav_index", this.H.f412607f);
        intent.putExtra("key_multi_task_common_info", this.I);
        ui.d(NoteEditorUI.class, 0);
        oq4.l.j(context, "wenote", ".ui.nativenote.NoteEditorUI", intent, null);
        j1.e().j(new u(this, tVar, d2VarJ0));
    }

    public void s(String str, Long l16, String str2, boolean z16, Context context, int i16, int i17, vl0 vl0Var, Bundle bundle) {
        t tVar = new t();
        tVar.f320589a = vl0Var.f412605d;
        tVar.f320590b = l16;
        tVar.f320594f = str2;
        tVar.f320591c = str;
        tVar.f320592d = z16;
        tVar.f320595g = i16;
        tVar.f320596h = i17;
        tVar.f320597i = 0;
        tVar.f320599k = vl0Var;
        tVar.f320600l = bundle;
        r(context, tVar);
    }
}
