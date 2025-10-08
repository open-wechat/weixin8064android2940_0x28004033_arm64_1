package pm;

import com.tencent.mm.storage.e2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.w1;

/* loaded from: classes7.dex */
public final class m extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f328693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f328693d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        e2 e2Var = this.f328693d.f328700g;
        String str = e2Var != null ? e2Var.field_roomowner : null;
        Object objS = w1.s();
        if (objS == null) {
            objS = Boolean.FALSE;
        }
        return Boolean.valueOf(o.b(str, objS));
    }
}
