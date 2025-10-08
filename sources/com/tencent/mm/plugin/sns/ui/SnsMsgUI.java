package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsCommentUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsMsgListActionStruct;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.sns.data.SnsCmdList;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.mv5;
import wq4.nw5;
import wq4.uu5;

/* loaded from: classes4.dex */
public class SnsMsgUI extends MMActivity implements com.tencent.mm.plugin.sns.model.h0, com.tencent.mm.modelbase.u0 {

    /* renamed from: p0 */
    public static final /* synthetic */ int f157492p0 = 0;
    public ArrayList E;

    /* renamed from: J */
    public int f157493J;
    public long K;
    public int P;
    public long Q;
    public long R;

    /* renamed from: e */
    public ListView f157494e;

    /* renamed from: f */
    public bk f157495f;

    /* renamed from: g */
    public View f157496g;

    /* renamed from: i */
    public mh f157498i;

    /* renamed from: o */
    public View f157501o;

    /* renamed from: p */
    public String f157502p;

    /* renamed from: r */
    public uy3.i f157504r;

    /* renamed from: s */
    public int f157505s;

    /* renamed from: t */
    public com.tencent.mm.storage.h7 f157506t;

    /* renamed from: w */
    public com.tencent.mm.ui.widget.dialog.r3 f157509w;

    /* renamed from: x */
    public com.tencent.mm.ui.widget.dialog.r3 f157510x;

    /* renamed from: h */
    public View f157497h = null;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f157499m = com.tencent.mm.plugin.sns.model.l4.sd();

    /* renamed from: n */
    public boolean f157500n = false;

    /* renamed from: q */
    public boolean f157503q = false;

    /* renamed from: u */
    public final SnsCmdList f157507u = new SnsCmdList();

    /* renamed from: v */
    public boolean f157508v = false;

    /* renamed from: y */
    public final int[] f157511y = new int[2];

