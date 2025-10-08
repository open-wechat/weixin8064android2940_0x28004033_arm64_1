package sz2;

import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c2 f359831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c2 c2Var) {
        super(1);
        this.f359831d = c2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.a0 a0Var;
        String str;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (!state.e() && (a0Var = (x25.a0) state.a(x25.a0.class)) != null && (str = (String) ph5.n0.Y(a0Var.f419579b, 0)) != null) {
            c2 c2Var = this.f359831d;
            c2Var.getClass();
            c2Var.f359841f = str;
            Intent intent = new Intent();
            intent.putExtra("Contact_User", str);
            oq4.l.n(c2Var.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
        }
        return oh5.f0.f319900a;
    }
}
