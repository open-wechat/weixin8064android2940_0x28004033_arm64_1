package k35;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.chatting.t3;
import d90.v0;
import di5.l;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import x25.b0;
import x25.f0;
import x25.l0;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ f f286080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar) {
        super(1);
        this.f286080d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws UnsupportedEncodingException {
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        f fVar = this.f286080d;
        if (dVar != null && (dVar instanceof f0)) {
            fVar.getClass();
            zs4.b.g(new e(fVar));
            fVar.I3().n().setOnClickListener(new a(fVar));
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof b0)) {
            b0 b0Var = (b0) dVar2;
            if (fVar.f286085q > 0 && b0Var.f419582c && ((v0) n0.c(v0.class)) != null) {
                AppCompatActivity activity = fVar.getActivity();
                String str = b0Var.f419581b;
                t3.i(activity, str, true, str);
            }
        }
        return oh5.f0.f319900a;
    }
}
