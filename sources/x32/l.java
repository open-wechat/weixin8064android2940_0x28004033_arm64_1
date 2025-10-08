package x32;

import di5.p;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f419836d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419837e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419838f;

    /* renamed from: g, reason: collision with root package name */
    public Object f419839g;

    /* renamed from: h, reason: collision with root package name */
    public Object f419840h;

    /* renamed from: i, reason: collision with root package name */
    public int f419841i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f419842m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(List list, Continuation continuation) {
        super(2, continuation);
        this.f419842m = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f419842m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007a -> B:17:0x0083). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
