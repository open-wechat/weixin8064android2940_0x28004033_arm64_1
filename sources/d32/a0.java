package d32;

import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBizProfileLoader f207739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f207740f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderBizProfileLoader finderBizProfileLoader, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f207739e = finderBizProfileLoader;
        this.f207740f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f207739e, this.f207740f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x00a2, TryCatch #1 {Exception -> 0x00a2, blocks: (B:18:0x0067, B:11:0x0022, B:13:0x0028, B:15:0x0032, B:20:0x006b, B:24:0x0081, B:28:0x009b), top: B:39:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[Catch: Exception -> 0x00a2, TryCatch #1 {Exception -> 0x00a2, blocks: (B:18:0x0067, B:11:0x0022, B:13:0x0028, B:15:0x0032, B:20:0x006b, B:24:0x0081, B:28:0x009b), top: B:39:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0064 -> B:39:0x0067). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            uh5.a r0 = uh5.a.f373049d
            r1 = r22
            int r2 = r1.f207738d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r23)     // Catch: java.lang.Exception -> L13
            r5 = r23
            r2 = r1
            goto L67
        L13:
            r2 = r1
            goto La2
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L1e:
            kotlin.ResultKt.throwOnFailure(r23)
            r2 = r1
        L22:
            com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader r5 = r2.f207739e     // Catch: java.lang.Exception -> La2
            boolean r6 = r5.f97284n     // Catch: java.lang.Exception -> La2
            if (r6 == 0) goto Lb3
            kotlin.jvm.internal.f0 r6 = r2.f207740f     // Catch: java.lang.Exception -> La2
            int r7 = r6.f292775d     // Catch: java.lang.Exception -> La2
            int r8 = r7 + (-1)
            r6.f292775d = r8     // Catch: java.lang.Exception -> La2
            if (r7 == 0) goto Lb3
            g32.p3 r6 = new g32.p3     // Catch: java.lang.Exception -> La2
            java.lang.String r10 = ""
            long r11 = r5.getLastItem()     // Catch: java.lang.Exception -> La2
            com.tencent.mm.protobuf.g r13 = r5.getLastBuffer()     // Catch: java.lang.Exception -> La2
            r14 = 2
            wq4.al2 r15 = r5.getContextObj()     // Catch: java.lang.Exception -> La2
            r16 = 0
            java.lang.String r7 = r5.f97277d     // Catch: java.lang.Exception -> La2
            long r8 = r5.f97280g     // Catch: java.lang.Exception -> La2
            boolean r5 = r5.f97279f     // Catch: java.lang.Exception -> La2
            r19 = r8
            r9 = r6
            r18 = r7
            r21 = r5
            r9.<init>(r10, r11, r13, r14, r15, r16, r18, r19, r21)     // Catch: java.lang.Exception -> La2
            r7 = 0
            r9 = 0
            r10 = 3
            r11 = 0
            r2.f207738d = r4     // Catch: java.lang.Exception -> La2
            r5 = r6
            r6 = r7
            r8 = r9
            r9 = r2
            java.lang.Object r5 = ch0.h.a(r5, r6, r8, r9, r10, r11)     // Catch: java.lang.Exception -> La2
            if (r5 != r0) goto L67
            return r0
        L67:
            com.tencent.mm.protocal.protobuf.FinderUserPageResponse r5 = (com.tencent.mm.protocal.protobuf.FinderUserPageResponse) r5     // Catch: java.lang.Exception -> La2
            if (r5 == 0) goto L22
            com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader r6 = r2.f207739e     // Catch: java.lang.Exception -> La2
            java.util.LinkedList r7 = r5.getObject()     // Catch: java.lang.Exception -> La2
            kotlin.jvm.internal.o.d(r7)     // Catch: java.lang.Exception -> La2
            java.util.List r7 = r6.c(r7)     // Catch: java.lang.Exception -> La2
            int r8 = r5.getContinueFlag()     // Catch: java.lang.Exception -> La2
            if (r8 != r4) goto L80
            r8 = r4
            goto L81
        L80:
            r8 = r3
        L81:
            d32.z r9 = new d32.z     // Catch: java.lang.Exception -> La2
            java.lang.String r10 = ""
            r9.<init>(r3, r3, r10)     // Catch: java.lang.Exception -> La2
            r9.setIncrementList(r7)     // Catch: java.lang.Exception -> La2
            com.tencent.mm.protobuf.g r5 = r5.getLastBuffer()     // Catch: java.lang.Exception -> La2
            r9.setLastBuffer(r5)     // Catch: java.lang.Exception -> La2
            r5 = 2
            r9.setPullType(r5)     // Catch: java.lang.Exception -> La2
            if (r8 == 0) goto L9a
            r5 = r4
            goto L9b
        L9a:
            r5 = r3
        L9b:
            r9.setHasMore(r5)     // Catch: java.lang.Exception -> La2
            r6.onFetchDone(r9)     // Catch: java.lang.Exception -> La2
            goto L22
        La2:
            com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader r0 = r2.f207739e
            di5.l r2 = r0.f97287q
            if (r2 == 0) goto Lb1
            java.lang.Integer r4 = new java.lang.Integer
            r5 = -2
            r4.<init>(r5)
            r2.invoke(r4)
        Lb1:
            r0.f97284n = r3
        Lb3:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d32.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
