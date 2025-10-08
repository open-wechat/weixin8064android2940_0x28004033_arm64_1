package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.mm2;
import wq4.t02;

/* loaded from: classes.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22505e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f22506f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22507g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f22508h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(boolean z16, p8 p8Var, r3 r3Var, us4.n nVar, View view) {
        super(2);
        this.f22504d = z16;
        this.f22505e = p8Var;
        this.f22506f = r3Var;
        this.f22507g = nVar;
        this.f22508h = view;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        mm2 mm2Var = (mm2) obj2;
        p8 p8Var = this.f22505e;
        boolean z16 = this.f22504d;
        kotlin.jvm.internal.o.d(z16 ? p8Var.f22521d.getResources().getString(R.string.dht) : p8Var.f22521d.getResources().getString(R.string.dhp));
        boolean z17 = false;
        if (zBooleanValue) {
            r3 r3Var = this.f22506f;
            if (!z16) {
                r3Var.getClass();
                kotlin.jvm.internal.o.g(p8Var, "<this>");
                t02 t02Var = (t02) ((zd2.v6) p8Var.c(zd2.v6.class)).f444273f.getValue();
                if (t02Var != null && t02Var.getBoolean(0)) {
                    z17 = true;
                }
                if (z17) {
                    ((zd2.v6) p8Var.c(zd2.v6.class)).f444275h.postValue(new zd2.r6());
                }
            }
            s65.a1.f(new n3(this.f22508h, z16));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, z16 ? yc2.q1.H : yc2.q1.I, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(r3Var.k() ? yc2.p1.f434240f : yc2.p1.f434239e), null, null, null, null, false, 124, null);
            if (p8Var.f22519c == 1) {
                if (r3Var.k()) {
                    Integer num = 1;
                    int i16 = z16 ? 2 : 3;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("element", 6);
                    if (num != null) {
                        num.intValue();
                        jSONObject.put("type", num.intValue());
                    }
                    jSONObject.put("sub_element", 3);
                    jSONObject.put("sub_type", i16);
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    qa.L6((qa) mVarC2, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
                    bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    qa qaVar = (qa) mVarC3;
                    yc2.i4 i4Var = yc2.i4.f434034z;
                    yc2.d2[] d2VarArr = yc2.d2.f433829d;
                    qa.L6(qaVar, i4Var, String.valueOf(z16 ? 2 : 1), null, 4, null);
                } else {
                    Integer num2 = 1;
                    int i17 = z16 ? 2 : 3;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("element", 6);
                    if (num2 != null) {
                        num2.intValue();
                        jSONObject2.put("type", num2.intValue());
                    }
                    jSONObject2.put("sub_element", 3);
                    jSONObject2.put("sub_type", i17);
                    bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    qa qaVar2 = (qa) mVarC4;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    qa.wf(qaVar2, 37L, jSONObject2.toString(), null, 4, null);
                    bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                    qa qaVar3 = (qa) mVarC5;
                    yc2.z1[] z1VarArr = yc2.z1.f434731d;
                    qa.wf(qaVar3, 16L, String.valueOf(z16 ? 2 : 1), null, 4, null);
                }
            }
        } else if (z16 && mm2Var != null && (string = mm2Var.getString(2)) != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(p8Var.f22521d, 2, 2, true, true);
                o3Var.w(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f46425vi));
                o3Var.v(6);
                MMActivity mMActivity = p8Var.f22521d;
                TextView textView = new TextView(mMActivity);
                textView.setPaddingRelative((int) textView.getContext().getResources().getDimension(R.dimen.f36518cz), 0, 0, 0);
                textView.setText(R.string.dxc);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f36083u6));
                textView.setTextSize(17.0f);
                o3Var.r(textView);
                TextView textView2 = new TextView(mMActivity);
                textView2.setText(string);
                textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.f36083u6));
                textView2.setTextSize(15.0f);
                o3Var.j(textView2);
                o3Var.F = new o3(o3Var);
                o3Var.A();
            }
        }
        this.f22507g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
