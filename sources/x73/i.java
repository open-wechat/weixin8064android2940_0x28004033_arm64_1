package x73;

import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.e1;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f421268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f421269e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(c0 c0Var, e1 e1Var) {
        super(1);
        this.f421268d = c0Var;
        this.f421269e = e1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16 = false;
        if (((Throwable) obj) == null) {
            w73.b bVar = (w73.b) this.f421269e.c();
            if (!((bVar == null || bVar.f389587a) ? false : true)) {
                z16 = true;
            }
        }
        this.f421268d.f292771d = z16;
        return f0.f319900a;
    }
}
