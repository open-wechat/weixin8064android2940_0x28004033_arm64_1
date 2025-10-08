package sq2;

import android.widget.FrameLayout;
import bo2.q;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f357950d;

    /* renamed from: e */
    public final /* synthetic */ h f357951e;

    /* renamed from: f */
    public final /* synthetic */ FrameLayout f357952f;

    /* renamed from: g */
    public final /* synthetic */ g f357953g;

    /* renamed from: h */
    public final /* synthetic */ q f357954h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, FrameLayout frameLayout, g gVar, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f357951e = hVar;
        this.f357952f = frameLayout;
        this.f357953g = gVar;
        this.f357954h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f357951e, this.f357952f, this.f357953g, this.f357954h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a5 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
