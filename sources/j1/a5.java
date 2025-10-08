package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f275550d;

    /* renamed from: e, reason: collision with root package name */
    public Object f275551e;

    /* renamed from: f, reason: collision with root package name */
    public Object f275552f;

    /* renamed from: g, reason: collision with root package name */
    public Object f275553g;

    /* renamed from: h, reason: collision with root package name */
    public Object f275554h;

    /* renamed from: i, reason: collision with root package name */
    public int f275555i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f275556m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.a f275557n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f275557n = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a5 a5Var = new a5(this.f275557n, continuation);
        a5Var.f275556m = obj;
        return a5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a5) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:37:0x00d6, B:61:0x011f], limit reached: 108 */
    /* JADX WARN: Path cross not found for [B:61:0x011f, B:37:0x00d6], limit reached: 108 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6 A[Catch: all -> 0x0038, TryCatch #4 {all -> 0x0038, blocks: (B:11:0x0030, B:35:0x00d0, B:37:0x00d6, B:39:0x00e0, B:62:0x0120, B:32:0x00bb, B:65:0x012e, B:69:0x0146, B:71:0x014f, B:80:0x016e, B:81:0x0171, B:42:0x00e7, B:43:0x00eb, B:45:0x00f1, B:48:0x00fc, B:51:0x0103, B:52:0x0107, B:54:0x010d, B:16:0x0051, B:23:0x008c, B:27:0x00a1, B:87:0x0179, B:88:0x017c, B:24:0x0096, B:26:0x009e, B:84:0x0174, B:85:0x0177, B:25:0x009a, B:66:0x013b, B:68:0x0143, B:77:0x0169, B:78:0x016c), top: B:101:0x0009, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #4 {all -> 0x0038, blocks: (B:11:0x0030, B:35:0x00d0, B:37:0x00d6, B:39:0x00e0, B:62:0x0120, B:32:0x00bb, B:65:0x012e, B:69:0x0146, B:71:0x014f, B:80:0x016e, B:81:0x0171, B:42:0x00e7, B:43:0x00eb, B:45:0x00f1, B:48:0x00fc, B:51:0x0103, B:52:0x0107, B:54:0x010d, B:16:0x0051, B:23:0x008c, B:27:0x00a1, B:87:0x0179, B:88:0x017c, B:24:0x0096, B:26:0x009e, B:84:0x0174, B:85:0x0177, B:25:0x009a, B:66:0x013b, B:68:0x0143, B:77:0x0169, B:78:0x016c), top: B:101:0x0009, inners: #3, #5 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x012c -> B:32:0x00bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x014d -> B:32:0x00bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0164 -> B:32:0x00bb). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
