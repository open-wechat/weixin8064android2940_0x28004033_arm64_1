package ha4;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import zk5.x0;
import zk5.y0;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f260306a = ByteBuffer.allocate(0);

    /* renamed from: b, reason: collision with root package name */
    public final zk5.w f260307b = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);

    /* renamed from: c, reason: collision with root package name */
    public boolean f260308c;

    /* renamed from: d, reason: collision with root package name */
    public int f260309d;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0068 -> B:28:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(byte[] r10, int r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.j.a(byte[], int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        m2.j("MicroMsg.TextTransToVoiceStream.BufferHolder", "markFinished", null);
        this.f260308c = true;
        y0 y0Var = this.f260307b;
        ((zk5.o) y0Var).g(Boolean.TRUE);
        x0.a(y0Var, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(byte[] r6, int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof ha4.i
            if (r0 == 0) goto L13
            r0 = r9
            ha4.i r0 = (ha4.i) r0
            int r1 = r0.f260304g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f260304g = r1
            goto L18
        L13:
            ha4.i r0 = new ha4.i
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f260302e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f260304g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r8 = r0.f260301d
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2a
            goto La7
        L2a:
            r6 = move-exception
            goto Lad
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = "MicroMsg.TextTransToVoiceStream.BufferHolder"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "putBuffer() called with: byteArray = "
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r4 = ", offset = "
            r2.append(r4)
            r2.append(r7)
            java.lang.String r4 = ", dataLen = "
            r2.append(r4)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r2, r4)
            monitor-enter(r5)
            java.nio.ByteBuffer r9 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            int r9 = r9.capacity()     // Catch: java.lang.Throwable -> Lbc
            int r2 = r7 + r8
            if (r9 >= r2) goto L83
            java.nio.ByteBuffer r9 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            int r9 = r9.capacity()     // Catch: java.lang.Throwable -> Lbc
            int r9 = r9 * 2
            int r9 = java.lang.Math.max(r9, r2)     // Catch: java.lang.Throwable -> Lbc
            java.nio.ByteBuffer r9 = java.nio.ByteBuffer.allocate(r9)     // Catch: java.lang.Throwable -> Lbc
            java.nio.ByteBuffer r2 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            r2.clear()     // Catch: java.lang.Throwable -> Lbc
            java.nio.ByteBuffer r2 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            r9.put(r2)     // Catch: java.lang.Throwable -> Lbc
            r5.f260306a = r9     // Catch: java.lang.Throwable -> Lbc
        L83:
            java.nio.ByteBuffer r9 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            r9.position(r7)     // Catch: java.lang.Throwable -> Lbc
            java.nio.ByteBuffer r7 = r5.f260306a     // Catch: java.lang.Throwable -> Lbc
            r9 = 0
            r7.put(r6, r9, r8)     // Catch: java.lang.Throwable -> Lbc
            int r6 = r5.f260309d     // Catch: java.lang.Throwable -> Lbc
            int r6 = r6 + r8
            r5.f260309d = r6     // Catch: java.lang.Throwable -> Lbc
            monitor-exit(r5)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2a
            zk5.w r6 = r5.f260307b     // Catch: java.lang.Throwable -> L2a
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2a
            r0.f260301d = r8     // Catch: java.lang.Throwable -> L2a
            r0.f260304g = r3     // Catch: java.lang.Throwable -> L2a
            zk5.o r6 = (zk5.o) r6     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r6.p(r7, r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto La7
            return r1
        La7:
            oh5.f0 r6 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L2a
            kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> L2a
            goto Lb6
        Lad:
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m311constructorimpl(r6)
        Lb6:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r8)
            return r6
        Lbc:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.j.c(byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
