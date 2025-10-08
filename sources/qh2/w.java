package qh2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveNoticeLogStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import iw1.f0;
import java.util.HashMap;
import nt0.kc;
import s00.x0;
import wk5.i0;
import yc2.n4;
import yc2.y0;
import yc2.z0;

/* loaded from: classes9.dex */
public final class w extends UIComponent {

    /* renamed from: d */
    public int f337114d;

    /* renamed from: e */
    public int f337115e;

    /* renamed from: f */
    public int f337116f;

    /* renamed from: g */
    public final HashMap f337117g;

    /* renamed from: h */
    public String f337118h;

    /* renamed from: i */
    public String f337119i;

    /* renamed from: m */
    public long f337120m;

    /* renamed from: n */
    public boolean f337121n;

    /* renamed from: o */
    public long f337122o;

    /* renamed from: p */
    public String f337123p;

    /* renamed from: q */
    public int f337124q;

    /* renamed from: r */
    public boolean f337125r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f337114d = -1;
        this.f337115e = -1;
        this.f337116f = -1;
        this.f337117g = new HashMap();
        this.f337119i = "";
        this.f337121n = true;
        this.f337123p = "";
        dc5.j[] jVarArr = dc5.j.f210113d;
        this.f337124q = 4;
        this.f337125r = true;
        this.f337124q = getIntent().getIntExtra("nearby_live_enter_source_params_key", 4);
        m2.j("NearbySquareEntranceReporterUIC", "on create, set enterSource to " + this.f337124q, null);
    }

    public final void B3(n4 action, String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.o.g(action, "action");
        FinderLiveNoticeLogStruct finderLiveNoticeLogStruct = new FinderLiveNoticeLogStruct();
        if (str == null) {
            str = "";
        }
        finderLiveNoticeLogStruct.f54359d = finderLiveNoticeLogStruct.b("FinderUsrName", str, true);
        finderLiveNoticeLogStruct.f54361f = System.currentTimeMillis();
        finderLiveNoticeLogStruct.f54362g = action.f434183d;
        String str5 = this.f337118h;
        if (str5 == null) {
            str5 = "";
        }
        finderLiveNoticeLogStruct.f54365j = finderLiveNoticeLogStruct.b("commentscene", str5, true);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderLiveNoticeLogStruct.f54366k = finderLiveNoticeLogStruct.b("contextid", strC, true);
        if (str2 == null) {
            str2 = "";
        }
        finderLiveNoticeLogStruct.f54372q = finderLiveNoticeLogStruct.b("NotificationId", str2, true);
        finderLiveNoticeLogStruct.f54378w = finderLiveNoticeLogStruct.b("chnlExtra", str3, true);
        finderLiveNoticeLogStruct.f54379x = finderLiveNoticeLogStruct.b("NoticeID", str4, true);
        finderLiveNoticeLogStruct.k();
    }

    public final void C3(String str, String str2, String str3, String str4) {
        m2.j("NearbySquareEntranceReporterUIC", "report23057 chnlExtra: " + str + " contextId: " + str2 + " eidStr: " + str3 + " eidUdfKv: " + str4, null);
        FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
        boolean z16 = x8.f182599a;
        finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
        finderBroadcastEidExposeStruct.u("");
        if (str == null) {
            str = "";
        }
        finderBroadcastEidExposeStruct.p(str);
        finderBroadcastEidExposeStruct.A("");
        finderBroadcastEidExposeStruct.y("");
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidExposeStruct.w(strYa);
        if (str2 == null) {
            str2 = "";
        }
        finderBroadcastEidExposeStruct.r(str2);
        String str5 = this.f337118h;
        if (str5 == null) {
            str5 = "";
        }
        finderBroadcastEidExposeStruct.q(str5);
        finderBroadcastEidExposeStruct.x("");
        finderBroadcastEidExposeStruct.v("");
        finderBroadcastEidExposeStruct.f53704o = finderBroadcastEidExposeStruct.b("ref_commentscene", "", true);
        if (str3 == null) {
            str3 = "";
        }
        finderBroadcastEidExposeStruct.s(str3);
        if (str4 == null) {
            str4 = "";
        }
        finderBroadcastEidExposeStruct.t(str4);
        finderBroadcastEidExposeStruct.z(((v4) ((x0) n0.c(x0.class))).Md());
        finderBroadcastEidExposeStruct.k();
    }

    public final void D3(String str, String str2, String str3) {
        m2.j("NearbySquareEntranceReporterUIC", "report23059 contextId: " + str + " eidStr: " + str2 + " eidUdfKv: " + str3, null);
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z16 = x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        finderBroadcastEidClickStruct.u("");
        finderBroadcastEidClickStruct.p("");
        finderBroadcastEidClickStruct.B("");
        finderBroadcastEidClickStruct.y("");
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidClickStruct.w(strYa);
        if (str == null) {
            str = "";
        }
        finderBroadcastEidClickStruct.r(str);
        String str4 = this.f337118h;
        if (str4 == null) {
            str4 = "";
        }
        finderBroadcastEidClickStruct.q(str4);
        finderBroadcastEidClickStruct.A("");
        finderBroadcastEidClickStruct.x("");
        finderBroadcastEidClickStruct.v("");
        if (str2 == null) {
            str2 = "";
        }
        finderBroadcastEidClickStruct.s(str2);
        if (str3 == null) {
            str3 = "";
        }
        finderBroadcastEidClickStruct.t(str3);
        finderBroadcastEidClickStruct.z(((v4) ((x0) n0.c(x0.class))).Md());
        finderBroadcastEidClickStruct.k();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z0.a(z0.f434729a, String.valueOf(getActivity().hashCode()), null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (kotlin.jvm.internal.o.b(this.f337118h, "182") && this.f337125r) {
            this.f337125r = false;
            return;
        }
        lf0.g gVar = new lf0.g();
        gVar.s("is_new_square", 1);
        gVar.s(oa.b.SOURCE, Integer.valueOf(this.f337124q));
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        finderBroadcastPageInStruct.f53709d = kc.c();
        finderBroadcastPageInStruct.r(kotlin.jvm.internal.o.b(this.f337118h, "182") ? "182" : "1001");
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastPageInStruct.f53713h = finderBroadcastPageInStruct.b("sessionid", strYa, true);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderBroadcastPageInStruct.q(strC);
        String str = this.f337118h;
        finderBroadcastPageInStruct.p(str != null ? str : "");
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastPageInStruct.s(i0.r(string, ",", ";", false));
        finderBroadcastPageInStruct.f53720o = finderBroadcastPageInStruct.b("switch_extra", ((v4) ((x0) n0.c(x0.class))).Md(), true);
        z0.f434729a.b(new y0(String.valueOf(getActivity().hashCode()), finderBroadcastPageInStruct));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f337114d = -1;
        this.f337115e = -1;
        this.f337116f = -1;
        this.f337117g = new HashMap();
        this.f337119i = "";
        this.f337121n = true;
        this.f337123p = "";
        dc5.j[] jVarArr = dc5.j.f210113d;
        this.f337124q = 4;
        this.f337125r = true;
        this.f337124q = getIntent().getIntExtra("nearby_live_enter_source_params_key", 4);
        m2.j("NearbySquareEntranceReporterUIC", "on create, set enterSource to " + this.f337124q, null);
    }
}
