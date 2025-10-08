package vj2;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f383453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f383456g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f383457h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, int i16, int i17, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f383453d = str;
        this.f383454e = i16;
        this.f383455f = i17;
        this.f383456g = z16;
        this.f383457h = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f383453d, this.f383454e, this.f383455f, this.f383456g, this.f383457h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Object obj2 = u.f383465c;
        String str = this.f383453d;
        int i16 = this.f383454e;
        int i17 = this.f383455f;
        boolean z16 = this.f383456g;
        boolean z17 = this.f383457h;
        synchronized (obj2) {
            Map map = u.f383466d;
            if (((q2) ((LinkedHashMap) map).get(str)) != null) {
                return f0.f319900a;
            }
            map.put(str, kotlinx.coroutines.l.d(u.f383463a.i(), null, null, new r(str, i16, i17, z16, z17, null), 3, null));
            return f0.f319900a;
        }
    }
}
