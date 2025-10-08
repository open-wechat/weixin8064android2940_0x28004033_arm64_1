package d45;

import com.tencent.mm.storage.i8;
import java.util.Map;
import kotlin.jvm.internal.m0;

/* loaded from: classes7.dex */
public final class q implements oq1.d {

    /* renamed from: a */
    public final /* synthetic */ i8 f208155a;

    public q(i8 i8Var) {
        this.f208155a = i8Var;
    }

    @Override // oq1.d
    public final void a(Object obj) {
        Map map = m0.h(obj) ? (Map) obj : null;
        if (map != null) {
            y yVar = y.f208167d;
            i8 i8Var = this.f208155a;
            kotlin.jvm.internal.o.d(i8Var);
            yVar.e(i8Var, map, true);
        }
    }
}
