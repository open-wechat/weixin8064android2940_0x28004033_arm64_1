package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.w50;
import org.json.JSONException;
import tw4.u7;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k4 k4Var) {
        super(1);
        this.f210388d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        k4 k4Var = this.f210388d;
        if (zBooleanValue) {
            AppCompatActivity appCompatActivity = k4Var.f389171b;
            u7.makeText(appCompatActivity, appCompatActivity.getString(R.string.dmz), 0).show();
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.h1 h1Var = yc2.h1.f433922e;
            yc2.h4 h4Var = yc2.h0.f433913i;
            ((yc2.h0) mVarC).Rb(14, null);
        }
        w50 w50Var = k4Var.L;
        if (w50Var != null) {
            w50Var.u1();
        }
        return oh5.f0.f319900a;
    }
}
