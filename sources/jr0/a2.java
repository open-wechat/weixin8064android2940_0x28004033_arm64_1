package jr0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282421d;

    /* renamed from: e, reason: collision with root package name */
    public int f282422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f282423f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282424g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f282425h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282426i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f282427m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ em0.h f282428n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f282429o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(String str, z7 z7Var, long j16, zj0.p0 p0Var, int i16, em0.h hVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f282423f = str;
        this.f282424g = z7Var;
        this.f282425h = j16;
        this.f282426i = p0Var;
        this.f282427m = i16;
        this.f282428n = hVar;
        this.f282429o = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f282423f, this.f282424g, this.f282425h, this.f282426i, this.f282427m, this.f282428n, this.f282429o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ce A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
