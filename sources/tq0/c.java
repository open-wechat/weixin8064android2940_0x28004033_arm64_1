package tq0;

import com.tencent.maas.moviecomposing.segments.Segment;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public int f366513d;

    /* renamed from: e */
    public final /* synthetic */ g f366514e;

    /* renamed from: f */
    public final /* synthetic */ Segment f366515f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, Segment segment, Continuation continuation) {
        super(2, continuation);
        this.f366514e = gVar;
        this.f366515f = segment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f366514e, this.f366515f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f366513d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7d
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            tq0.g r11 = r10.f366514e
            tq0.a r11 = r11.f366538f
            com.tencent.maas.moviecomposing.segments.Segment r5 = r10.f366515f
            r10.f366513d = r3
            java.lang.String r1 = r11.f366504a
            int r4 = r1.length()
            if (r4 != 0) goto L2b
            goto L2c
        L2b:
            r3 = 0
        L2c:
            r4 = 0
            java.lang.String r6 = "ElementSegmentTextReadL"
            if (r3 == 0) goto L43
            java.lang.String r1 = "recover: clear"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r4)
            tq0.g r11 = r11.f366507d
            java.lang.String r1 = "recover"
            java.lang.Object r11 = r11.j(r5, r1, r10)
            if (r11 != r0) goto L79
            goto L7a
        L43:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "recover: originAudioFilePath "
            r3.<init>(r7)
            r3.append(r1)
            java.lang.String r1 = " originRoleID "
            r3.append(r1)
            java.lang.String r1 = r11.f366505b
            r3.append(r1)
            java.lang.String r1 = " originRoleName "
            r3.append(r1)
            java.lang.String r1 = r11.f366506c
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r4)
            tq0.g r4 = r11.f366507d
            java.lang.String r6 = r11.f366505b
            java.lang.String r7 = r11.f366506c
            java.lang.String r8 = r11.f366504a
            r9 = r10
            java.lang.Object r11 = tq0.g.h(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L79
            goto L7a
        L79:
            r11 = r2
        L7a:
            if (r11 != r0) goto L7d
            return r0
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tq0.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
