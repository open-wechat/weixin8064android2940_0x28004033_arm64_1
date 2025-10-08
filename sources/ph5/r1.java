package ph5;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r1 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public Object f327434e;

    /* renamed from: f, reason: collision with root package name */
    public Object f327435f;

    /* renamed from: g, reason: collision with root package name */
    public int f327436g;

    /* renamed from: h, reason: collision with root package name */
    public int f327437h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f327438i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f327439m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f327440n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Iterator f327441o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f327442p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f327443q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i16, int i17, Iterator it, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f327439m = i16;
        this.f327440n = i17;
        this.f327441o = it;
        this.f327442p = z16;
        this.f327443q = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r1 r1Var = new r1(this.f327439m, this.f327440n, this.f327441o, this.f327442p, this.f327443q, continuation);
        r1Var.f327438i = obj;
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((vk5.n) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0193  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a1 -> B:33:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0155 -> B:78:0x0158). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x018a -> B:93:0x018d). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ph5.r1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
