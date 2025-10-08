package rg1;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f345632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(di5.l lVar) {
        super(1);
        this.f345632d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        if (th6 instanceof CancellationException) {
            this.f345632d.invoke(th6);
        }
        return f0.f319900a;
    }
}
