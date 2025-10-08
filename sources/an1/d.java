package an1;

import com.tencent.mm.vfs.y6;
import java.io.IOException;
import oh5.f0;
import wk.w;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f4607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f4607d = eVar;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        e eVar = this.f4607d;
        w wVar = eVar.f4612e;
        if (wVar != null) {
            wVar.l();
        }
        eVar.f4610c.quitSafely();
        y6 y6Var = eVar.f4611d;
        if (y6Var != null) {
            y6Var.close();
        }
        eVar.f4611d = null;
        return f0.f319900a;
    }
}
