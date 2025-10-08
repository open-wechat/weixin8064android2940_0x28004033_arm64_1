package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.d3;
import dz0.na;
import pp2.f5;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f215894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var) {
        super(2);
        this.f215894d = s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View v16 = (View) obj;
        rs.b item = (rs.b) obj2;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        xn4.r rVarB = item.f348870e.B();
        if (rVarB != null) {
            Intent intent = new Intent();
            intent.putExtra("key_member_inlet_source", 5);
            ((f5) bv4.n0.c(f5.class)).getClass();
            Context context = v16.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String authorFinderUsername = rVarB.getUsername();
            int i16 = d3.E4(this.f215894d.f215885e.t()) ? 3 : 2;
            kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
            ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Sf(context, intent, authorFinderUsername, i16, 3);
        }
        return oh5.f0.f319900a;
    }
}
