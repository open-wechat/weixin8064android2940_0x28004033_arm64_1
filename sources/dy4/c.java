package dy4;

import android.content.Context;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f217023d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217024e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217025f;

    /* renamed from: g, reason: collision with root package name */
    public int f217026g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f217027h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f217028i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f217029m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.l lVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f217028i = lVar;
        this.f217029m = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f217028i, this.f217029m, continuation);
        cVar.f217027h = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0146 A[Catch: Exception -> 0x0179, TryCatch #1 {Exception -> 0x0179, blocks: (B:35:0x013c, B:37:0x0146, B:39:0x014a, B:41:0x015a, B:43:0x0164, B:32:0x0120), top: B:50:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015a A[Catch: Exception -> 0x0179, TryCatch #1 {Exception -> 0x0179, blocks: (B:35:0x013c, B:37:0x0146, B:39:0x014a, B:41:0x015a, B:43:0x0164, B:32:0x0120), top: B:50:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0163  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0092 -> B:22:0x009a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dy4.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
