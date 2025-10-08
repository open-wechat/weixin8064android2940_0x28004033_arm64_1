package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f6349d;

    /* renamed from: e, reason: collision with root package name */
    public int f6350e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f6351f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f6352g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f6353h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o5 f6354i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zk5.w f6355m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f6356n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(ContentResolver contentResolver, Uri uri, o5 o5Var, zk5.w wVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f6352g = contentResolver;
        this.f6353h = uri;
        this.f6354i = o5Var;
        this.f6355m = wVar;
        this.f6356n = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n5 n5Var = new n5(this.f6352g, this.f6353h, this.f6354i, this.f6355m, this.f6356n, continuation);
        n5Var.f6351f = obj;
        return n5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:17:0x0047, B:21:0x0059, B:23:0x0061), top: B:35:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:35:0x0047). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f6350e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r9.f6349d
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r4 = r9.f6351f
            kotlinx.coroutines.flow.k r4 = (kotlinx.coroutines.flow.k) r4
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L94
            r10 = r4
            goto L46
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.f6349d
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r4 = r9.f6351f
            kotlinx.coroutines.flow.k r4 = (kotlinx.coroutines.flow.k) r4
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L94
            r5 = r4
            r4 = r9
            goto L59
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f6351f
            kotlinx.coroutines.flow.k r10 = (kotlinx.coroutines.flow.k) r10
            r1 = 0
            androidx.compose.ui.platform.o5 r4 = r9.f6354i
            android.content.ContentResolver r5 = r9.f6352g
            android.net.Uri r6 = r9.f6353h
            r5.registerContentObserver(r6, r1, r4)
            zk5.w r1 = r9.f6355m     // Catch: java.lang.Throwable -> L94
            zk5.y r1 = r1.iterator()     // Catch: java.lang.Throwable -> L94
        L46:
            r4 = r9
        L47:
            r4.f6351f = r10     // Catch: java.lang.Throwable -> L92
            r4.f6349d = r1     // Catch: java.lang.Throwable -> L92
            r4.f6350e = r3     // Catch: java.lang.Throwable -> L92
            zk5.a r1 = (zk5.a) r1     // Catch: java.lang.Throwable -> L92
            java.lang.Object r5 = r1.a(r4)     // Catch: java.lang.Throwable -> L92
            if (r5 != r0) goto L56
            return r0
        L56:
            r8 = r5
            r5 = r10
            r10 = r8
        L59:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L92
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L92
            if (r10 == 0) goto L88
            zk5.a r1 = (zk5.a) r1     // Catch: java.lang.Throwable -> L92
            r1.b()     // Catch: java.lang.Throwable -> L92
            android.content.Context r10 = r4.f6356n     // Catch: java.lang.Throwable -> L92
            android.content.ContentResolver r10 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L92
            java.lang.String r6 = "animator_duration_scale"
            r7 = 1065353216(0x3f800000, float:1.0)
            float r10 = android.provider.Settings.Global.getFloat(r10, r6, r7)     // Catch: java.lang.Throwable -> L92
            java.lang.Float r6 = new java.lang.Float     // Catch: java.lang.Throwable -> L92
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L92
            r4.f6351f = r5     // Catch: java.lang.Throwable -> L92
            r4.f6349d = r1     // Catch: java.lang.Throwable -> L92
            r4.f6350e = r2     // Catch: java.lang.Throwable -> L92
            java.lang.Object r10 = r5.emit(r6, r4)     // Catch: java.lang.Throwable -> L92
            if (r10 != r0) goto L86
            return r0
        L86:
            r10 = r5
            goto L47
        L88:
            android.content.ContentResolver r10 = r4.f6352g
            androidx.compose.ui.platform.o5 r0 = r4.f6354i
            r10.unregisterContentObserver(r0)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        L92:
            r10 = move-exception
            goto L96
        L94:
            r10 = move-exception
            r4 = r9
        L96:
            android.content.ContentResolver r0 = r4.f6352g
            androidx.compose.ui.platform.o5 r1 = r4.f6354i
            r0.unregisterContentObserver(r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.n5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
