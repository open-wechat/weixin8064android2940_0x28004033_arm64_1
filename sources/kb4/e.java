package kb4;

import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.x;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements q65.f {

    /* renamed from: a, reason: collision with root package name */
    public String f288269a = "";

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f288270b;

    public e(h1 h1Var) {
        this.f288270b = h1Var;
    }

    @Override // q65.f
    public void a(long j16) {
        String str;
        g gVar = g.f288272a;
        a aVar = g.f288276e;
        if ((aVar != null ? aVar.f288262a : null) != null) {
            i1 i1VarC = x.c(this.f288270b, j16);
            if (o.b(i1VarC != null ? i1VarC.f165545a : null, this.f288269a)) {
                return;
            }
            int iA = gVar.a(i1VarC != null ? i1VarC.f165545a : null);
            if (((ArrayList) g.f288280i).contains(Integer.valueOf(iA))) {
                gVar.h(iA);
            }
            if (i1VarC == null || (str = i1VarC.f165545a) == null) {
                str = "";
            }
            this.f288269a = str;
        }
    }

    @Override // q65.f
    public void b() {
    }
}
