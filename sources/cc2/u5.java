package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import pp2.qa;
import wq4.mm2;
import wq4.t02;

/* loaded from: classes.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f22679f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22680g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f22681h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(boolean z16, p8 p8Var, w5 w5Var, us4.n nVar, View view) {
        super(2);
        this.f22677d = z16;
        this.f22678e = p8Var;
        this.f22679f = w5Var;
        this.f22680g = nVar;
        this.f22681h = view;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        mm2 mm2Var = (mm2) obj2;
        p8 p8Var = this.f22678e;
        boolean z16 = this.f22677d;
        String string2 = z16 ? p8Var.f22521d.getResources().getString(R.string.dht) : p8Var.f22521d.getResources().getString(R.string.dhp);
        kotlin.jvm.internal.o.d(string2);
        if (zBooleanValue) {
            if (!z16) {
                this.f22679f.getClass();
                kotlin.jvm.internal.o.g(p8Var, "<this>");
                t02 t02Var = (t02) ((zd2.v6) p8Var.c(zd2.v6.class)).f444273f.getValue();
                if (t02Var != null && t02Var.getBoolean(0)) {
                    ((zd2.v6) p8Var.c(zd2.v6.class)).f444275h.postValue(new zd2.r6());
                }
            }
            if (!z16) {
                tw4.u7.h(p8Var.f22521d, string2);
            }
            s65.a1.f(new s5(this.f22681h, z16));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, z16 ? yc2.q1.H : yc2.q1.I, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            if (z16) {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC2, 8, null, 2, null);
            } else {
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC3, 7, null, 2, null);
            }
        } else if (z16 && mm2Var != null && (string = mm2Var.getString(2)) != null) {
            String str = string.length() > 0 ? string : null;
            if (str != null) {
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
                textView2.setText(str);
                textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.f36083u6));
                textView2.setTextSize(15.0f);
                o3Var.j(textView2);
                o3Var.F = new t5(o3Var);
                o3Var.A();
            }
        }
        this.f22680g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
