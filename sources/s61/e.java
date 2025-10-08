package s61;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f352148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, k kVar) {
        super(0);
        this.f352147d = str;
        this.f352148e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        ne1.h hVar;
        if (!x8.K0(this.f352147d) && (hVar = this.f352148e.f352169f) != null) {
            String script = this.f352147d;
            o.g(script, "script");
            ne1.d dVar = new ne1.d(hVar, script);
            if (hVar.f310723b.get()) {
                dVar.invoke();
            } else {
                synchronized (hVar) {
                    hVar.f310724c.add(new ne1.b(dVar));
                }
            }
        }
        return f0.f319900a;
    }
}
