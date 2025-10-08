package f74;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226841d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226842e;

    /* renamed from: f, reason: collision with root package name */
    public int f226843f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u7 f226844g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f226845h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f226846i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(u7 u7Var, String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f226844g = u7Var;
        this.f226845h = str;
        this.f226846i = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m7(this.f226844g, this.f226845h, this.f226846i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0014, B:14:0x002c, B:42:0x00cc, B:44:0x00d2, B:46:0x00db, B:50:0x00e3, B:24:0x005e, B:26:0x006a, B:27:0x006f, B:29:0x0075, B:30:0x007b, B:32:0x0086, B:33:0x008a, B:35:0x0090, B:37:0x009c, B:38:0x00a3), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0112 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.m7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
