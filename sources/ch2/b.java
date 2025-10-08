package ch2;

import android.util.Log;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f23804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Throwable th6) {
        super(0);
        this.f23804d = th6;
    }

    @Override // di5.a
    public Object invoke() {
        String stackTraceString = Log.getStackTraceString(this.f23804d);
        o.f(stackTraceString, "getStackTraceString(...)");
        return stackTraceString;
    }
}
