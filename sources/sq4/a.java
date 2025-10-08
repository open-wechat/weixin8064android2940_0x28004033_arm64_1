package sq4;

import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.l;
import ph5.n0;
import vj.l6;

/* loaded from: classes13.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f357981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f357981d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f357981d;
        synchronized (bVar.f357982d) {
            l lVar = (l) n0.i0(bVar.f357982d);
            if (lVar != null) {
                Object obj = lVar.f319907d;
                int i16 = ((l6) ((xs2.a) obj)).field_cmdid;
                String str = ((l6) ((xs2.a) obj)).field_functionmsgid;
                super/*zs2.a*/.b(lVar);
            }
            bVar.f357982d.clear();
        }
        return f0.f319900a;
    }
}
