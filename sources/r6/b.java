package r6;

import coil.memory.MemoryCache$Key;
import coil.size.Size;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import t6.r;
import v6.j;
import vh5.l;

/* loaded from: classes12.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f342690d;

    /* renamed from: e, reason: collision with root package name */
    public Object f342691e;

    /* renamed from: f, reason: collision with root package name */
    public Object f342692f;

    /* renamed from: g, reason: collision with root package name */
    public Object f342693g;

    /* renamed from: h, reason: collision with root package name */
    public Object f342694h;

    /* renamed from: i, reason: collision with root package name */
    public Object f342695i;

    /* renamed from: m, reason: collision with root package name */
    public Object f342696m;

    /* renamed from: n, reason: collision with root package name */
    public int f342697n;

    /* renamed from: o, reason: collision with root package name */
    public int f342698o;

    /* renamed from: p, reason: collision with root package name */
    public int f342699p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f342700q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ j f342701r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ r f342702s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f342703t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q6.g f342704u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ d f342705v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Size f342706w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ k6.g f342707x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ MemoryCache$Key f342708y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, j jVar, r rVar, Object obj, q6.g gVar, d dVar, Size size, k6.g gVar2, MemoryCache$Key memoryCache$Key, Continuation continuation) {
        super(2, continuation);
        this.f342700q = cVar;
        this.f342701r = jVar;
        this.f342702s = rVar;
        this.f342703t = obj;
        this.f342704u = gVar;
        this.f342705v = dVar;
        this.f342706w = size;
        this.f342707x = gVar2;
        this.f342708y = memoryCache$Key;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f342700q, this.f342701r, this.f342702s, this.f342703t, this.f342704u, this.f342705v, this.f342706w, this.f342707x, this.f342708y, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0346 A[PHI: r3
  0x0346: PHI (r3v27 q6.e) = (r3v11 q6.e), (r3v30 q6.e) binds: [B:108:0x02ba, B:125:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0202  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [coil.memory.MemoryCache$Key] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
