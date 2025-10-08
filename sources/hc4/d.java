package hc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f260528d;

    /* renamed from: e, reason: collision with root package name */
    public int f260529e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f260530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorBaseVideoPluginLayout f260531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Long f260532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f260533i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f260534m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout, Long l16, long j16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f260531g = timelineEditorBaseVideoPluginLayout;
        this.f260532h = l16;
        this.f260533i = j16;
        this.f260534m = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f260531g, this.f260532h, this.f260533i, this.f260534m, continuation);
        dVar.f260530f = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f260529e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r15)
            goto Ld0
        L11:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L19:
            long r3 = r14.f260528d
            java.lang.Object r1 = r14.f260530f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r15)
            r9 = r3
            r3 = r1
            goto L5c
        L25:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.f260530f
            r1 = r15
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            long r4 = java.lang.System.currentTimeMillis()
            com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout r15 = r14.f260531g
            java.lang.Class<dc4.u> r6 = dc4.u.class
            ki3.r2 r15 = r15.j(r6)
            r12 = r15
            dc4.u r12 = (dc4.u) r12
            if (r12 == 0) goto Ld0
            java.lang.Long r11 = r14.f260532h
            long r7 = r14.f260533i
            long r9 = r14.f260534m
            r14.f260530f = r1
            r14.f260528d = r4
            r14.f260529e = r3
            kotlinx.coroutines.o0 r15 = kotlinx.coroutines.p1.f293216c
            dc4.t r3 = new dc4.t
            r13 = 0
            r6 = r3
            r6.<init>(r7, r9, r11, r12, r13)
            java.lang.Object r15 = kotlinx.coroutines.l.g(r15, r3, r14)
            if (r15 != r0) goto L5a
            return r0
        L5a:
            r3 = r1
            r9 = r4
        L5c:
            l65.w r15 = (l65.w) r15
            if (r15 == 0) goto Ld0
            com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout r1 = r14.f260531g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "jni updateTrackDuration coast:"
            r4.<init>(r5)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r9
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r11 = "MicroMsg.TimelineProfile"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r11, r4, r12)
            r4 = 0
            r5 = 0
            hc4.b r6 = new hc4.b
            r6.<init>(r1, r15, r12)
            r7 = 3
            r8 = 0
            kotlinx.coroutines.l.b(r3, r4, r5, r6, r7, r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "updateComposition:"
            r3.<init>(r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r9
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r3, r12)
            com.tencent.mm.plugin.vlog.model.h1 r6 = fc4.a.a(r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r3 = "videoComposition2VLogComposition coast:"
            r15.<init>(r3)
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r9
            r15.append(r3)
            java.lang.String r15 = r15.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r15, r12)
            kotlinx.coroutines.f3 r15 = kotlinx.coroutines.internal.b0.f293133a
            hc4.c r3 = new hc4.c
            r11 = 0
            r4 = r3
            r5 = r1
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r9)
            r14.f260530f = r12
            r14.f260529e = r2
            java.lang.Object r15 = kotlinx.coroutines.l.g(r15, r3, r14)
            if (r15 != r0) goto Ld0
            return r0
        Ld0:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: hc4.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
