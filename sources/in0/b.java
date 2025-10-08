package in0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f271210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f271211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f271212f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, boolean z16, boolean z17) {
        super(0);
        this.f271210d = dVar;
        this.f271211e = z16;
        this.f271212f = z17;
    }

    @Override // di5.a
    public Object invoke() {
        m2.o(this.f271210d.f271216b, "release", new Object[0]);
        pm0.c cVar = this.f271210d.f271217c;
        if (cVar != null) {
            pm0.c.o(cVar, false, 1, null);
        }
        d dVar = this.f271210d;
        dVar.f271218d = null;
        if (this.f271211e && this.f271212f) {
            synchronized (dVar.f271221g) {
                try {
                    dVar.f271221g.notifyAll();
                } catch (Exception e16) {
                    m2.n(dVar.f271216b, e16, "notify release error", new Object[0]);
                }
            }
        }
        return f0.f319900a;
    }
}
