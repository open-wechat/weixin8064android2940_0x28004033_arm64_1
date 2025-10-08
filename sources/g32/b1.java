package g32;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import pp2.k9;
import wq4.q71;
import wq4.u71;

/* loaded from: classes7.dex */
public final class b1 {
    public b1(kotlin.jvm.internal.i iVar) {
    }

    public final q71 a(int i16, String str, u71 u71Var, com.tencent.mm.protobuf.g gVar, int i17) {
        q71 q71Var = new q71();
        q71Var.set(0, Integer.valueOf(i16));
        q71Var.set(1, str);
        q71Var.set(2, u71Var);
        q71Var.set(3, gVar);
        q71Var.set(4, Integer.valueOf(i17));
        return q71Var;
    }

    public final void b(AppCompatActivity activity, String keyword, u71 u71Var, com.tencent.mm.protobuf.g gVar, u71 u71Var2, com.tencent.mm.protobuf.g gVar2, boolean z16, int i16, di5.p pVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(keyword, "keyword");
        ma5.g gVarJ = new c1(np2.c.e(activity), u71Var != null ? a(1, keyword, u71Var, gVar, 0) : null, u71Var2 != null ? a(z16 ? 3 : 2, keyword, u71Var2, gVar2, i16) : null, ((jz) ((k9) d05.z.f207384a.a(activity).c(k9.class))).J3()).j();
        gVarJ.I(activity);
        ah0.v.S(gVarJ, new a1(pVar));
    }
}
