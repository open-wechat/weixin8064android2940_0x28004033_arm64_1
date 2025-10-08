package g35;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f235869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f235869d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            d dVar = this.f235869d;
            dVar.getClass();
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", x8.c1(a0Var.f419579b, ","));
            dVar.getActivity().setResult(-1, intent);
            dVar.getActivity().finish();
        }
        return f0.f319900a;
    }
}
