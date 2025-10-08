package de2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.y8;
import org.json.JSONException;
import qb2.dd;
import tw4.u7;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f210315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f210316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f210317g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k4 k4Var, String str, int i16, int i17) {
        super(0);
        this.f210314d = k4Var;
        this.f210315e = str;
        this.f210316f = i16;
        this.f210317g = i17;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        String string;
        k4 k4Var = this.f210314d;
        AppCompatActivity appCompatActivity = k4Var.f389171b;
        String str = this.f210315e;
        if (str == null) {
            string = appCompatActivity.getResources().getString(R.string.cla);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else {
            string = str;
        }
        u7.makeText(appCompatActivity, string, 0).show();
        dd ddVarG = k4Var.g();
        if (ddVarG != null) {
            dd.d(ddVarG, 0, new z(k4Var), 1, null);
        }
        k4 k4Var2 = this.f210314d;
        int i16 = this.f210316f;
        int i17 = this.f210317g;
        if (str == null) {
            str = "";
        }
        k4Var2.z(i16, i17, str, null, null);
        u8.c(u8.f97112a, y8.B.f97187b, null, false, true, 6, null);
        return oh5.f0.f319900a;
    }
}
