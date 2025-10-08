package mn2;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import y64.v;

/* loaded from: classes10.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f305953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f305954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Object obj) {
        super(1);
        this.f305953d = jVar;
        this.f305954e = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Surface it = (Surface) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j(this.f305953d.f305969c, "thumbRenderer setup finished", null);
        v vVar = this.f305953d.f305973g;
        if (vVar != null) {
            vVar.J(it, true);
        }
        v vVar2 = this.f305953d.f305973g;
        if (vVar2 != null) {
            vVar2.O();
        }
        Object obj2 = this.f305954e;
        j jVar = this.f305953d;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
            } catch (Exception e16) {
                m2.n(jVar.f305969c, e16, "notify init thumb fetcher error", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
