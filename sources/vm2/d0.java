package vm2;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import wq4.bx3;

/* loaded from: classes2.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVar = c70.f119444a;
        if (((Number) ((o32.g) ((oh5.n) c70.f119446c).getValue()).p()).intValue() == 1) {
            return true;
        }
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        return ((bVarT != null ? bVarT.field_extFlag : 0) & 67108864) != 0;
    }

    public final boolean b() {
        if (((Number) ((o32.g) ((oh5.n) a20.P6).getValue()).p()).intValue() != 1) {
            return false;
        }
        String str = ((bx3) ((oh5.n) h0.f384653m).getValue()).f395971d;
        return !(str == null || str.length() == 0);
    }
}
