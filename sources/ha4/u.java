package ha4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class u implements fw0.b {

    /* renamed from: a */
    public final long f260355a;

    /* renamed from: b */
    public final String f260356b;

    /* renamed from: c */
    public final String f260357c;

    /* renamed from: d */
    public final x0 f260358d;

    /* renamed from: e */
    public final String f260359e;

    /* renamed from: f */
    public k f260360f;

    /* renamed from: g */
    public final List f260361g;

    /* renamed from: h */
    public di5.l f260362h;

    /* renamed from: i */
    public final j f260363i;

    /* renamed from: j */
    public int f260364j;

    /* renamed from: k */
    public int f260365k;

    /* renamed from: l */
    public final List f260366l;

    public u(long j16, String transText, String fileBasePath, x0 scope) {
        kotlin.jvm.internal.o.g(transText, "transText");
        kotlin.jvm.internal.o.g(fileBasePath, "fileBasePath");
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f260355a = j16;
        this.f260356b = transText;
        this.f260357c = fileBasePath;
        this.f260358d = scope;
        this.f260359e = "MicroMsg.TextTransToVoiceStream-" + j16;
        this.f260360f = k.f260316d;
        this.f260361g = new ArrayList();
        this.f260363i = new j();
        this.f260366l = new ArrayList();
    }

    /* JADX WARN: Path cross not found for [B:124:0x0125, B:127:0x012b], limit reached: 71 */
    /* JADX WARN: Path cross not found for [B:127:0x012b, B:124:0x0125], limit reached: 71 */
    /* JADX WARN: Path cross not found for [B:95:0x008b, B:97:0x008f], limit reached: 71 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0110 -> B:121:0x0113). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x011a -> B:123:0x0123). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ha4.u r20, wq4.d46 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.u.a(ha4.u, wq4.d46, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(ha4.u r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof ha4.t
            if (r0 == 0) goto L16
            r0 = r6
            ha4.t r0 = (ha4.t) r0
            int r1 = r0.f260354g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f260354g = r1
            goto L1b
        L16:
            ha4.t r0 = new ha4.t
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f260352e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f260354g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.f260351d
            ha4.u r5 = (ha4.u) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L73
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            wq4.c46 r6 = new wq4.c46
            r6.<init>()
            java.lang.String r2 = r5.f260356b
            r6.f396154d = r2
            com.tencent.mm.modelbase.l r2 = new com.tencent.mm.modelbase.l
            r2.<init>()
            r4 = 11791(0x2e0f, float:1.6523E-41)
            r2.f66577d = r4
            java.lang.String r4 = "/cgi-bin/micromsg-bin/submit_asynctts"
            r2.f66576c = r4
            r2.f66574a = r6
            r6 = 5000(0x1388, float:7.006E-42)
            r2.f66582i = r6
            wq4.d46 r6 = new wq4.d46
            r6.<init>()
            r2.f66575b = r6
            com.tencent.mm.modelbase.o r6 = r2.a()
            com.tencent.mm.modelbase.i r2 = new com.tencent.mm.modelbase.i
            r2.<init>()
            r2.k(r6)
            r0.f260351d = r5
            r0.f260354g = r3
            java.lang.Object r6 = ch0.h.b(r2, r0)
            if (r6 != r1) goto L73
            goto Lb3
        L73:
            com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
            boolean r0 = r6.b()
            r1 = 0
            if (r0 != 0) goto La5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "submit error err type: "
            r0.<init>(r2)
            int r2 = r6.f66520a
            r0.append(r2)
            java.lang.String r2 = " code: "
            r0.append(r2)
            int r2 = r6.f66521b
            r0.append(r2)
            java.lang.String r2 = " msg: "
            r0.append(r2)
            java.lang.String r6 = r6.f66522c
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.i(r6)
            goto Lb3
        La5:
            com.tencent.mm.protobuf.f r6 = r6.f66523d
            wq4.d46 r6 = (wq4.d46) r6
            if (r6 != 0) goto Lb2
            java.lang.String r6 = "submit resp is null"
            r5.i(r6)
            goto Lb3
        Lb2:
            r1 = r6
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.u.b(ha4.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object j(ha4.u r4, int r5, com.tencent.mm.protobuf.g r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.u.j(ha4.u, int, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String c() {
        return this.f260357c + "/stream/" + this.f260355a + ".ext";
    }

    public final String d() {
        return this.f260357c + "/stream/" + this.f260355a;
    }

    public final String e() {
        return this.f260357c + "/stream/" + this.f260355a + ".tmp";
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float f(long r10) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.u.f(long):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(byte[] r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof ha4.l
            if (r0 == 0) goto L13
            r0 = r10
            ha4.l r0 = (ha4.l) r0
            int r1 = r0.f260324g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f260324g = r1
            goto L18
        L13:
            ha4.l r0 = new ha4.l
            r0.<init>(r7, r10)
        L18:
            r6 = r0
            java.lang.Object r10 = r6.f260322e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f260324g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r8 = r6.f260321d
            ha4.u r8 = (ha4.u) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L62
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            ha4.k r10 = r7.f260360f
            int r10 = r10.ordinal()
            if (r10 == 0) goto L4f
            if (r10 == r2) goto L4f
            r1 = 2
            if (r10 == r1) goto L4f
            r8 = 3
            if (r10 != r8) goto L49
            r8 = 0
            goto L6e
        L49:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L4f:
            ha4.j r1 = r7.f260363i
            int r3 = r7.f260364j
            r5 = 1
            r6.f260321d = r7
            r6.f260324g = r2
            r2 = r8
            r4 = r9
            java.lang.Object r10 = r1.a(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L61
            return r0
        L61:
            r8 = r7
        L62:
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            int r10 = r8.f260364j
            int r10 = r10 + r9
            r8.f260364j = r10
            r8 = r9
        L6e:
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.u.g(byte[], int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void h(k kVar) {
        di5.l lVar;
        m2.j(this.f260359e, "current state trans from " + this.f260360f + " to " + kVar, null);
        if (kVar != this.f260360f && (lVar = this.f260362h) != null) {
            lVar.invoke(kVar);
        }
        this.f260360f = kVar;
    }

    public final void i(String str) {
        h(k.f260319g);
        w6.h(d());
        w6.h(e());
        m2.e(this.f260359e, "trans error cause " + str, null);
    }
}