    /* renamed from: z */
    public final int f157512z = 86400;
    public final boolean A = nr3.a0.a();
    public View B = null;
    public boolean C = true;
    public boolean D = false;
    public final IListener F = new IListener<SnsCommentUpdateEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.sns.ui.SnsMsgUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1499688230;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            SnsCommentUpdateEvent snsCommentUpdateEvent = (SnsCommentUpdateEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            dl.kv kvVar = snsCommentUpdateEvent.f52144g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "msg comment update commentUniqueId: %s snsId: %s", kvVar.f213449b, kvVar.f213448a);
            int i16 = 0;
            while (true) {
                SnsMsgUI snsMsgUI = SnsMsgUI.this;
                if (i16 >= SnsMsgUI.K6(snsMsgUI).getCount()) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
                    break;
                }
                com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) SnsMsgUI.K6(snsMsgUI).getItem(i16);
                if (q1Var != null) {
                    com.tencent.mm.plugin.sns.ui.widget.n2 n2Var = com.tencent.mm.plugin.sns.ui.widget.n2.f161365d;
                    SnsMethodCalculate.markStartTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                    com.tencent.mm.plugin.sns.ui.widget.n2 n2Var2 = com.tencent.mm.plugin.sns.ui.widget.n2.f161365d;
                    String strJ = n2Var2.j(n2Var2.r(q1Var));
                    if (strJ == null) {
                        strJ = "";
                    }
                    SnsMethodCalculate.markEndTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                    if (strJ.equals(snsCommentUpdateEvent.f52144g.f213449b)) {
                        SnsMsgUI.K6(snsMsgUI).notifyDataSetChanged();
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
                        break;
                    }
                }
                i16++;
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            return false;
        }
    };
    public final View.OnClickListener G = new rj(this);
    public long H = 0;
    public long I = 0;
    public final tw4.t4 L = new kj(this);
    public final ht4.o0 M = new pj(this);
    public final Runnable N = new qj(this);
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public int V = 0;
    public final HashMap W = new HashMap();
    public final HashMap X = new HashMap();
    public final HashMap Y = new HashMap();
    public boolean Z = false;

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsMsgUI$1 */
    public class AnonymousClass1 extends IListener<SnsCommentUpdateEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1499688230;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            SnsCommentUpdateEvent snsCommentUpdateEvent = (SnsCommentUpdateEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            dl.kv kvVar = snsCommentUpdateEvent.f52144g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "msg comment update commentUniqueId: %s snsId: %s", kvVar.f213449b, kvVar.f213448a);
            int i16 = 0;
            while (true) {
                SnsMsgUI snsMsgUI = SnsMsgUI.this;
                if (i16 >= SnsMsgUI.K6(snsMsgUI).getCount()) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
                    break;
                }
                com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) SnsMsgUI.K6(snsMsgUI).getItem(i16);
                if (q1Var != null) {
                    com.tencent.mm.plugin.sns.ui.widget.n2 n2Var = com.tencent.mm.plugin.sns.ui.widget.n2.f161365d;
                    SnsMethodCalculate.markStartTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                    com.tencent.mm.plugin.sns.ui.widget.n2 n2Var2 = com.tencent.mm.plugin.sns.ui.widget.n2.f161365d;
                    String strJ = n2Var2.j(n2Var2.r(q1Var));
                    if (strJ == null) {
                        strJ = "";
                    }
                    SnsMethodCalculate.markEndTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                    if (strJ.equals(snsCommentUpdateEvent.f52144g.f213449b)) {
                        SnsMsgUI.K6(snsMsgUI).notifyDataSetChanged();
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
                        break;
                    }
                }
                i16++;
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$1");
            return false;
        }
    }

    public static /* synthetic */ bk K6(SnsMsgUI snsMsgUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        bk bkVar = snsMsgUI.f157495f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return bkVar;
    }

    public static /* synthetic */ int[] L6(SnsMsgUI snsMsgUI) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        int[] iArr = snsMsgUI.f157511y;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return iArr;
    }

    public static void M6(SnsMsgUI snsMsgUI, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        snsMsgUI.getClass();
        SnsMethodCalculate.markStartTimeMs("remindImp", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        nw5 nw5Var = new nw5();
        nw5Var.f406099d = z16 ? 1 : 0;
        com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(snsMsgUI.K, 12, nw5Var);
        rg0.j1.i();
        if (rg0.j1.n().f345592b.h(q2Var, 0)) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = snsMsgUI.f157509w;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(snsMsgUI, snsMsgUI.getString(R.string.yv), snsMsgUI.getString(R.string.hbx), true, true, new mj(snsMsgUI, q2Var));
            snsMsgUI.f157509w = r3VarP;
            r3VarP.show();
            SnsMethodCalculate.markEndTimeMs("remindImp", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("remindImp", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public static /* synthetic */ View.OnClickListener N6(SnsMsgUI snsMsgUI) {
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        View.OnClickListener onClickListener = snsMsgUI.G;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return onClickListener;
    }

    public static /* synthetic */ HashMap O6(SnsMsgUI snsMsgUI) {
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        HashMap map = snsMsgUI.Y;
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return map;
    }

    public static /* synthetic */ com.tencent.mm.storage.h7 P6(SnsMsgUI snsMsgUI) {
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.storage.h7 h7Var = snsMsgUI.f157506t;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return h7Var;
    }

    public static /* synthetic */ String Q6(SnsMsgUI snsMsgUI, com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        String strX6 = snsMsgUI.X6(q1Var);
        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return strX6;
    }

    public static SnsInfo R6(SnsMsgUI snsMsgUI, com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        AdSnsInfo adSnsInfoX0;
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        snsMsgUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsInfo snsInfoConvertToSnsInfo = null;
        if (q1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        } else {
            try {
                SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(q1Var.field_snsID);
                snsInfoConvertToSnsInfo = (snsInfoE1 != null || (adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(q1Var.field_snsID)) == null) ? snsInfoE1 : adSnsInfoX0.convertToSnsInfo();
                SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return snsInfoConvertToSnsInfo;
    }

    public static void S6(SnsMsgUI snsMsgUI, com.tencent.mm.plugin.sns.storage.q1 q1Var) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        snsMsgUI.getClass();
        SnsMethodCalculate.markStartTimeMs("goToCommentDetailWithCheck", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (snsMsgUI.W6(q1Var).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "goToCommentDetailWithCheck: can check later", null);
            snsMsgUI.c7(q1Var);
        } else {
            snsMsgUI.h7(q1Var, true, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "goToCommentDetailWithCheck: try doScene NetSceneSnsObjectDetial", null);
        }
        SnsMethodCalculate.markEndTimeMs("goToCommentDetailWithCheck", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public static void T6(SnsMsgUI snsMsgUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        snsMsgUI.getClass();
        SnsMethodCalculate.markStartTimeMs("delMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.plugin.sns.model.l4.Qb().delete(i16);
        snsMsgUI.f157495f.onNotifyChange(null, null);
        SnsMethodCalculate.markEndTimeMs("delMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public void U6() {
        SnsMethodCalculate.markStartTimeMs("addRightOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        addTextOptionMenu(0, getString(R.string.sl), new tj(this));
        SnsMethodCalculate.markEndTimeMs("addRightOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public bk V6() {
        SnsMethodCalculate.markStartTimeMs("createSnsMsgAdapter", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        bk bkVar = new bk(this, this, new com.tencent.mm.plugin.sns.storage.q1());
        SnsMethodCalculate.markEndTimeMs("createSnsMsgAdapter", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return bkVar;
    }

    public final Boolean W6(com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("enableCheckVisibilityOnLaterPage", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        boolean z16 = true;
        boolean z17 = nt0.kc.e() - q1Var.field_createTime < this.f157512z;
        if (!z17) {
            z16 = com.tencent.mm.plugin.sns.model.l4.ic().e1(q1Var.field_snsID) != null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "enableCheckVisibilityOnLaterPage: [%b], timeInLimit=[%b]", Boolean.valueOf(z16), Boolean.valueOf(z17));
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("enableCheckVisibilityOnLaterPage", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return boolValueOf;
    }

    public final String X6(com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("genFeedId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        long j16 = q1Var.field_parentID;
        String strT0 = j16 == 0 ? pw3.x0.t0(q1Var.field_snsID) : pw3.x0.t0(j16);
        SnsMethodCalculate.markEndTimeMs("genFeedId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return strT0;
    }

    public int Y6() {
        SnsMethodCalculate.markStartTimeMs("getBackGroundColorResource", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("getBackGroundColorResource", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return R.color.zy;
    }

    public List Z6() {
        SnsMethodCalculate.markStartTimeMs("getKeysWithForbidValue", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        ArrayList arrayList = new ArrayList();
        bk bkVar = this.f157495f;
        if (bkVar == null || !((HashMap) bkVar.f158163v).isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getKeysWithForbidValue", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            return arrayList;
        }
        for (Map.Entry entry : ((HashMap) this.f157495f.f158163v).entrySet()) {
            if (entry != null && ((Integer) entry.getValue()).intValue() == 2) {
                arrayList.add((String) entry.getKey());
            }
        }
        SnsMethodCalculate.markEndTimeMs("getKeysWithForbidValue", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return arrayList;
    }

    public int a7() {
        SnsMethodCalculate.markStartTimeMs("getListFooterLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("getListFooterLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return R.layout.css;
    }

    public int b7() {
        SnsMethodCalculate.markStartTimeMs("getMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("getMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return R.string.jcy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void c7(com.tencent.mm.plugin.sns.storage.q1 q1Var) throws ClassNotFoundException {
        String str;
        int i16;
        ?? r36;
        String str2;
        SnsMethodCalculate.markStartTimeMs("goToCommentDetail", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        long j16 = q1Var.field_snsID;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "goToCommentDetail: comment field_type:%d", Integer.valueOf(q1Var.field_type));
        int i17 = q1Var.field_type;
        com.tencent.mm.plugin.sns.ui.widget.o2 o2Var = com.tencent.mm.plugin.sns.ui.widget.o2.f161372a;
        HashMap map = this.Y;
        if (i17 == 1) {
            this.S++;
            uu5 uu5Var = (uu5) map.get(Integer.valueOf(q1Var.S));
            if (uu5Var != null) {
                str = "goToCommentDetail";
                o2Var.j("view_clk", X6(q1Var), 1, -1, uu5Var.f411975p, "");
                r36 = 1;
            } else {
                str = "goToCommentDetail";
                r36 = 1;
            }
        } else {
            str = "goToCommentDetail";
            if (i17 == 2) {
                mv5 mv5VarP = com.tencent.mm.plugin.sns.ui.widget.n2.p(q1Var);
                if (com.tencent.mm.plugin.sns.ui.widget.n2.b(mv5VarP)) {
                    i16 = 1;
                    this.U++;
                } else {
                    i16 = 1;
                    if (com.tencent.mm.plugin.sns.ui.widget.n2.d(mv5VarP)) {
                        this.V++;
                    }
                }
                this.T += i16;
                r36 = i16;
                o2Var.j("view_clk", X6(q1Var), 2, mv5VarP.f405222y, mv5VarP.f405210m, mv5VarP.f405208h);
            } else {
                r36 = 1;
            }
        }
        HashMap map2 = this.X;
        if (map2.containsKey(Integer.valueOf(q1Var.S))) {
            map2.put(Integer.valueOf(q1Var.S), Integer.valueOf(((Integer) map2.get(Integer.valueOf(q1Var.S))).intValue() + r36));
        } else {
            map2.put(Integer.valueOf(q1Var.S), Integer.valueOf((int) r36));
        }
        uu5 uu5Var2 = (uu5) map.get(Integer.valueOf(q1Var.S));
        kx3.b.f294493a.f("view_clk", X6(q1Var), q1Var, (uu5Var2 != null && kx3.g.I() && kx3.g.i(Integer.valueOf(uu5Var2.f411984y))) ? false : r36);
        SnsMethodCalculate.markStartTimeMs("isSnsDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
        boolean z16 = (q1Var.field_commentflag & 2) > 0 ? r36 : false;
        SnsMethodCalculate.markEndTimeMs("isSnsDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "skip goToCommentDetail, comment.isSnsDelFlag", null);
            this.f157495f.B(String.valueOf(j16));
        }
        Intent intent = new Intent();
        intent.putExtra("INTENT_COMMENT_TYPE", q1Var.field_type);
        int i18 = q1Var.field_type;
        if (i18 == 3 || i18 == 5) {
            intent.setClass(this, SnsStrangerCommentDetailUI.class);
            intent.putExtra("INTENT_TALKER", q1Var.field_talker);
            try {
                intent.putExtra("INTENT_SOURCE", ((uu5) new uu5().parseFrom(q1Var.field_curActionBuf)).f411971i);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsMsgUI", e16, "", new Object[0]);
            }
        } else {
            intent.putExtra("intent_show_bless_bubble", i18 == 22 ? r36 : false);
            intent.setClass(this, SnsCommentDetailUI.class);
        }
        int i19 = q1Var.field_type;
        if (i19 != 7 && i19 != 8 && i19 != 16) {
            intent.putExtra("INTENT_SNSID", com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", j16));
            str2 = str;
        } else {
            if (!com.tencent.mm.sdk.platformtools.i9.MomentAds.k(getContext(), null)) {
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                return;
            }
            str2 = str;
            intent.putExtra("INTENT_SNSID", com.tencent.mm.plugin.sns.storage.r2.j("ad_table_", j16));
            SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().g1(com.tencent.mm.plugin.sns.storage.r2.j("ad_table_", j16));
            if (snsInfoG1 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "sns id " + j16 + "was not exist!", null);
                if (q1Var.field_type == 16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 2);
                }
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                return;
            }
            int iQ = rg0.j1.u().d().q(14, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "current client version %s, [%s, %s]", Integer.valueOf(iQ), Integer.valueOf(snsInfoG1.getAdXml().clientMinVersion), Integer.valueOf(snsInfoG1.getAdXml().clientMaxVersion));
            if (iQ < snsInfoG1.getAdXml().clientMinVersion || (snsInfoG1.getAdXml().clientMaxVersion > 0 && iQ > snsInfoG1.getAdXml().clientMaxVersion)) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(snsInfoG1.getAdXml().compatibleUrl)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsMsgUI", "compatible jump url is null!", null);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", snsInfoG1.getAdXml().compatibleUrl);
                    intent2.putExtra("showShare", false);
                    intent2.putExtra("show_bottom", false);
                    intent2.putExtra("needRedirect", false);
                    intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent2, this);
                }
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                return;
            }
        }
        int i26 = q1Var.field_type;
        if (i26 == 2 || i26 == 8 || i26 == 16) {
            intent.putExtra("INTENT_FROMSUI", (boolean) r36);
            intent.putExtra("INTENT_FROMSUI_COMMENTID", q1Var.field_commentSvrID);
        }
        if (this.f157495f.w(String.valueOf(q1Var.field_snsID))) {
            intent.putExtra("INTENT_COMMENT_forbid_access", (boolean) r36);
        }
        intent.putExtra("intent_content_enable_show_access_view", (boolean) r36);
        startActivityForResult(intent, (int) r36);
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public boolean d7() {
        SnsMethodCalculate.markStartTimeMs("isAllMsgFooter", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("isAllMsgFooter", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            onBackPressed();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return zDispatchKeyEvent;
    }

    public boolean e7() {
        SnsMethodCalculate.markStartTimeMs("isAlwaysEnableOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("isAlwaysEnableOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return false;
    }

    public boolean f7() {
        SnsMethodCalculate.markStartTimeMs("isEnableUpdateToReadOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("isEnableUpdateToReadOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return true;
    }

    public void g7() {
        int iT;
        SnsMethodCalculate.markStartTimeMs("onListFooterClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0) {
            if (this.C) {
                com.tencent.mm.plugin.sns.model.l4.Qb().X1();
            }
            this.D = true;
            iT = !this.f157495f.H() ? 1 : 0;
        } else {
            iT = this.f157495f.t();
        }
        this.f157495f.onNotifyChange(null, null);
        if (!this.f157508v) {
            if (this.f157496g.getParent() != null) {
                this.f157494e.removeFooterView(this.f157496g);
            }
            if (this.f157497h.getParent() == null && iT > 0) {
                this.f157494e.addFooterView(this.f157497h);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "add mLoadingFooterView", null);
            }
        }
        this.f157508v = true;
        View view = this.f157496g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "onListFooterClick", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "onListFooterClick", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onListFooterClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        SnsMethodCalculate.markStartTimeMs("getCustomBounceId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("getCustomBounceId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return R.id.n_c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        return R.layout.csu;
    }

    public final void h7(com.tencent.mm.plugin.sns.storage.q1 q1Var, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("requestCheckVisibility", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        long j16 = q1Var.field_snsID;
        com.tencent.mm.plugin.sns.model.p2 p2Var = new com.tencent.mm.plugin.sns.model.p2(j16);
        p2Var.f154810g = true;
        p2Var.f154811h = q1Var;
        p2Var.f154812i = z17;
        if (z16) {
            this.f157510x = tw4.e1.P(this, "", getContext().getResources().getString(R.string.ggc), true, true, new lj(this, p2Var));
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(p2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "requestCheckVisibility: feedId=%s, showLoading=%b, fromPhotoClick:%b", Long.valueOf(j16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        SnsMethodCalculate.markEndTimeMs("requestCheckVisibility", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public void i7() {
        SnsMethodCalculate.markStartTimeMs("setBackBtnListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        setBackBtn(new uj(this));
        SnsMethodCalculate.markEndTimeMs("setBackBtnListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        setMMTitle(b7());
        U6();
        setBackGroundColorResource(Y6());
        this.f157498i = new mh(this);
        this.f157501o = findViewById(R.id.n_a);
        this.f157494e = (ListView) findViewById(R.id.n_c);
        k7();
        this.f157496g = com.tencent.mm.ui.ad.b(this).inflate(a7(), (ViewGroup) null);
        this.f157497h = com.tencent.mm.ui.ad.b(this).inflate(R.layout.byg, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "autoLoad " + this.f157508v, null);
        if (!this.f157508v || d7()) {
            this.f157494e.addFooterView(this.f157496g);
        } else {
            this.f157494e.addFooterView(this.f157497h);
        }
        this.f157495f = V6();
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    this.f157495f.B(str);
                }
            }
        }
        bk bkVar = this.f157495f;
        uy3.h hVar = new uy3.h(this);
        bkVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setUnreadCommentFetchCallback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bkVar.f158162u = hVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "setUnreadCommentFetchCallback null:%b", false);
        SnsMethodCalculate.markEndTimeMs("setUnreadCommentFetchCallback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bk bkVar2 = this.f157495f;
        vj vjVar = new vj(this);
        bkVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("setGetViewPositionCallback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bkVar2.f158160s = vjVar;
        SnsMethodCalculate.markEndTimeMs("setGetViewPositionCallback", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bk bkVar3 = this.f157495f;
        wj wjVar = new wj(this);
        bkVar3.getClass();
        SnsMethodCalculate.markStartTimeMs("setPerformItemClickListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bkVar3.f158159r = wjVar;
        SnsMethodCalculate.markEndTimeMs("setPerformItemClickListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bk bkVar4 = this.f157495f;
        xj xjVar = new xj(this);
        bkVar4.getClass();
        SnsMethodCalculate.markStartTimeMs("setOnItemDelListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bkVar4.f158161t = xjVar;
        SnsMethodCalculate.markEndTimeMs("setOnItemDelListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bk bkVar5 = this.f157495f;
        bkVar5.f196428h = new yj(this);
        this.f157494e.setAdapter((ListAdapter) bkVar5);
        this.f157494e.setOnItemClickListener(new zj(this));
        LayoutInflater.from(this);
        new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        new tw4.g4(this);
        new tw4.g4(this);
        this.f157494e.setOnTouchListener(new hj(this));
        this.f157494e.setOnItemLongClickListener(new ij(this));
        this.f157494e.setOnScrollListener(new jj(this));
        if (d7() || this.f157495f.getCount() != 0) {
            this.f157494e.setVisibility(0);
            View view = this.f157501o;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(true);
        } else {
            this.f157494e.setVisibility(8);
            View view2 = this.f157501o;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(e7());
        }
        if (!d7() && ((this.f157495f.H() && com.tencent.mm.plugin.sns.model.l4.Qb().r1() == 0) || com.tencent.mm.plugin.sns.model.l4.Qb().r1() == com.tencent.mm.plugin.sns.model.l4.Qb().R0(false))) {
            View view3 = this.f157496g;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f157495f.H() && this.f157508v) {
            this.f157494e.removeFooterView(this.f157497h);
        }
        i7();
        if (this.f157495f.H() && this.f157508v) {
            this.f157494e.removeFooterView(this.f157497h);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public void j7() {
        SnsMethodCalculate.markStartTimeMs("setEmptyViewForClearMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        this.f157494e.setVisibility(8);
        View view = this.f157501o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "setEmptyViewForClearMsg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsMsgUI", "setEmptyViewForClearMsg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.Z = true;
        enableOptionMenu(e7());
        SnsMethodCalculate.markEndTimeMs("setEmptyViewForClearMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    public void k7() {
        SnsMethodCalculate.markStartTimeMs("setMsgListBackground", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        this.f157494e.setBackground(null);
        SnsMethodCalculate.markEndTimeMs("setMsgListBackground", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            return;
        }
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("result_forbid_access", false);
            long longExtra = intent.getLongExtra("result_access_sns_id", 0L);
            String strValueOf = String.valueOf(longExtra);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strValueOf) && longExtra != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onActivityResult: need forbid:%b, snsId:%s", Boolean.valueOf(booleanExtra), strValueOf);
                if (booleanExtra) {
                    this.f157495f.B(strValueOf);
                } else {
                    bk bkVar = this.f157495f;
                    bkVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("markSnsIdEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                    ((HashMap) bkVar.f158163v).put(strValueOf, 1);
                    SnsMethodCalculate.markEndTimeMs("markSnsIdEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                }
            }
            boolean booleanExtra2 = intent.getBooleanExtra("result_finish", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onActivityResult: isFinish=[%b]", Boolean.valueOf(booleanExtra2));
            if (booleanExtra2) {
                finish();
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                return;
            }
        }
        if (intent != null) {
            this.f157507u.a(intent.getIntExtra("sns_gallery_op_id", 0));
        }
        if (intent != null) {
            ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("sns_msg_forbid_access_snsid_list");
            this.E = stringArrayListExtra;
            if (stringArrayListExtra != null) {
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(next)) {
                        this.f157495f.B(next);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onBackPressed", null);
        if (this.C && com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        Intent intent = new Intent();
        intent.putExtra("sns_cmd_list", this.f157507u);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onCreate", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(210, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(683, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(218, this);
        this.f157502p = nt0.w1.s();
        this.f157506t = com.tencent.mm.plugin.sns.model.l4.Ta();
        this.f157503q = getIntent().getBooleanExtra("sns_msg_force_show_all", false);
        this.C = getIntent().getBooleanExtra("sns_msg_can_update_to_read", true);
        this.E = getIntent().getStringArrayListExtra("sns_msg_forbid_access_snsid_list");
        this.D = false;
        if (this.f157503q) {
            this.f157508v = true;
        }
        com.tencent.mm.plugin.sns.model.l4.Qb().add(this.M);
        setActionbarColor(getActionbarColor());
        initView();
        this.Q = System.currentTimeMillis();
        this.P = getIntent().getIntExtra("sns_msg_comment_list_scene", 0);
        if (com.tencent.mm.ui.oj.y()) {
            com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
            r1VarQb.getClass();
            SnsMethodCalculate.markStartTimeMs("setHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            r1VarQb.f156382e = true;
            SnsMethodCalculate.markEndTimeMs("setHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            com.tencent.mm.plugin.sns.model.c3.L();
        }
        this.F.alive();
        SnsMethodCalculate.markStartTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarActionReporter", "setEntranceType >> 2", null);
        gx3.x0.f256934b = 2;
        SnsMethodCalculate.markEndTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String strS = nt0.w1.s();
        String str = String.format("%s", Long.valueOf(nt0.kc.a() / 1000));
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.N(strS, 7, "MomentsUnreadMsgStatus", str);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) this.f157495f.getItem(adapterContextMenuInfo.position);
        if (q1Var == null) {
            SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            return;
        }
        this.f157493J = q1Var.S;
        this.K = q1Var.field_snsID;
        try {
            uu5 uu5Var = (uu5) new uu5().parseFrom(q1Var.field_curActionBuf);
            if (uu5Var != null) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) this.f157506t).n(uu5Var.f411966d, true);
                String strL2 = d3VarN != null ? d3VarN.l2() : !com.tencent.mm.sdk.platformtools.x8.K0(uu5Var.f411968f) ? uu5Var.f411968f : uu5Var.f411966d;
                if (strL2 == null) {
                    strL2 = "";
                }
                contextMenu.setHeaderTitle(strL2);
                if (q1Var.field_isSilence == 0) {
                    contextMenu.add(adapterContextMenuInfo.position, 1, 1, getString(R.string.hbt));
                } else {
                    contextMenu.add(adapterContextMenuInfo.position, 2, 1, getString(R.string.hbs));
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsMsgUI", e16, "", new Object[0]);
        }
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, getString(R.string.t0));
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        HashMap map;
        HashMap map2;
        String str;
        String str2;
        long j16;
        HashMap map3;
        Iterator it;
        boolean z16;
        String str3 = "onDestroy";
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        this.R = super.getActivityBrowseTimeMs();
        if (com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0 && this.C && f7()) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.s(210, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(683, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(218, this);
        com.tencent.mm.plugin.sns.model.l4.Qb().remove(this.M);
        this.f157495f.c();
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157509w;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f157509w = null;
        }
        String str4 = "reportBrowseMsgListInfo";
        SnsMethodCalculate.markStartTimeMs("reportBrowseMsgListInfo", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuffer stringBuffer = new StringBuffer();
        HashMap map4 = this.W;
        Iterator it5 = map4.values().iterator();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            boolean zHasNext = it5.hasNext();
            map = this.Y;
            map2 = this.X;
            str = str3;
            String strReplaceAll = "";
            str2 = str4;
            if (!zHasNext) {
                break;
            }
            com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) it5.next();
            if (q1Var != null) {
                it = it5;
                j16 = jElapsedRealtime;
                SnsMethodCalculate.markStartTimeMs("hadRead", "com.tencent.mm.plugin.sns.storage.SnsComment");
                map3 = map4;
                if (q1Var.field_isRead == 1) {
                    SnsMethodCalculate.markEndTimeMs("hadRead", "com.tencent.mm.plugin.sns.storage.SnsComment");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("hadRead", "com.tencent.mm.plugin.sns.storage.SnsComment");
                    z16 = false;
                }
                if (!z16) {
                    int i19 = q1Var.field_type;
                    if (i19 == 1) {
                        i17++;
                    } else if (i19 == 2) {
                        i16++;
                    }
                }
                int i26 = i16;
                int iIntValue = map2.containsKey(Integer.valueOf(q1Var.S)) ? ((Integer) map2.get(Integer.valueOf(q1Var.S))).intValue() : 0;
                SnsMethodCalculate.markStartTimeMs("createCommentJson", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                uu5 uu5Var = (uu5) map.get(Integer.valueOf(q1Var.S));
                boolean z18 = (uu5Var != null && kx3.g.I() && kx3.g.i(Integer.valueOf(uu5Var.f411984y))) ? false : true;
                int i27 = q1Var.field_msgRelevanceType == 1 ? 1 : 0;
                lf0.g gVar = new lf0.g();
                try {
                    gVar.h("fid", X6(q1Var));
                    gVar.o("cid", q1Var.S);
                    gVar.h("usr", q1Var.field_talker);
                    gVar.o("type", q1Var.field_type);
                    gVar.o("ig", q1Var.field_isSilence);
                    gVar.o("is_expired", z18 ? 1 : 0);
                    gVar.o("is_relate", i27);
                    if (iIntValue > 0) {
                        gVar.o("click", iIntValue);
                    }
                    if (q1Var.field_type == 2) {
                        mv5 mv5VarP = com.tencent.mm.plugin.sns.ui.widget.n2.p(q1Var);
                        gVar.o("CommentType", mv5VarP.f405222y);
                        gVar.o("cmt_text_length", TextUtils.isEmpty(mv5VarP.f405208h) ? 0 : mv5VarP.f405208h.length());
                    }
                    strReplaceAll = gVar.toString().replaceAll(",", ";");
                } catch (lf0.f e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "browseJson, json error:" + e16.getMessage(), null);
                }
                SnsMethodCalculate.markEndTimeMs("createCommentJson", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(";");
                    stringBuffer.append(strReplaceAll);
                } else {
                    stringBuffer.append(strReplaceAll);
                }
                i16 = i26;
            } else {
                j16 = jElapsedRealtime;
                map3 = map4;
                it = it5;
            }
            i18++;
            str3 = str;
            str4 = str2;
            it5 = it;
            jElapsedRealtime = j16;
            map4 = map3;
        }
        long j17 = jElapsedRealtime;
        HashMap map5 = map4;
        if (this.f157504r == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "create empty stopRemindReportInfo", null);
            this.f157504r = new uy3.i(false, "");
        }
        SnsMsgListActionStruct snsMsgListActionStruct = new SnsMsgListActionStruct();
        snsMsgListActionStruct.f57710j = this.Q;
        snsMsgListActionStruct.f57704d = this.P;
        snsMsgListActionStruct.f57707g = this.R;
        snsMsgListActionStruct.f57708h = this.S;
        snsMsgListActionStruct.f57709i = this.T;
        snsMsgListActionStruct.f57716p = this.U;
        snsMsgListActionStruct.f57717q = this.V;
        snsMsgListActionStruct.f57706f = i16;
        snsMsgListActionStruct.f57705e = i17;
        uy3.i iVar = this.f157504r;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getBlockNotifyEduFlag", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        SnsMethodCalculate.markEndTimeMs("getBlockNotifyEduFlag", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        snsMsgListActionStruct.f57712l = iVar.f376924a ? 1L : 0L;
        uy3.i iVar2 = this.f157504r;
        iVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getEduTriggerFeedid", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        SnsMethodCalculate.markEndTimeMs("getEduTriggerFeedid", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindReportInfo");
        snsMsgListActionStruct.f57713m = snsMsgListActionStruct.b("EduTriggerFeedid", iVar2.f376925b, true);
        snsMsgListActionStruct.f57711k = snsMsgListActionStruct.b("BrowseJson", "[" + stringBuffer.toString() + "]", true);
        snsMsgListActionStruct.f57714n = this.Z ? 1L : 0L;
        snsMsgListActionStruct.f57715o = SnsMsgInteractionMgr.O6().booleanValue() ? 1L : 0L;
        snsMsgListActionStruct.k();
        map5.clear();
        map2.clear();
        map.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "reportBrowseMsgListInfo debugLog [%d] cost[%d]", Integer.valueOf(i18), Long.valueOf(SystemClock.elapsedRealtime() - j17));
        snsMsgListActionStruct.n();
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("setHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        r1VarQb.f156382e = false;
        SnsMethodCalculate.markEndTimeMs("setHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        this.B = null;
        this.F.dead();
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ri.m mVar;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcSNSMsgScrollEnable(), this.f157505s);
        this.f157505s = 0;
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onPause", null);
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.H = Math.max(0L, ((int) mVar.f346064e) - this.H);
        }
        this.I = com.tencent.mm.sdk.platformtools.x8.i1() > this.I ? com.tencent.mm.sdk.platformtools.x8.i1() - this.I : 1L;
        WXHardCoderJNI.getInstance().reportFPS(705, WXHardCoderJNI.getInstance().getHcSNSMsgScrollAction(), 1, this.H, this.I);
        this.H = 0L;
        this.I = 0L;
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.h();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        ri.m mVar;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        this.I = com.tencent.mm.sdk.platformtools.x8.i1();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.H = (int) mVar.f346064e;
        }
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.c();
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onResume", null);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        boolean z16;
        View view;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd:%s errtype:%s errcode:%s", n1Var, Integer.valueOf(i16), Integer.valueOf(i17));
        if (n1Var instanceof com.tencent.mm.plugin.sns.model.p2) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157510x;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f157510x = null;
            }
            if (n1Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd from NetSceneSnsObjectDetial", null);
                com.tencent.mm.plugin.sns.model.p2 p2Var = (com.tencent.mm.plugin.sns.model.p2) n1Var;
                if (p2Var.f154810g) {
                    p2Var.M();
                    if (p2Var.L(i16, i17)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd: respObject nil, forbidAccess = true", null);
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    com.tencent.mm.plugin.sns.storage.q1 q1Var = p2Var.f154811h;
                    if (q1Var != null) {
                        String strValueOf = String.valueOf(q1Var.field_snsID);
                        if (z16) {
                            this.f157495f.B(strValueOf);
                        } else {
                            bk bkVar = this.f157495f;
                            bkVar.getClass();
                            SnsMethodCalculate.markStartTimeMs("markSnsIdEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                            ((HashMap) bkVar.f158163v).put(strValueOf, 1);
                            SnsMethodCalculate.markEndTimeMs("markSnsIdEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                        }
                        if (p2Var.f154812i) {
                            View view2 = this.B;
                            if (view2 != null) {
                                Object tag = view2.getTag();
                                if (!(tag instanceof qh)) {
                                    view = null;
                                } else if (z16) {
                                    ((qh) tag).a();
                                    view = null;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd: SnsImageViewTag InValid", null);
                                } else {
                                    qh qhVar = (qh) tag;
                                    qhVar.getClass();
                                    SnsMethodCalculate.markStartTimeMs("markEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                                    qhVar.f160377e = 1;
                                    SnsMethodCalculate.markEndTimeMs("markEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
                                    view = null;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd: SnsImageViewTag enable access", null);
                                }
                                this.f157498i.d(this.B, -1, 1);
                                this.B = view;
                            }
                        } else {
                            c7(q1Var);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd: SnsComment null!!", null);
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("tryToNotify", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    if (this.f157500n) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "notifyUI failed, because notifying = true", null);
                        SnsMethodCalculate.markEndTimeMs("tryToNotify", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    } else {
                        this.f157500n = true;
                        this.f157499m.postDelayed(this.N, 500L);
                        SnsMethodCalculate.markEndTimeMs("tryToNotify", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                    }
                }
            }
        }
        if (n1Var.getType() == 218) {
            com.tencent.mm.plugin.sns.model.q2 q2Var = (com.tencent.mm.plugin.sns.model.q2) n1Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onSceneEnd opScene opType:%d", Integer.valueOf(q2Var.O()));
            if (q2Var.O() != 12) {
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                return;
            }
            if (i16 == 0 && i17 == 0) {
                this.f157495f.onNotifyChange(null, null);
                co.a.makeText(this, getString(R.string.hbw), 0).show();
            } else {
                co.a.makeText(this, getString(R.string.hbv), 0).show();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f157509w;
            if (r3Var2 != null) {
                r3Var2.dismiss();
                this.f157509w = null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        this.f157495f.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
    }
}
