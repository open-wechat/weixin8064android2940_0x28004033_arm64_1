package fe;

import com.tencent.luggage.sdk.processes.main.LuggageInitTask;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuggageInitTask f227971d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LuggageInitTask luggageInitTask) {
        super(1);
        this.f227971d = luggageInitTask;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.h it = (com.tencent.luggage.sdk.processes.h) obj;
        o.g(it, "it");
        return Boolean.valueOf(o.b(it.i(), this.f227971d.f29166f));
    }
}
