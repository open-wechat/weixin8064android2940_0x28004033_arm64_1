package he2;

import android.view.View;
import kotlin.coroutines.Continuation;
import qb2.fd;

/* loaded from: classes3.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f260925d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f260926e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f260927f;

    /* renamed from: g, reason: collision with root package name */
    public int f260928g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f260929h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f260930i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k f260931m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f260932n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.l f260933o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ fd f260934p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, k kVar, View view, di5.l lVar, fd fdVar, Continuation continuation) {
        super(2, continuation);
        this.f260930i = b0Var;
        this.f260931m = kVar;
        this.f260932n = view;
        this.f260933o = lVar;
        this.f260934p = fdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y yVar = new y(this.f260930i, this.f260931m, this.f260932n, this.f260933o, this.f260934p, continuation);
        yVar.f260929h = obj;
        return yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x048e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x023c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02fc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: he2.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
