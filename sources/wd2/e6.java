package wd2;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import org.json.JSONObject;
import pp2.s8;
import qb2.nc;
import wq4.a02;
import wq4.a04;
import wq4.cd2;
import wq4.jp1;
import wq4.n00;
import wq4.o15;
import wq4.rq0;
import wq4.ts3;
import wq4.u61;
import wq4.u74;
import wq4.zm0;

/* loaded from: classes3.dex */
public final class e6 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f390852d;

    /* renamed from: e, reason: collision with root package name */
    public int f390853e;

    /* renamed from: f, reason: collision with root package name */
    public int f390854f;

    /* renamed from: g, reason: collision with root package name */
    public n00 f390855g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f390856h;

    /* renamed from: i, reason: collision with root package name */
    public String f390857i;

    /* renamed from: m, reason: collision with root package name */
    public String f390858m;

    /* renamed from: n, reason: collision with root package name */
    public String f390859n;

    /* renamed from: o, reason: collision with root package name */
    public String f390860o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f390861p;

    /* renamed from: q, reason: collision with root package name */
    public int f390862q;

    /* renamed from: r, reason: collision with root package name */
    public int f390863r;

    /* renamed from: s, reason: collision with root package name */
    public String f390864s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f390852d = "FinderLiveVisitorReportUIC@" + hashCode() + '}';
        this.f390857i = "";
        this.f390858m = "";
        this.f390859n = "";
        this.f390860o = "";
        this.f390862q = -1;
        this.f390863r = -1;
        this.f390864s = "";
    }

    public final String B3(String str) {
        if (str == null) {
            return "";
        }
        if (!(this.f390864s.length() > 0)) {
            return str;
        }
        try {
            JSONObject jSONObject = str.length() == 0 ? new JSONObject() : new JSONObject(wk5.i0.r(str, ";", ",", false));
            jSONObject.put("session_type", this.f390862q);
            jSONObject.put("share_username", this.f390864s);
            jSONObject.put("is_enterprise", this.f390863r);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f390852d, "append ChatFields err: " + e16.getMessage(), null);
            return str;
        }
    }

    public final void C3(u61 request) {
        Object gVar;
        String str;
        kotlin.jvm.internal.o.g(request, "request");
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar == null || (str = ((zd2.v0) eVar.a(zd2.v0.class)).f444126b5) == null) {
            gVar = this.f390856h;
        } else {
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            gVar = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        }
        request.set(22, gVar);
        String str2 = "[fillJoinLiveReq], request.ux_info = " + request.getByteString(22);
        String str3 = this.f390852d;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        request.set(24, this.f390858m);
        request.set(28, this.f390859n);
        Object objN0 = md2.k4.f304092a.n0("source_type");
        if (objN0 == null) {
            objN0 = "";
        }
        request.set(29, objN0);
        com.tencent.mm.sdk.platformtools.m2.j(str3, "[fillJoinLiveReq], func_msg_report_ext_info = " + request.getString(29), null);
        this.f390858m = "";
        this.f390859n = "";
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n nVar = (n) zVar.a((AppCompatActivity) context).a(n.class);
        nVar.getClass();
        if (request.getLong(2) == nVar.f390970d) {
            u74 u74Var = nVar.f390972f;
            if (u74Var != null) {
                zm0 zm0Var = new zm0();
                zm0Var.set(1, u74Var);
                request.set(26, zm0Var);
            }
            nVar.f390972f = null;
        }
    }

    public final void D3(long j16, rq0 rq0Var) {
        LinkedList list;
        if (this.f390857i != null && rq0Var != null && (list = rq0Var.getList(7)) != null) {
            cd2 cd2Var = new cd2();
            cd2Var.set(0, Long.valueOf(j16));
            cd2Var.set(1, this.f390857i);
            com.tencent.mm.sdk.platformtools.m2.j(this.f390852d, "fillObjectBaseInfoOnce id:" + ah0.v.t(cd2Var.getLong(0)) + ", jumperSessionBuffer:" + cd2Var.getString(1), null);
            list.add(cd2Var);
        }
        this.f390857i = null;
    }

    public final void E3(a02 baseInfo) {
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        baseInfo.set(11, Integer.valueOf(this.f390853e));
        if (((ts3) baseInfo.getCustom(18)) == null) {
            baseInfo.set(18, new ts3());
        }
        ts3 ts3Var = (ts3) baseInfo.getCustom(18);
        if (ts3Var != null) {
            ts3Var.set(0, Integer.valueOf(this.f390854f));
        }
        ts3 ts3Var2 = (ts3) baseInfo.getCustom(18);
        if (ts3Var2 != null) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            s8 s8Var = (s8) zVar.a((AppCompatActivity) context).c(s8.class);
            tb2.e eVar = tb2.e.f363001m;
            long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
            q9 q9Var = (q9) s8Var;
            o15 o15Var = q9Var.f110898e;
            ts3Var2.set(1, o15Var != null && (o15Var.getLong(1) > j16 ? 1 : (o15Var.getLong(1) == j16 ? 0 : -1)) == 0 ? q9Var.f110897d : "");
        }
        n00 n00Var = this.f390855g;
        if (n00Var != null) {
            baseInfo.set(16, n00Var);
        }
        StringBuilder sb6 = new StringBuilder("fillReportBaseInfo noticeType:");
        sb6.append(this.f390853e);
        sb6.append(", notificationMsgType:");
        sb6.append(this.f390854f);
        sb6.append(", last_g_msg_id:");
        ts3 ts3Var3 = (ts3) baseInfo.getCustom(18);
        sb6.append(ts3Var3 != null ? ts3Var3.getString(1) : null);
        String string = sb6.toString();
        String str = this.f390852d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        StringBuilder sb7 = new StringBuilder("fillReportBaseInfo chnlExtraInfo:");
        n00 n00Var2 = this.f390855g;
        sb7.append(ah0.v.t(n00Var2 != null ? n00Var2.getLong(0) : 0L));
        sb7.append(", ");
        n00 n00Var3 = this.f390855g;
        sb7.append(n00Var3 != null ? Integer.valueOf(n00Var3.getInteger(1)) : null);
        sb7.append(", sourceType:");
        n00 n00Var4 = this.f390855g;
        sb7.append(n00Var4 != null ? n00Var4.getString(6) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a04 a04Var;
        a04 a04Var2;
        a04 a04Var3;
        a04 a04Var4;
        a04 a04Var5;
        a04 a04Var6;
        a04 a04Var7;
        a04 a04Var8;
        a04 a04Var9;
        a04 a04Var10;
        a04 a04Var11;
        jp1 jp1Var;
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        qb2.k4 k4VarA = qb2.k4.A.a(getIntent());
        if (k4VarA == null && j16 != 0) {
            nc ncVar = nc.f334681a;
            xd2.n nVar = nc.D;
            k4VarA = nVar != null ? nVar.f422710f : null;
        }
        this.f390853e = (k4VarA == null || (a04Var11 = k4VarA.f334560z) == null) ? 0 : a04Var11.getInteger(0);
        this.f390854f = (k4VarA == null || (a04Var10 = k4VarA.f334560z) == null) ? 0 : a04Var10.getInteger(12);
        this.f390855g = (k4VarA == null || (a04Var9 = k4VarA.f334560z) == null) ? null : (n00) a04Var9.getCustom(13);
        this.f390856h = (k4VarA == null || (a04Var8 = k4VarA.f334560z) == null) ? null : a04Var8.getByteString(1);
        this.f390857i = (k4VarA == null || (a04Var7 = k4VarA.f334560z) == null) ? null : a04Var7.getString(2);
        a04 a04Var12 = k4VarA != null ? k4VarA.f334560z : null;
        if (a04Var12 != null) {
            a04Var12.set(2, null);
        }
        this.f390858m = (k4VarA == null || (a04Var6 = k4VarA.f334560z) == null) ? null : a04Var6.getString(3);
        this.f390859n = (k4VarA == null || (a04Var5 = k4VarA.f334560z) == null) ? null : a04Var5.getString(15);
        a04 a04Var13 = k4VarA != null ? k4VarA.f334560z : null;
        if (a04Var13 != null) {
            a04Var13.set(3, null);
        }
        a04 a04Var14 = k4VarA != null ? k4VarA.f334560z : null;
        if (a04Var14 != null) {
            a04Var14.set(15, null);
        }
        int integer = -1;
        this.f390862q = (k4VarA == null || (a04Var4 = k4VarA.f334560z) == null) ? -1 : a04Var4.getInteger(4);
        if (k4VarA != null && (a04Var3 = k4VarA.f334560z) != null) {
            integer = a04Var3.getInteger(6);
        }
        this.f390863r = integer;
        String string = (k4VarA == null || (a04Var2 = k4VarA.f334560z) == null) ? null : a04Var2.getString(5);
        if (string == null) {
            string = "";
        }
        this.f390864s = string;
        if (k4VarA != null && (a04Var = k4VarA.f334560z) != null) {
            z16 = a04Var.getBoolean(7);
        }
        this.f390861p = z16;
        if (z16) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            ex1.a.f("194");
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.getClass();
            h4Var.f433939a = "194";
        }
        String stringExtra = getIntent().getStringExtra("FINDER_PRODUCT_LAST_GLOBAL_MSG_ID");
        this.f390860o = stringExtra != null ? stringExtra : "";
        com.tencent.mm.sdk.platformtools.m2.j(this.f390852d, "onCreate noticeType:" + this.f390853e + ", notificationMsgType:" + this.f390854f + ", snsUxInfo:" + this.f390856h, null);
    }
}
