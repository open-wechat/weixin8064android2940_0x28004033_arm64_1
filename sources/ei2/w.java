package ei2;

import android.app.Activity;
import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import oh5.f0;
import qo4.o1;
import wq4.er2;
import xp4.h1;
import xp4.j1;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f221591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f221592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i1 i1Var, x xVar) {
        super(1);
        this.f221591d = i1Var;
        this.f221592e = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        this.f221591d.t();
        x xVar = this.f221592e;
        er2 er2Var = xVar.f221601o;
        if (er2Var == null) {
            m2.j(d05.o.TAG, "addQuickShare: share info is null", null);
        } else {
            o1 o1Var = (o1) n0.c(o1.class);
            Activity context = xVar.getContext();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(xVar.getString(R.string.f46561za));
            String str = er2Var.f398435d;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            String string = sb6.toString();
            String string2 = xVar.getString(R.string.f46523ya);
            v vVar = new v(xVar, er2Var, username);
            ((j1) o1Var).getClass();
            h1 h1Var = new h1(context);
            h1Var.l(username);
            h1Var.i(string);
            h1Var.g(Boolean.TRUE);
            h1Var.f425981d = string2;
            h1Var.a(vVar);
            h1Var.f425980c.show();
        }
        return f0.f319900a;
    }
}
