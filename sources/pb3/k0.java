package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326440d;

    /* renamed from: e, reason: collision with root package name */
    public int f326441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f326442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326443g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f326444h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f326445i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(int i16, MvvmList mvvmList, di5.l lVar, kotlinx.coroutines.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f326442f = i16;
        this.f326443g = mvvmList;
        this.f326444h = lVar;
        this.f326445i = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f326442f, this.f326443g, this.f326444h, this.f326445i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003e -> B:18:0x003f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f326441e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            int r1 = r7.f326440d
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r1
            r1 = r7
            goto L3f
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            r1 = r7
        L1f:
            int r4 = r8 + 1
            int r5 = r1.f326442f
            com.tencent.mm.plugin.mvvmlist.MvvmList r6 = r1.f326443g
            if (r8 >= r5) goto L53
            java.util.ArrayList r8 = r6.f143240p
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L53
            if (r4 >= r5) goto L53
            r1.f326440d = r4
            r1.f326441e = r3
            r5 = 10
            java.lang.Object r8 = kotlinx.coroutines.j1.b(r5, r1)
            if (r8 != r0) goto L3e
            return r0
        L3e:
            r8 = r4
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "syncGetSnapshotList retry countL"
            r4.<init>(r5)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "MicroMsg.Mvvm.MvvmList"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r2)
            goto L1f
        L53:
            java.util.ArrayList r8 = r6.f143240p
            ph5.g0.s(r8)
            java.util.ArrayList r8 = r6.f143240p
            di5.l r0 = r1.f326444h
            java.lang.Object r8 = r0.invoke(r8)
            pb3.d r8 = (pb3.d) r8
            kotlinx.coroutines.q r0 = r1.f326445i
            kotlinx.coroutines.r r0 = (kotlinx.coroutines.r) r0
            r0.r(r8, r2)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pb3.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
