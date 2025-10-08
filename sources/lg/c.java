package lg;

import com.github.henryye.nativeiv.bitmap.BitmapType;
import j7.g3;
import j7.r3;
import j7.t2;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.o;
import t7.i;
import t7.l;
import w7.g;

/* loaded from: classes8.dex */
public final class c extends l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f298067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, u7.a aVar, d dVar) {
        super(iVar, aVar);
        this.f298067g = dVar;
    }

    @Override // t7.l
    public v7.d a(InputStream ins) throws IOException {
        o.g(ins, "ins");
        v7.d dVarA = super.a(ins);
        v7.c cVar = dVarA.f379572a;
        v7.c cVar2 = v7.c.UNKNOWN;
        if (cVar == cVar2) {
            d dVar = this.f298067g;
            g.f389486a.w(dVar.f298068g, "hy: unknown type. judge svg", new Object[0]);
            try {
                t2 t2VarG = new r3().g(ins, true);
                if (t2VarG != null) {
                    dVarA.f379572a = v7.c.CUSTOM;
                    this.f361939a = BitmapType.Legacy;
                    b(new b(t2VarG, this));
                }
            } catch (g3 e16) {
                g.c(dVar.f298068g, e16, "hy: not svg image. return as failed", new Object[0]);
                dVarA.f379572a = cVar2;
            }
        }
        return dVarA;
    }
}
