package s01;

import oh5.f0;
import rd5.t0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q f351322d = new q();

    public q() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.a aVar = (di5.a) obj;
        if (aVar != null) {
            ((t0) t0.f344539d).g(new Runnable(aVar) { // from class: s01.r

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f351323d;

                {
                    kotlin.jvm.internal.o.g(aVar, "function");
                    this.f351323d = aVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f351323d.invoke();
                }
            });
        }
        return f0.f319900a;
    }
}
