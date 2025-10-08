package ul2;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import nt0.kc;
import org.json.JSONObject;
import rb2.z;
import rg0.j1;
import v52.b5;
import wq4.ku2;
import wq4.t62;
import zd2.v0;
import zd2.x0;

/* loaded from: classes9.dex */
public final class t extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f374015p;

    /* renamed from: q, reason: collision with root package name */
    public final String f374016q;

    /* renamed from: r, reason: collision with root package name */
    public u f374017r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f374018s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f374019t;

    /* renamed from: u, reason: collision with root package name */
    public WeImageView f374020u;

    /* renamed from: v, reason: collision with root package name */
    public CountDownTimer f374021v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f374015p = statusMonitor;
        this.f374016q = "Finder.FinderLiveAdPlugin";
    }

    @Override // aj0.a
    public boolean B0() {
        ((v0) P0(v0.class)).C5 = 3;
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        String str = this.f374016q;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 7) {
            if (iOrdinal == 21) {
                CountDownTimer countDownTimer = this.f374021v;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                    return;
                }
                return;
            }
            if (iOrdinal == 27 || iOrdinal == 28) {
                CountDownTimer countDownTimer2 = this.f374021v;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                ((v0) S0().a(v0.class)).f444263z5 = ((v0) S0().a(v0.class)).f444257y5;
                s1();
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        if (((AppCompatActivity) context).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
            ku2 ku2Var = new ku2();
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            byte[] byteArrayExtra = ((AppCompatActivity) context2).getIntent().getByteArrayExtra("KEY_MINI_APP_AD_FLOW_INFO");
            String str2 = "";
            if (byteArrayExtra == null) {
                ku2Var = null;
            } else {
                try {
                    ku2Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            ((AppCompatActivity) context3).getIntent().removeExtra("KEY_MINI_APP_AD_FLOW_INFO");
            ((v0) S0().a(v0.class)).f444250x5 = ku2Var;
            this.f374018s = (TextView) viewGroup.findViewById(R.id.f39370js);
            this.f374020u = (WeImageView) viewGroup.findViewById(R.id.f39371jt);
            this.f374019t = (TextView) viewGroup.findViewById(R.id.f39409ks);
            h12.f fVar = h12.f.f257991a;
            Context context4 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            h12.f.a(fVar, context4, this.f374018s, 14.0f, 0.0f, 8, null);
            Context context5 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            h12.f.a(fVar, context5, this.f374019t, 14.0f, 0.0f, 8, null);
            K0(0);
            ah0.v.V(new o(this, false));
            ku2 ku2Var2 = ((v0) S0().a(v0.class)).f444250x5;
            if (ku2Var2 != null) {
                if (ku2Var2.getInteger(10) > 0) {
                    String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderLiveEncourageAdDurationInterval");
                    try {
                        m2.j(str, "rangeJson:" + strD + ", rewardTime:" + ku2Var2.getInteger(10), null);
                        JSONObject jSONObject = new JSONObject(strD);
                        int i16 = jSONObject.getInt("min");
                        int i17 = jSONObject.getInt("max");
                        if (ku2Var2.getInteger(10) >= i16 || ku2Var2.getInteger(10) <= i17) {
                            ((v0) S0().a(v0.class)).f444257y5 = ku2Var2.getInteger(10);
                            m2.j(str, "rewardTime totalCountDown:" + ku2Var2.getInteger(10), null);
                        }
                    } catch (Throwable th6) {
                        m2.n(str, th6, "FinderLiveEncourageAdDurationInterval_error", new Object[0]);
                    }
                }
                Context context6 = viewGroup.getContext();
                kotlin.jvm.internal.o.e(context6, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                u uVar = new u((MMActivity) context6, ku2Var2);
                this.f374017r = uVar;
                uVar.f374028g = ((x0) S0().a(x0.class)).f444317q.getLong(0);
                u uVar2 = this.f374017r;
                if (uVar2 != null) {
                    uVar2.f374029h = ((x0) S0().a(x0.class)).f444313m;
                }
                u uVar3 = this.f374017r;
                if (uVar3 != null) {
                    ku2 ku2Var3 = uVar3.f374023b;
                    uVar3.f374027f = kc.c();
                    try {
                        String string = ku2Var3.getString(5);
                        if (string != null) {
                            str2 = string;
                        }
                        JSONObject jSONObject2 = new JSONObject(str2);
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("weapp_extra_data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObject2.put("report_type", 1);
                        jSONObject2.put("report_link", ku2Var3.getString(3));
                        jSONObject2.put("viewable", false);
                        jSONObject2.put("exposure_type", 0);
                        jSONObjectOptJSONObject.put("exp_time", uVar3.f374027f);
                        jSONObjectOptJSONObject.put("clk_time", 0);
                        jSONObject2.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
                        long j16 = uVar3.f374029h;
                        long j17 = uVar3.f374028g;
                        String string2 = jSONObject2.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        new z(j16, j17, 1, string2).j().m(uVar3.f374022a);
                    } catch (Throwable th7) {
                        m2.n(uVar3.f374024c, th7, "reportExpose", new Object[0]);
                    }
                }
                Context context7 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context7, "getContext(...)");
                u uVar4 = this.f374017r;
                kotlin.jvm.internal.o.d(uVar4);
                new n(context7, viewGroup, ku2Var2, uVar4).f374008l = new s(this);
            }
            w1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        s1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        String string;
        if (u1()) {
            t62 t62Var = new t62();
            t62Var.set(0, Integer.valueOf(((v0) S0().a(v0.class)).f444263z5));
            u uVar = this.f374017r;
            if (uVar != null) {
                string = uVar.f374032k.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } else {
                string = "";
            }
            t62Var.set(1, string);
            t62Var.set(2, Integer.valueOf(((v0) P0(v0.class)).C5));
            m2.j(this.f374016q, "doCallback " + t62Var.getInteger(0) + ", " + t62Var.getString(1) + ", closeType: " + t62Var.getInteger(2), null);
            b5 b5Var = v.f374033a;
            if (b5Var != null) {
                b5Var.a(t62Var);
            }
            v.f374033a = null;
            v0 v0Var = (v0) P0(v0.class);
            v0Var.f444250x5 = null;
            v0Var.f444263z5 = 0;
            v0Var.B5 = false;
            v0Var.A5 = false;
            v0Var.C5 = 0;
        }
    }

    public final int t1() {
        return Math.max(((v0) S0().a(v0.class)).f444257y5 - ((v0) S0().a(v0.class)).f444263z5, 0);
    }

    public final boolean u1() {
        if (((v0) S0().a(v0.class)).f444250x5 == null) {
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            if (!((AppCompatActivity) context).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
                return false;
            }
        }
        return true;
    }

    public final void v1(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        CountDownTimer countDownTimer = this.f374021v;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        ViewGroup viewGroup = this.f3734d;
        r1 r1Var = new r1(viewGroup.getContext());
        r1Var.g(viewGroup.getContext().getResources().getString(R.string.d2s));
        r1Var.n(viewGroup.getContext().getResources().getString(R.string.d2r));
        r1Var.l(new p(callback));
        r1Var.j(viewGroup.getContext().getResources().getString(R.string.d2q));
        r1Var.i(new q(this));
        r1Var.o();
    }

    public final void w1() {
        int iT1 = t1();
        m2.j(this.f374016q, "startCountDown rewardTime:" + ((v0) S0().a(v0.class)).f444257y5 + ", getRemainSec:" + iT1 + ", countTimeSec:" + ((v0) S0().a(v0.class)).f444263z5, null);
        if (iT1 <= 0) {
            return;
        }
        r rVar = new r(this, iT1 * 1000);
        this.f374021v = rVar;
        rVar.start();
    }
}
