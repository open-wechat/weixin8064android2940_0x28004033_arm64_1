package tc1;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f363511d;

    /* renamed from: e */
    public final /* synthetic */ o f363512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var, o oVar) {
        super(0);
        this.f363511d = k0Var;
        this.f363512e = oVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        t0 t0Var = ((n) this.f363512e).f363534a;
        k0 k0Var = this.f363511d;
        k0Var.getClass();
        AppBrandUserInfoRevokePage appBrandUserInfoRevokePage = k0Var.f363519d;
        i1 i1Var = new i1(rc1.c.d(appBrandUserInfoRevokePage), 1, false);
        TextView textView = new TextView(rc1.c.d(appBrandUserInfoRevokePage));
        textView.setMinHeight(is4.a.f(rc1.c.d(appBrandUserInfoRevokePage), R.dimen.dj));
        int iF = is4.a.f(rc1.c.d(appBrandUserInfoRevokePage), R.dimen.ph);
        textView.setPadding(iF, 0, iF, 0);
        textView.setGravity(17);
        Context contextD = rc1.c.d(appBrandUserInfoRevokePage);
        Object obj = u3.j.f369215a;
        textView.setTextColor(u3.f.a(contextD, R.color.fl));
        textView.setTextSize(0, is4.a.h(rc1.c.d(appBrandUserInfoRevokePage), R.dimen.ja));
        Object[] objArr = new Object[1];
        String str = t0Var.f363564c.f413456e;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        textView.setText(appBrandUserInfoRevokePage.getString(R.string.a5e, objArr));
        i1Var.r(textView, false);
        i1Var.f198461i = new x(k0Var);
        i1Var.f198469q = new z(k0Var, t0Var);
        i1Var.u();
        return oh5.f0.f319900a;
    }
}
