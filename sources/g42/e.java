package g42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class e extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final String f236015g = "FinderPlayProgressObserver";

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        o.g(dispatcher, "dispatcher");
        o.g(event, "event");
        return (event instanceof f) && ((f) event).f236016d == 3;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        o.g(ev5, "ev");
        if (ev5 instanceof f) {
            StringBuilder sb6 = new StringBuilder("offset = ");
            f fVar = (f) ev5;
            sb6.append(fVar.f236020h);
            sb6.append(",total = ");
            sb6.append(fVar.f236021i);
            m2.j(this.f236015g, sb6.toString(), null);
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((n) a20.Y1).getValue()).p()).intValue() != 1 || fVar.f236020h < fVar.f236021i - 1) {
                return;
            }
            String str = z.f182616a;
        }
    }
}
