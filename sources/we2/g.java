package we2;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f391315d;

    /* renamed from: e, reason: collision with root package name */
    public Object f391316e;

    /* renamed from: f, reason: collision with root package name */
    public Object f391317f;

    /* renamed from: g, reason: collision with root package name */
    public long f391318g;

    /* renamed from: h, reason: collision with root package name */
    public int f391319h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f391320i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, Continuation continuation) {
        super(2, continuation);
        this.f391320i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f391320i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0111  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0107 -> B:53:0x010d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x013a -> B:11:0x0049). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
