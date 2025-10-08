package em3;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f222091d;

    /* renamed from: e, reason: collision with root package name */
    public int f222092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f222093f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f222094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f222093f = str;
        this.f222094g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f222093f, this.f222094g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5 A[Catch: Exception -> 0x0113, TryCatch #1 {Exception -> 0x0113, blocks: (B:42:0x00de, B:44:0x00e7, B:46:0x00f1, B:48:0x00fd, B:50:0x0103, B:52:0x010b, B:28:0x009c, B:30:0x00a5, B:32:0x00af, B:34:0x00bb, B:36:0x00c1, B:39:0x00cb, B:23:0x0063, B:25:0x008a, B:20:0x005c), top: B:58:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb A[Catch: Exception -> 0x0113, TryCatch #1 {Exception -> 0x0113, blocks: (B:42:0x00de, B:44:0x00e7, B:46:0x00f1, B:48:0x00fd, B:50:0x0103, B:52:0x010b, B:28:0x009c, B:30:0x00a5, B:32:0x00af, B:34:0x00bb, B:36:0x00c1, B:39:0x00cb, B:23:0x0063, B:25:0x008a, B:20:0x005c), top: B:58:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb A[Catch: Exception -> 0x0113, TryCatch #1 {Exception -> 0x0113, blocks: (B:42:0x00de, B:44:0x00e7, B:46:0x00f1, B:48:0x00fd, B:50:0x0103, B:52:0x010b, B:28:0x009c, B:30:0x00a5, B:32:0x00af, B:34:0x00bb, B:36:0x00c1, B:39:0x00cb, B:23:0x0063, B:25:0x008a, B:20:0x005c), top: B:58:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7 A[Catch: Exception -> 0x0113, TryCatch #1 {Exception -> 0x0113, blocks: (B:42:0x00de, B:44:0x00e7, B:46:0x00f1, B:48:0x00fd, B:50:0x0103, B:52:0x010b, B:28:0x009c, B:30:0x00a5, B:32:0x00af, B:34:0x00bb, B:36:0x00c1, B:39:0x00cb, B:23:0x0063, B:25:0x008a, B:20:0x005c), top: B:58:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object[], kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em3.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
