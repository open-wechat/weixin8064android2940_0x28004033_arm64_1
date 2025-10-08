package o72;

import android.graphics.Bitmap;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317094d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f317095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f317096f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f317097g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f317098h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bitmap f317099i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Continuation continuation) {
        super(2, continuation);
        this.f317096f = qVar;
        this.f317097g = bitmap;
        this.f317098h = bitmap2;
        this.f317099i = bitmap3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f317096f, this.f317097g, this.f317098h, this.f317099i, continuation);
        pVar.f317095e = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o72.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
