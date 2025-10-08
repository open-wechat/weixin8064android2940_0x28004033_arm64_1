package ul2;

import android.os.CountDownTimer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rb2.z;
import wq4.ku2;
import zd2.v0;

/* loaded from: classes9.dex */
public final class r extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ t f374013a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, long j16) {
        super(j16, 100L);
        this.f374013a = tVar;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        t tVar = this.f374013a;
        tVar.getClass();
        ah0.v.V(new o(tVar, true));
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        t tVar = this.f374013a;
        ((v0) tVar.S0().a(v0.class)).f444263z5 = (int) ((((v0) tVar.S0().a(v0.class)).f444257y5 - (j16 / 1000)) - 1);
        if (tVar.t1() > 0 && !((v0) tVar.S0().a(v0.class)).B5) {
            u uVar = tVar.f374017r;
            if (uVar != null) {
                ku2 ku2Var = uVar.f374023b;
                uVar.a();
                try {
                    String string = ku2Var.getString(5);
                    if (string == null) {
                        string = "";
                    }
                    JSONObject jSONObject = new JSONObject(string);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weapp_extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObject.put("report_type", 1);
                    jSONObject.put("report_link", ku2Var.getString(3));
                    jSONObject.put("viewable", true);
                    jSONObject.put("exposure_type", 1);
                    jSONObjectOptJSONObject.put("exp_time", uVar.f374027f);
                    jSONObjectOptJSONObject.put("clk_time", 0);
                    jSONObject.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
                    long j17 = uVar.f374029h;
                    long j18 = uVar.f374028g;
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    new z(j17, j18, 1, string2).j().m(uVar.f374022a);
                } catch (Throwable th6) {
                    m2.n(uVar.f374024c, th6, "reportFirstPlay", new Object[0]);
                }
            }
            ((v0) tVar.S0().a(v0.class)).B5 = true;
        }
        ah0.v.V(new o(tVar, false));
    }
}
