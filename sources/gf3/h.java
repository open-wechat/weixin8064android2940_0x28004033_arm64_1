package gf3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f238006d;

    /* renamed from: e, reason: collision with root package name */
    public Object f238007e;

    /* renamed from: f, reason: collision with root package name */
    public Object f238008f;

    /* renamed from: g, reason: collision with root package name */
    public int f238009g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f238010h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f238011i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f238010h = jVar;
        this.f238011i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f238010h, this.f238011i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02d5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
