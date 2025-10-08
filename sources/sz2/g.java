package sz2;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f359858d;

    /* renamed from: e */
    public Object f359859e;

    /* renamed from: f */
    public int f359860f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f359861g;

    /* renamed from: h */
    public final /* synthetic */ ArrayList f359862h;

    /* renamed from: i */
    public final /* synthetic */ m f359863i;

    /* renamed from: m */
    public final /* synthetic */ di5.a f359864m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ArrayList arrayList, ArrayList arrayList2, m mVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f359861g = arrayList;
        this.f359862h = arrayList2;
        this.f359863i = mVar;
        this.f359864m = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f359861g, this.f359862h, this.f359863i, this.f359864m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sz2.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
