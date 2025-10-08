package fo2;

import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public int f232343d;

    /* renamed from: e */
    public /* synthetic */ Object f232344e;

    /* renamed from: f */
    public final /* synthetic */ FinderImageBanner f232345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderImageBanner finderImageBanner, Continuation continuation) {
        super(2, continuation);
        this.f232345f = finderImageBanner;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i iVar = new i(this.f232345f, continuation);
        iVar.f232344e = obj;
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x003e -> B:41:0x0041). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f232343d
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r5.f232344e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            goto L41
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.f232344e
            kotlinx.coroutines.x0 r6 = (kotlinx.coroutines.x0) r6
            r1 = r6
            r6 = r5
        L23:
            boolean r3 = kotlinx.coroutines.y0.h(r1)
            if (r3 == 0) goto L51
            int r3 = com.tencent.mm.plugin.finder.view.image.FinderImageBanner.G
            com.tencent.mm.plugin.finder.view.image.FinderImageBanner r3 = r6.f232345f
            boolean r4 = r3.g()
            if (r4 == 0) goto L34
            goto L51
        L34:
            long r3 = r3.f124372q
            r6.f232344e = r1
            r6.f232343d = r2
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r6)
            if (r3 != r0) goto L41
            return r0
        L41:
            boolean r3 = kotlinx.coroutines.y0.h(r1)
            if (r3 == 0) goto L23
            com.tencent.mm.plugin.finder.view.image.FinderImageBanner r3 = r6.f232345f
            boolean r4 = r3.f124380y
            if (r4 == 0) goto L23
            com.tencent.mm.plugin.finder.view.image.FinderImageBanner.c(r3)
            goto L23
        L51:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fo2.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
