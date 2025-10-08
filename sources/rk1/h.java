package rk1;

import di5.p;
import kh4.h0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f346734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f346735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f346736f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f346737g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(h0 h0Var, p pVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f346735e = h0Var;
        this.f346736f = pVar;
        this.f346737g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f346735e, this.f346736f, this.f346737g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:9:0x001d, B:13:0x002a, B:40:0x00c5, B:42:0x00d8, B:43:0x00e2, B:14:0x002f, B:37:0x00ba, B:15:0x0034, B:31:0x008f, B:33:0x00a9, B:34:0x00b3, B:16:0x0038, B:25:0x0064, B:27:0x007e, B:28:0x0088, B:19:0x003f, B:21:0x0053, B:22:0x005d), top: B:58:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:9:0x001d, B:13:0x002a, B:40:0x00c5, B:42:0x00d8, B:43:0x00e2, B:14:0x002f, B:37:0x00ba, B:15:0x0034, B:31:0x008f, B:33:0x00a9, B:34:0x00b3, B:16:0x0038, B:25:0x0064, B:27:0x007e, B:28:0x0088, B:19:0x003f, B:21:0x0053, B:22:0x005d), top: B:58:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rk1.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
